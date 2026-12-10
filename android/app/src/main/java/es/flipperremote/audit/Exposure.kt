package es.flipperremote.audit

import org.json.JSONObject

/**
 * Modelo de un informe del "demostrador de exposición": qué datos del entorno del
 * propio usuario quedaron expuestos durante una auditoría autorizada. El firmware
 * genera estos informes en la SD; la app los descarga por BLE y la IA los analiza.
 *
 * Herramienta DEFENSIVA: solo para auditar los dispositivos y el entorno propios,
 * o con consentimiento expreso. Nunca para capturar datos de terceros.
 */
data class Finding(
    val source: String,      // subghz | nfc | lfrfid | ir | ibutton | ble | usb | gpio
    val dataType: String,    // "tarjeta RFID 125 kHz EM4100", "mando 433 MHz", ...
    val severity: String,    // low | med | high
    val detail: String,      // qué se captó (sin volcar secretos completos)
    val rawRef: String? = null,
)

data class ExposureReport(
    val device: String,
    val capturedAt: String,
    val summary: String,
    val findings: List<Finding>,
    val source: String,      // nombre del archivo de origen
) {
    fun severityCount(): Map<String, Int> =
        findings.groupingBy { it.severity.lowercase() }.eachCount()

    /** Texto compacto para pasar a la IA. */
    fun toPromptText(): String = buildString {
        append("Informe de exposición\n")
        append("Dispositivo: ").append(device).append("\n")
        append("Fecha: ").append(capturedAt).append("\n")
        if (summary.isNotBlank()) append("Resumen: ").append(summary).append("\n")
        append("Hallazgos (").append(findings.size).append("):\n")
        findings.forEachIndexed { i, f ->
            append(i + 1).append(". [").append(f.severity).append("] ")
                .append(f.source).append(" · ").append(f.dataType).append(": ")
                .append(f.detail).append("\n")
        }
    }
}

object ExposureParser {
    /** Carpeta por defecto donde el firmware deja los informes. */
    const val DIR = "/ext/apps_data/exposure_demo"

    /**
     * Acepta un objeto JSON, NDJSON (un hallazgo por línea) o, como último
     * recurso, texto con líneas "- fuente | tipo | severidad | detalle".
     */
    fun parse(name: String, bytes: ByteArray): ExposureReport {
        val text = String(bytes, Charsets.UTF_8).trim()
        if (text.startsWith("{") && text.contains("\"findings\"")) return parseObject(name, text)
        if (text.startsWith("{")) return parseNdjson(name, text)
        return parseText(name, text)
    }

    private fun parseObject(name: String, text: String): ExposureReport {
        val o = JSONObject(text)
        val arr = o.optJSONArray("findings")
        val findings = ArrayList<Finding>()
        if (arr != null) for (i in 0 until arr.length()) {
            val f = arr.getJSONObject(i)
            findings.add(
                Finding(
                    source = f.optString("source", "?"),
                    dataType = f.optString("data_type", f.optString("type", "?")),
                    severity = f.optString("severity", "med"),
                    detail = f.optString("detail", f.optString("summary", "")),
                    rawRef = f.optString("raw_ref").ifBlank { null },
                ),
            )
        }
        return ExposureReport(
            device = o.optString("device", "Flipper"),
            capturedAt = o.optString("captured_at", ""),
            summary = o.optString("summary", ""),
            findings = findings,
            source = name,
        )
    }

    private fun parseNdjson(name: String, text: String): ExposureReport {
        val findings = ArrayList<Finding>()
        for (line in text.lineSequence()) {
            val l = line.trim()
            if (!l.startsWith("{")) continue
            val f = JSONObject(l)
            findings.add(
                Finding(
                    source = f.optString("source", "?"),
                    dataType = f.optString("data_type", f.optString("type", "?")),
                    severity = f.optString("severity", "med"),
                    detail = f.optString("detail", f.optString("summary", "")),
                    rawRef = f.optString("raw_ref").ifBlank { null },
                ),
            )
        }
        return ExposureReport("Flipper", "", "", findings, name)
    }

    private fun parseText(name: String, text: String): ExposureReport {
        val findings = ArrayList<Finding>()
        for (line in text.lineSequence()) {
            val l = line.trim().removePrefix("-").trim()
            if (l.isEmpty() || !l.contains("|")) continue
            val p = l.split("|").map { it.trim() }
            findings.add(
                Finding(
                    source = p.getOrElse(0) { "?" },
                    dataType = p.getOrElse(1) { "?" },
                    severity = p.getOrElse(2) { "med" },
                    detail = p.getOrElse(3) { "" },
                ),
            )
        }
        return ExposureReport("Flipper", "", "", findings, name)
    }
}
