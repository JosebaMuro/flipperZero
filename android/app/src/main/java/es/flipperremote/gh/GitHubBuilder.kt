package es.flipperremote.gh

import android.content.Context
import android.util.Base64
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.util.zip.ZipInputStream

/**
 * Compila herramientas en C (.fap) en GitHub Actions: la app comitea el proyecto a una rama,
 * dispara el workflow build-fap.yml, espera y descarga el .fap resultante.
 *
 * Necesita un token de GitHub del usuario (PAT fine-grained, solo este repo, permisos
 * contents + actions). El token se guarda solo en el móvil.
 */
class GhSettings(ctx: Context) {
    private val p = ctx.getSharedPreferences("gh", Context.MODE_PRIVATE)
    var token: String
        get() = p.getString("token", "")!!
        set(v) { p.edit().putString("token", v.trim()).apply() }
    var owner: String
        get() = p.getString("owner", "JosebaMuro")!!
        set(v) { p.edit().putString("owner", v.trim()).apply() }
    var repo: String
        get() = p.getString("repo", "flipperZero")!!
        set(v) { p.edit().putString("repo", v.trim()).apply() }
    var branch: String
        get() = p.getString("branch", "user-faps")!!
        set(v) { p.edit().putString("branch", v.trim()).apply() }
    var workflow: String
        get() = p.getString("workflow", "build-fap.yml")!!
        set(v) { p.edit().putString("workflow", v.trim()).apply() }

    val configured: Boolean get() = token.isNotBlank() && owner.isNotBlank() && repo.isNotBlank()
}

class GitHubBuilder(private val s: GhSettings) {

    private val api = "https://api.github.com"

    private fun conn(method: String, path: String, body: String? = null): HttpURLConnection {
        val c = URL(if (path.startsWith("http")) path else "$api$path").openConnection() as HttpURLConnection
        c.requestMethod = method
        c.connectTimeout = 15_000
        c.readTimeout = 60_000
        c.setRequestProperty("Authorization", "Bearer ${s.token}")
        c.setRequestProperty("Accept", "application/vnd.github+json")
        c.setRequestProperty("X-GitHub-Api-Version", "2022-11-28")
        c.setRequestProperty("User-Agent", "FlipperRemote")
        if (body != null) {
            c.doOutput = true
            c.setRequestProperty("Content-Type", "application/json")
            c.outputStream.use { it.write(body.toByteArray()) }
        }
        return c
    }

    private fun readBody(c: HttpURLConnection): String =
        (if (c.responseCode in 200..299) c.inputStream else (c.errorStream ?: c.inputStream))
            .bufferedReader().use { it.readText() }

    private fun require2xx(c: HttpURLConnection, what: String): String {
        val txt = readBody(c)
        if (c.responseCode !in 200..299) {
            val msg = try { JSONObject(txt).optString("message") } catch (_: Exception) { "" }
            throw IOException("$what: HTTP ${c.responseCode}${if (msg.isNotBlank()) " – $msg" else ""}")
        }
        return txt
    }

    private fun repoPath() = "/repos/${s.owner}/${s.repo}"

    /** Crea la rama de trabajo si no existe (a partir de la rama por defecto). */
    private fun ensureBranch() {
        val get = conn("GET", "${repoPath()}/git/ref/heads/${s.branch}")
        if (get.responseCode == 200) { get.inputStream.close(); return }
        get.errorStream?.close()
        // SHA de la rama por defecto
        val repoInfo = JSONObject(require2xx(conn("GET", repoPath()), "Leer repo"))
        val def = repoInfo.optString("default_branch", "main")
        val ref = JSONObject(require2xx(conn("GET", "${repoPath()}/git/ref/heads/$def"), "Leer rama $def"))
        val sha = ref.getJSONObject("object").getString("sha")
        val body = JSONObject().put("ref", "refs/heads/${s.branch}").put("sha", sha)
        require2xx(conn("POST", "${repoPath()}/git/refs", body.toString()), "Crear rama ${s.branch}")
    }

    private fun putFile(path: String, content: ByteArray, message: String) {
        // sha previo si el archivo ya existe en la rama
        var sha: String? = null
        val head = conn("GET", "${repoPath()}/contents/$path?ref=${s.branch}")
        if (head.responseCode == 200) sha = JSONObject(readBody(head)).optString("sha").ifBlank { null }
        else head.errorStream?.close()
        val body = JSONObject()
            .put("message", message)
            .put("content", Base64.encodeToString(content, Base64.NO_WRAP))
            .put("branch", s.branch)
        if (sha != null) body.put("sha", sha)
        require2xx(conn("PUT", "${repoPath()}/contents/$path", body.toString()), "Subir $path")
    }

