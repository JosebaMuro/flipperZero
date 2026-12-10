package es.flipperremote.ai

import android.content.Context
import android.graphics.Bitmap
import android.util.Base64
import es.flipperremote.studio.Rag
import org.json.JSONArray
import org.json.JSONObject
import java.io.ByteArrayOutputStream
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

/** Un motor de IA local que recibe un prompt (y opcionalmente una imagen) y devuelve texto. */
interface AiBackend {
    val label: String
    fun generate(prompt: String, image: Bitmap?): String
    fun close() {}
}

/**
 * Servidor Ollama en tu red local (PC o mini-PC en casa). Sin nube.
 * Útil cuando el móvil no tiene RAM para un modelo, o para modelos de código mayores.
 */
class OllamaBackend(private val baseUrl: String, private val model: String) : AiBackend {
    override val label = "Ollama ($model)"

    override fun generate(prompt: String, image: Bitmap?): String {
        val body = JSONObject()
            .put("model", model)
            .put("prompt", prompt)
            .put("stream", false)
            .put("options", JSONObject().put("temperature", 0.3))
        if (image != null) {
            val bos = ByteArrayOutputStream()
            image.compress(Bitmap.CompressFormat.PNG, 100, bos)
            body.put("images", JSONArray().put(Base64.encodeToString(bos.toByteArray(), Base64.NO_WRAP)))
        }
        val c = URL(baseUrl.trimEnd('/') + "/api/generate").openConnection() as HttpURLConnection
        c.requestMethod = "POST"
        c.doOutput = true
        c.connectTimeout = 10_000
        c.readTimeout = 300_000
        c.setRequestProperty("Content-Type", "application/json")
        c.outputStream.use { it.write(body.toString().toByteArray()) }
        val txt = (if (c.responseCode in 200..299) c.inputStream else c.errorStream)
            .bufferedReader().use { it.readText() }
        if (c.responseCode !in 200..299) throw IllegalStateException("Ollama ${c.responseCode}: $txt")
        return JSONObject(txt).optString("response")
    }
}

/** Configuración persistente de la IA. */
class AiSettings(ctx: Context) {
    private val p = ctx.getSharedPreferences("ai", Context.MODE_PRIVATE)
    var backend: String
        get() = p.getString("backend", "none")!!
        set(v) { p.edit().putString("backend", v).apply() }
    var ollamaUrl: String
        get() = p.getString("ollamaUrl", "http://192.168.1.10:11434")!!
        set(v) { p.edit().putString("ollamaUrl", v).apply() }
    var ollamaModel: String
        get() = p.getString("ollamaModel", "qwen2.5-coder:3b")!!
        set(v) { p.edit().putString("ollamaModel", v).apply() }
    var vision: Boolean
        get() = p.getBoolean("vision", false)
        set(v) { p.edit().putBoolean("vision", v).apply() }

    /** Ruta del modelo .task copiado al almacenamiento interno de la app. */
    fun modelFile(ctx: Context) = File(ctx.filesDir, "models/model.task")
}

/** Construye el prompt con el contexto RAG y extrae el código de la respuesta. */
object PromptBuilder {
    fun build(rag: Rag, request: String, currentCode: String, withImage: Boolean): String {
        val ctx = rag.search(request + " " + currentCode.take(400), k = 4)
            .joinToString("\n\n") { "### ${it.title}\n${it.text.take(1800)}" }
        return buildString {
            append("Eres un experto en scripts JavaScript (motor mJS) para el JS Runner del firmware Momentum de Flipper Zero.\n")
            append("Reglas: usa solo require() de módulos de Momentum; usa let y function (sin =>, clases, async ni comillas invertidas); ")
            append("las funciones no capturan variables externas: pasa el estado como argumentos extra de eventLoop.subscribe; ")
            append("termina siempre con eventLoop.run() si usas eventos; libera radios (subghz.end()). ")
            append("Uso legal y autorizado solamente.\n\n")
            append("Documentación relevante:\n").append(ctx).append("\n\n")
            if (currentCode.isNotBlank()) append("Código actual:\n```js\n").append(currentCode).append("\n```\n\n")
            if (withImage) append("La imagen adjunta es la pantalla actual del Flipper (128x64).\n")
            append("Petición: ").append(request).append("\n")
            append("Responde SOLO con el script completo en un bloque ```js.")
        }
    }

    /** Prompt para que la IA genere una app en C (.fap) del Flipper. */
    fun buildFapC(rag: Rag, request: String, currentCode: String, template: String): String {
        val ctx = rag.search("fap aplicacion C application.fam api furi gui $request".take(600), k = 5)
            .joinToString("\n\n") { "### ${it.title}\n${it.text.take(1800)}" }
        return buildString {
            append("Eres un experto en apps en C (.fap) para el firmware Momentum del Flipper Zero, que se compilan con ufbt.\n")
            append("Reglas: usa solo la API pública del firmware (furi, gui, input, notification, storage, subghz, nfc...); ")
            append("el entry_point se llamará igual que el appid con sufijo _app; reserva y libera todo lo que creas; ")
            append("sal con el botón Back; no uses librerías externas. Uso legal y autorizado.\n\n")
            append("Documentación del SDK:\n").append(ctx).append("\n\n")
            append("Plantilla base:\n```c\n").append(template).append("\n```\n\n")
            if (currentCode.isNotBlank() && currentCode != template) append("Código actual:\n```c\n").append(currentCode).append("\n```\n\n")
            append("Petición: ").append(request).append("\n")
            append("Responde SOLO con el fichero .c completo en un bloque ```c.")
        }
    }

    /** Plantilla de turno de Gemma para modelos en el dispositivo. */
    fun gemma(prompt: String) = "<start_of_turn>user\n$prompt<end_of_turn>\n<start_of_turn>model\n"

    /** Prompt para que la IA analice un informe de exposición y dé consejos de seguridad. */
    fun buildReport(rag: Rag, reportText: String, protect: String): String {
        val ctx = rag.search("exposicion seguridad proteger $protect $reportText".take(600), k = 4)
            .joinToString("\n\n") { "### ${it.title}\n${it.text.take(1500)}" }
        return buildString {
            append("Eres un analista de seguridad. A partir de una auditoría AUTORIZADA hecha con un Flipper Zero ")
            append("sobre los dispositivos y el entorno del propio usuario, explica el riesgo y cómo protegerse. ")
            append("No des instrucciones ofensivas ni para atacar a terceros.\n\n")
            if (ctx.isNotBlank()) append("Contexto de seguridad:\n").append(ctx).append("\n\n")
            if (protect.isNotBlank()) append("El usuario quiere proteger sobre todo: ").append(protect).append("\n\n")
            append(reportText).append("\n\n")
            append("Redacta un informe claro en español con estas secciones:\n")
            append("1. Qué quedó expuesto (en lenguaje llano).\n")
            append("2. Qué tipos de dato están en riesgo y por qué importan.\n")
            append("3. Recomendaciones concretas, ordenadas por prioridad.\n")
            append("4. Buenas prácticas generales.\n")
            append("Sé específico y práctico. No vuelques datos sensibles completos.")
        }
    }

    fun extractCode(answer: String): String {
        val m = Regex("```[a-zA-Z+]*\\s*\\n([\\s\\S]*?)```").find(answer)
        return (m?.groupValues?.get(1) ?: answer).trim()
    }
}
