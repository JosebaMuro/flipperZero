package es.flipperremote.studio

import android.content.Context
import java.text.Normalizer
import kotlin.math.ln

/**
 * Recuperación local sin modelo (BM25) sobre los .md de la carpeta assets/rag.
 * Cada sección "## " es un fragmento. Coste: unos KB de RAM y milisegundos por consulta.
 */
class Rag(ctx: Context) {
    data class Chunk(val source: String, val title: String, val text: String, val tokens: List<String>)

    val chunks: List<Chunk>
    private val df = HashMap<String, Int>()
    private val avgLen: Double

    init {
        val list = ArrayList<Chunk>()
        val files = ctx.assets.list("rag")?.filter { it.endsWith(".md") }?.sorted() ?: emptyList()
        for (f in files) {
            val text = ctx.assets.open("rag/$f").bufferedReader().use { it.readText() }
            var title = f
            val sb = StringBuilder()
            fun flush() {
                val body = sb.toString().trim()
                if (body.isNotEmpty()) list.add(Chunk(f, title, body, tokenize("$title $body")))
                sb.clear()
            }
            for (line in text.lines()) {
                when {
                    line.startsWith("### ") -> { flush(); title = line.removePrefix("### ").trim() }
                    line.startsWith("## ") -> { flush(); title = line.removePrefix("## ").trim() }
                }
                sb.append(line).append('\n')
            }
            flush()
        }
        chunks = list
        list.forEach { c -> c.tokens.toSet().forEach { df[it] = (df[it] ?: 0) + 1 } }
        avgLen = if (list.isEmpty()) 1.0 else list.sumOf { it.tokens.size }.toDouble() / list.size
    }

    fun search(query: String, k: Int = 4): List<Chunk> {
        val q = tokenize(query).toSet()
        if (q.isEmpty()) return emptyList()
        val n = chunks.size.toDouble()
        val k1 = 1.4
        val b = 0.75
        return chunks.map { c ->
            val tf = c.tokens.groupingBy { it }.eachCount()
            var score = 0.0
            for (t in q) {
                val f = tf[t] ?: continue
                val d = df[t] ?: continue
                val idf = ln(1 + (n - d + 0.5) / (d + 0.5))
                score += idf * (f * (k1 + 1)) / (f + k1 * (1 - b + b * c.tokens.size / avgLen))
            }
            c to score
        }.filter { it.second > 0 }.sortedByDescending { it.second }.take(k).map { it.first }
    }

    companion object {
        private val stop = setOf(
            "el", "la", "los", "las", "de", "del", "un", "una", "y", "o", "en", "que", "con", "para", "por",
            "the", "a", "an", "of", "to", "and", "or", "in", "is", "it", "es", "se", "al", "lo", "como",
        )

        fun tokenize(s: String): List<String> {
            val norm = Normalizer.normalize(s.lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{M}+"), "")
            return Regex("[a-z0-9_]+").findAll(norm).map { it.value }.filter { it.length > 1 && it !in stop }.toList()
        }
    }
}
