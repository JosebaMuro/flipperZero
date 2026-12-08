package es.flipperremote.fw

import es.flipperremote.rpc.FlipperApi
import org.json.JSONObject
import java.io.BufferedInputStream
import java.io.File
import java.io.IOException
import java.io.InputStream
import java.net.HttpURLConnection
import java.net.URL
import java.util.zip.GZIPInputStream
import com.flipperdevices.protobuf.system.System as PbSystem

/** Entrada de un .tgz de actualización. */
class TarEntry(val path: String, val data: ByteArray)

object Tgz {
    /** Extrae un .tgz en memoria (solo ficheros regulares; los directorios se deducen de las rutas). */
    fun read(input: InputStream): List<TarEntry> {
        val ins = GZIPInputStream(BufferedInputStream(input), 64 * 1024)
        val out = ArrayList<TarEntry>()
        val header = ByteArray(512)
        var longName: String? = null
        var paxPath: String? = null
        while (true) {
            if (!readFully(ins, header)) break
            if (header.all { it.toInt() == 0 }) break
            val name = cstr(header, 0, 100)
            val size = octal(header, 124, 12)
            val type = header[156].toInt().toChar()
            val prefix = cstr(header, 345, 155)
            val data = ByteArray(size.toInt())
            if (!readFully(ins, data)) throw IOException("tar truncado")
            val pad = ((512 - (size % 512)) % 512).toInt()
            if (pad > 0) skipFully(ins, pad)

            when (type) {
                'L' -> { longName = String(data).trimEnd('\u0000'); continue }
                'x' -> { paxPath = parsePaxPath(data); continue }
                'g' -> continue
            }
            var path = paxPath ?: longName ?: (if (prefix.isNotEmpty()) "$prefix/$name" else name)
            longName = null; paxPath = null
            path = path.removePrefix("./")
            if (type == '0' || type == '\u0000' || type == '7') {
                if (path.split('/').any { it == ".." }) throw IOException("Ruta no permitida en el tar: $path")
                out.add(TarEntry(path, data))
            }
        }
        return out
    }

    private fun parsePaxPath(data: ByteArray): String? {
        // Registros "LEN clave=valor\n"
        val s = String(data, Charsets.UTF_8)
        return s.lineSequence().mapNotNull { line ->
            val sp = line.indexOf(' ')
            if (sp < 0) null else line.substring(sp + 1)
        }.firstOrNull { it.startsWith("path=") }?.removePrefix("path=")
    }

    private fun cstr(b: ByteArray, off: Int, len: Int): String {
        var end = off
        while (end < off + len && b[end].toInt() != 0) end++
        return String(b, off, end - off, Charsets.UTF_8)
    }

    private fun octal(b: ByteArray, off: Int, len: Int): Long {
        val s = cstr(b, off, len).trim()
        return if (s.isEmpty()) 0 else s.toLong(8)
    }

    private fun readFully(ins: InputStream, buf: ByteArray): Boolean {
        var off = 0
        while (off < buf.size) {
            val n = ins.read(buf, off, buf.size - off)
            if (n < 0) return off == 0 && false
            off += n
        }
        return true
    }

    private fun skipFully(ins: InputStream, n: Int) {
        val tmp = ByteArray(n)
        readFully(ins, tmp)
    }
}

/**
 * Instala un paquete de actualización (.tgz de Momentum u otro firmware compatible):
 * 1) lo descomprime en el móvil, 2) lo sube a /ext/update/<carpeta>/ por RPC,
 * 3) pide al Flipper validar el manifiesto update.fuf, 4) reinicia en modo actualización.
 */
class FirmwareUpdater(private val api: FlipperApi) {

    data class Release(val tag: String, val url: String, val fileName: String)

    /** Última release estable de Momentum desde la API pública de GitHub. */
    fun latestMomentum(): Release {
        val c = URL("https://api.github.com/repos/Next-Flip/Momentum-Firmware/releases/latest")
            .openConnection() as HttpURLConnection
        c.setRequestProperty("Accept", "application/vnd.github+json")
        c.connectTimeout = 15_000
        c.readTimeout = 15_000
        val json = JSONObject(c.inputStream.bufferedReader().use { it.readText() })
        val assets = json.getJSONArray("assets")
        for (i in 0 until assets.length()) {
            val a = assets.getJSONObject(i)
            val name = a.getString("name")
            if (name.endsWith(".tgz") && name.contains("update")) {
                return Release(json.getString("tag_name"), a.getString("browser_download_url"), name)
            }
        }
        throw IOException("La release ${json.optString("tag_name")} no trae paquete .tgz de actualización")
    }

    fun download(url: String, dest: File, progress: (Long, Long) -> Unit) {
        val c = URL(url).openConnection() as HttpURLConnection
        c.instanceFollowRedirects = true
        c.connectTimeout = 15_000
        c.readTimeout = 30_000
        val total = c.contentLengthLong
        c.inputStream.use { ins ->
            dest.outputStream().use { out ->
                val buf = ByteArray(32 * 1024)
                var done = 0L
                while (true) {
                    val n = ins.read(buf)
                    if (n < 0) break
                    out.write(buf, 0, n)
                    done += n
                    progress(done, total)
                }
            }
        }
    }

    /**
     * @param progress (mensaje, fracción 0..1)
     */
    suspend fun install(tgz: InputStream, progress: (String, Float) -> Unit) {
        progress("Descomprimiendo paquete…", 0f)
        val entries = Tgz.read(tgz)
        val manifest = entries.firstOrNull { it.path.endsWith("update.fuf") }
            ?: throw IOException("El paquete no contiene update.fuf: ¿es un .tgz de actualización?")
        val root = manifest.path.substringBeforeLast('/', "")
        if (root.isEmpty()) throw IOException("update.fuf debe estar dentro de una carpeta del paquete")
        val files = entries.filter { it.path.startsWith("$root/") }
        val total = files.sumOf { it.data.size.toLong() }.coerceAtLeast(1)

        val base = "/ext/update"
        api.mkdir(base)
        // Directorios necesarios
        val dirs = files.map { "$base/" + it.path.substringBeforeLast('/') }.toSortedSet()
        for (d in dirs) api.mkdirs(d)

        var sent = 0L
        for (f in files) {
            val dest = "$base/${f.path}"
            val start = sent
            api.writeFile(dest, f.data) { written ->
                progress("Subiendo ${f.path.substringAfterLast('/')}", (start + written).toFloat() / total)
            }
            sent += f.data.size
        }

        progress("Validando paquete en el Flipper…", 1f)
        val manifestPath = "$base/${manifest.path}"
        val code = api.requestUpdate(manifestPath)
        if (code != PbSystem.UpdateResponse.UpdateResultCode.OK) {
            throw IOException("El Flipper rechazó la actualización: ${code.name}")
        }
        progress("Reiniciando en modo actualización. No desconectes el Flipper.", 1f)
        api.reboot(PbSystem.RebootRequest.RebootMode.UPDATE)
    }
}
