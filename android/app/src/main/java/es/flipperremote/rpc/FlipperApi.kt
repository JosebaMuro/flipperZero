package es.flipperremote.rpc

import com.flipperdevices.protobuf.Flipper
import com.flipperdevices.protobuf.app.Application
import com.flipperdevices.protobuf.screen.Gui
import com.flipperdevices.protobuf.storage.Storage
import com.google.protobuf.ByteString
import com.flipperdevices.protobuf.system.System as PbSystem

/** Operaciones de alto nivel sobre el RPC del Flipper. */
class FlipperApi(val rpc: RpcClient) {

    private fun main() = Flipper.Main.newBuilder()

    suspend fun ping() {
        rpc.call(main().setSystemPingRequest(PbSystem.PingRequest.newBuilder()), 5_000)
    }

    /** Pares clave/valor (firmware.version, hardware.name, ...). */
    suspend fun deviceInfo(): List<Pair<String, String>> =
        rpc.call(main().setSystemDeviceInfoRequest(PbSystem.DeviceInfoRequest.getDefaultInstance()))
            .filter { it.hasSystemDeviceInfoResponse() }
            .map { it.systemDeviceInfoResponse.key to it.systemDeviceInfoResponse.value }

    suspend fun powerInfo(): List<Pair<String, String>> =
        rpc.call(main().setSystemPowerInfoRequest(PbSystem.PowerInfoRequest.getDefaultInstance()))
            .filter { it.hasSystemPowerInfoResponse() }
            .map { it.systemPowerInfoResponse.key to it.systemPowerInfoResponse.value }

    // ------------------------------------------------------------ Almacenamiento

    data class Entry(val name: String, val isDir: Boolean, val size: Int)

    suspend fun list(path: String): List<Entry> =
        rpc.call(main().setStorageListRequest(Storage.ListRequest.newBuilder().setPath(path)))
            .filter { it.hasStorageListResponse() }
            .flatMap { it.storageListResponse.fileList }
            .map { Entry(it.name, it.type == Storage.File.FileType.DIR, it.size) }

    /** Crea un directorio; no falla si ya existe. */
    suspend fun mkdir(path: String) {
        try {
            rpc.call(main().setStorageMkdirRequest(Storage.MkdirRequest.newBuilder().setPath(path)))
        } catch (e: RpcException) {
            if (e.status != Flipper.CommandStatus.ERROR_STORAGE_EXIST) throw e
        }
    }

    /** Crea todos los directorios intermedios de [path] (bajo /ext o /int). */
    suspend fun mkdirs(path: String) {
        val parts = path.trim('/').split('/')
        var cur = ""
        parts.forEachIndexed { i, p ->
            cur += "/$p"
            if (i >= 1) mkdir(cur) // no intentamos crear "/ext"
        }
    }

    suspend fun delete(path: String, recursive: Boolean = false) {
        try {
            rpc.call(main().setStorageDeleteRequest(Storage.DeleteRequest.newBuilder().setPath(path).setRecursive(recursive)))
        } catch (e: RpcException) {
            if (e.status != Flipper.CommandStatus.ERROR_STORAGE_NOT_EXIST) throw e
        }
    }

    suspend fun readFile(path: String): ByteArray {
        val parts = rpc.call(main().setStorageReadRequest(Storage.ReadRequest.newBuilder().setPath(path)), 60_000)
        val out = java.io.ByteArrayOutputStream()
        parts.filter { it.hasStorageReadResponse() }.forEach { out.write(it.storageReadResponse.file.data.toByteArray()) }
        return out.toByteArray()
    }

    /** Escribe un archivo completo en trozos de 512 bytes (has_next) con un único command_id. */
    suspend fun writeFile(path: String, data: ByteArray, onProgress: ((Int) -> Unit)? = null) {
        val chunk = 512
        val builders = ArrayList<Flipper.Main.Builder>()
        var off = 0
        do {
            val n = minOf(chunk, data.size - off)
            val file = Storage.File.newBuilder().setData(ByteString.copyFrom(data, off, n))
            builders.add(main().setStorageWriteRequest(Storage.WriteRequest.newBuilder().setPath(path).setFile(file)))
            off += n
        } while (off < data.size)
        rpc.call(builders, timeoutMs = 60_000) { idx -> onProgress?.invoke(minOf((idx + 1) * chunk, data.size)) }
    }

    // ------------------------------------------------------------ Aplicaciones

    suspend fun startApp(name: String, args: String = "") {
        rpc.call(main().setAppStartRequest(Application.StartRequest.newBuilder().setName(name).setArgs(args)))
    }

    suspend fun exitApp() {
        rpc.call(main().setAppExitRequest(Application.AppExitRequest.getDefaultInstance()))
    }

    // ------------------------------------------------------------ Pantalla y botones

    suspend fun startScreenStream() {
        rpc.call(main().setGuiStartScreenStreamRequest(Gui.StartScreenStreamRequest.getDefaultInstance()))
    }

    suspend fun stopScreenStream() {
        rpc.call(main().setGuiStopScreenStreamRequest(Gui.StopScreenStreamRequest.getDefaultInstance()))
    }

    suspend fun input(key: Gui.InputKey, type: Gui.InputType) {
        rpc.call(
            main().setGuiSendInputEventRequest(Gui.SendInputEventRequest.newBuilder().setKey(key).setType(type)),
            5_000,
        )
    }

    // ------------------------------------------------------------ Sistema

    /** Pide al Flipper que prepare la actualización a partir de un manifiesto update.fuf ya subido. */
    suspend fun requestUpdate(manifestPath: String): PbSystem.UpdateResponse.UpdateResultCode {
        val res = try {
            rpc.call(main().setSystemUpdateRequest(PbSystem.UpdateRequest.newBuilder().setUpdateManifest(manifestPath)), 30_000)
        } catch (e: RpcException) {
            throw e
        }
        val r = res.lastOrNull { it.hasSystemUpdateResponse() }
        return r?.systemUpdateResponse?.code ?: PbSystem.UpdateResponse.UpdateResultCode.OK
    }

    suspend fun reboot(mode: PbSystem.RebootRequest.RebootMode) {
        rpc.fire(main().setSystemRebootRequest(PbSystem.RebootRequest.newBuilder().setMode(mode)))
    }
}
