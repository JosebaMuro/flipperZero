package es.flipperremote.studio

import android.content.Context
import com.flipperdevices.protobuf.Flipper
import es.flipperremote.rpc.FlipperApi
import es.flipperremote.rpc.RpcException
import java.io.File
import java.io.OutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/** Herramientas (scripts .js) guardadas en el móvil. */
class ToolStore(ctx: Context) {
    private val dir = File(ctx.filesDir, "tools").apply { mkdirs() }
    private val romList = ctx.getSharedPreferences("rom", Context.MODE_PRIVATE)

    fun list(): List<String> = dir.listFiles { f -> f.name.endsWith(".js") }
        ?.map { it.name.removeSuffix(".js") }?.sorted() ?: emptyList()

    fun load(name: String): String = File(dir, "$name.js").takeIf { it.exists() }?.readText() ?: ""
    fun save(name: String, code: String) = File(dir, "$name.js").writeText(code)
    fun delete(name: String) { File(dir, "$name.js").delete(); markRom(name, false) }

    fun isInRom(name: String) = romList.getBoolean(name, false)
    fun markRom(name: String, v: Boolean) = romList.edit().putBoolean(name, v).apply()
    fun romTools() = list().filter { isInRom(it) }

    /**
     * Pack para el build del firmware: descomprimir en la raíz del código fuente de Momentum y
     * recompilar. Los scripts entran en los recursos del paquete de actualización (/ext/apps/Scripts).
     */
    fun exportRomPack(out: OutputStream) {
        ZipOutputStream(out).use { zip ->
            val tools = romTools()
            for (t in tools) {
                zip.putNextEntry(ZipEntry("applications/system/js_app/examples/apps/Scripts/$t.js"))
                zip.write(load(t).toByteArray())
                zip.closeEntry()
            }
            zip.putNextEntry(ZipEntry("FLIPPER_TOOLS_README.txt"))
            zip.write(
                (
                    "Herramientas exportadas desde Flipper Remote (${tools.size}).\n" +
                        "1. Descomprime este zip en la raiz del codigo fuente del firmware Momentum.\n" +
                        "2. Compila el paquete: ./fbt updater_package\n" +
                        "3. Instala el .tgz de dist/ desde la app (pestana Firmware > Desde archivo).\n" +
                        "Los scripts quedaran en /ext/apps/Scripts y aparecen en el JS Runner.\n"
                    ).toByteArray(),
            )
            zip.closeEntry()
        }
    }

    companion object {
        fun sanitize(name: String) = name.trim().replace(Regex("[^A-Za-z0-9_\\-]"), "_").take(40).ifEmpty { "herramienta" }
    }
}

/** Sube y ejecuta scripts en el Flipper con el JS Runner. */
class ToolRunner(private val api: FlipperApi) {
    companion object {
        const val DEV_DIR = "/ext/apps/Scripts/.dev"
        const val ROM_DIR = "/ext/apps/Scripts"
    }

    private var jsRunner: String? = null

    /** Momentum trae el JS Runner como .fap; el firmware oficial lo tiene integrado como "JS Runner". */
    private suspend fun findJsRunner(): String {
        jsRunner?.let { return it }
        try {
            for (cat in api.list("/ext/apps").filter { it.isDir }) {
                val hit = api.list("/ext/apps/${cat.name}").firstOrNull { it.name == "js_app.fap" }
                if (hit != null) return "/ext/apps/${cat.name}/js_app.fap".also { jsRunner = it }
            }
        } catch (_: Exception) {}
        return "JS Runner".also { jsRunner = it }
    }

    suspend fun upload(name: String, code: String, dir: String): String {
        api.mkdirs(dir)
        val path = "$dir/$name.js"
        api.writeFile(path, code.toByteArray())
        return path
    }

    /** Sube a la carpeta de pruebas y lo ejecuta. Si hay otra app abierta, la cierra y reintenta. */
    suspend fun test(name: String, code: String): String {
        val path = upload(name, code, DEV_DIR)
        run(path)
        return path
    }

    suspend fun run(path: String) {
        val runner = findJsRunner()
        try {
            api.startApp(runner, path)
        } catch (e: RpcException) {
            if (e.status == Flipper.CommandStatus.ERROR_APP_SYSTEM_LOCKED) {
                try { api.exitApp() } catch (_: Exception) {}
                kotlinx.coroutines.delay(600)
                api.startApp(runner, path)
            } else if (runner != "JS Runner") {
                jsRunner = "JS Runner"
                api.startApp("JS Runner", path)
            } else throw e
        }
    }
}