    data class Progress(val msg: String)

    /**
     * Sube el proyecto, dispara el workflow, espera y devuelve los bytes del .fap.
     * @param files pares (ruta relativa bajo user_faps/<name>/, contenido)
     */
    fun buildFap(name: String, files: List<Pair<String, ByteArray>>, log: (String) -> Unit): ByteArray {
        if (!s.configured) throw IOException("Configura antes el token de GitHub")
        log("Preparando rama ${s.branch}…")
        ensureBranch()
        log("Subiendo proyecto user_faps/$name/…")
        for ((rel, bytes) in files) putFile("user_faps/$name/$rel", bytes, "tool $name: $rel")

        val startedAt = System.currentTimeMillis()
        log("Lanzando la compilación en Actions…")
        val dispatch = JSONObject()
            .put("ref", s.branch)
            .put("inputs", JSONObject().put("project_path", "user_faps/$name").put("ref", s.branch))
        require2xx(
            conn("POST", "${repoPath()}/actions/workflows/${s.workflow}/dispatches", dispatch.toString()),
            "Disparar ${s.workflow}",
        )

        // Localiza el run y espera a que termine
        val runId = waitForRun(startedAt, log)
        val concl = waitForCompletion(runId, log)
        if (concl != "success") throw IOException("La compilación terminó en '$concl'. Mira el run en GitHub.")

        log("Descargando el .fap…")
        return downloadFap(runId, name)
    }

    private fun waitForRun(after: Long, log: (String) -> Unit): Long {
        repeat(20) {
            Thread.sleep(3_000)
            val runs = JSONObject(require2xx(
                conn("GET", "${repoPath()}/actions/workflows/${s.workflow}/runs?event=workflow_dispatch&per_page=10"),
                "Listar runs",
            )).optJSONArray("workflow_runs") ?: JSONArray()
            for (i in 0 until runs.length()) {
                val r = runs.getJSONObject(i)
                val created = parseTime(r.optString("created_at"))
                if (created >= after - 60_000) return r.getLong("id")
            }
            log("Esperando a que arranque el run…")
        }
        throw IOException("No apareció el run del workflow (¿existe ${s.workflow}?)")
    }

    private fun waitForCompletion(runId: Long, log: (String) -> Unit): String {
        repeat(240) { // hasta ~20 min
            val r = JSONObject(require2xx(conn("GET", "${repoPath()}/actions/runs/$runId"), "Estado del run"))
            if (r.optString("status") == "completed") return r.optString("conclusion")
            if (it % 4 == 0) log("Compilando… (${r.optString("status")})")
            Thread.sleep(5_000)
        }
        throw IOException("La compilación tardó demasiado")
    }

    private fun downloadFap(runId: Long, name: String): ByteArray {
        val arts = JSONObject(require2xx(conn("GET", "${repoPath()}/actions/runs/$runId/artifacts"), "Artifacts"))
            .optJSONArray("artifacts") ?: JSONArray()
        var artId = -1L
        for (i in 0 until arts.length()) {
            val a = arts.getJSONObject(i)
            if (a.optString("name").contains(name) || a.optString("name").startsWith("user-fap")) { artId = a.getLong("id"); break }
        }
        if (artId < 0 && arts.length() > 0) artId = arts.getJSONObject(0).getLong("id")
        if (artId < 0) throw IOException("El run no dejó ningún artifact")

        val c = conn("GET", "${repoPath()}/actions/artifacts/$artId/zip")
        c.instanceFollowRedirects = true
        if (c.responseCode !in 200..299) throw IOException("Descarga del artifact: HTTP ${c.responseCode}")
        val zipBytes = c.inputStream.use { it.readBytes() }
        // el artifact es un zip que contiene el .fap
        ZipInputStream(zipBytes.inputStream()).use { zin ->
            var e = zin.nextEntry
            while (e != null) {
                if (e.name.endsWith(".fap")) {
                    val out = ByteArrayOutputStream()
                    zin.copyTo(out)
                    return out.toByteArray()
                }
                e = zin.nextEntry
            }
        }
        throw IOException("El artifact no contiene ningún .fap")
    }

    private fun parseTime(iso: String): Long = try {
        java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", java.util.Locale.US)
            .apply { timeZone = java.util.TimeZone.getTimeZone("UTC") }
            .parse(iso)?.time ?: 0L
    } catch (_: Exception) { 0L }
}
