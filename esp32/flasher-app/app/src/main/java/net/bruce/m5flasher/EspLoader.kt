package net.bruce.m5flasher

import java.security.MessageDigest

/**
 * Implementacion del protocolo serie del ROM bootloader de la ESP32
 * (esptool "classic", sin stub) suficiente para escribir una imagen fusionada
 * en la flash de un M5StickC Plus2 (ESP32-PICO, 8 MB) por USB-OTG.
 *
 * Referencia: Espressif esptool serial protocol
 *   https://docs.espressif.com/projects/esptool/en/latest/esp32/advanced-topics/serial-protocol.html
 *
 * La capa de transporte (USB serie) se inyecta via [SerialIo], de modo que la
 * logica del protocolo es pura y testeable sin Android.
 */
class EspLoader(
    private val io: SerialIo,
    private val log: (String) -> Unit = {},
) {
    /** Transporte serie minimo que necesita el loader. */
    interface SerialIo {
        /** Escribe todos los bytes. */
        fun write(data: ByteArray)
        /** Lee los bytes disponibles hasta [timeoutMs]; puede devolver vacio. */
        fun read(timeoutMs: Int): ByteArray
        fun setDtr(value: Boolean)
        fun setRts(value: Boolean)
        /** Descarta lo que haya en el buffer de entrada. */
        fun purge()
        fun sleep(ms: Long)
    }

    class EspException(msg: String) : Exception(msg)

    companion object {
        // Opcodes del ROM loader.
        const val CMD_FLASH_BEGIN = 0x02
        const val CMD_FLASH_DATA = 0x03
        const val CMD_FLASH_END = 0x04
        const val CMD_SYNC = 0x08
        const val CMD_SPI_SET_PARAMS = 0x0B
        const val CMD_SPI_ATTACH = 0x0D
        const val CMD_CHANGE_BAUDRATE = 0x0F
        const val CMD_SPI_FLASH_MD5 = 0x13

        const val FLASH_BLOCK = 0x400 // 1024 B por bloque en el ROM loader
        const val ESP32_FLASH_SIZE = 0x800000 // 8 MB
        const val STATUS_BYTES = 2 // el ROM loader usa 2 bytes de estado

        private const val SLIP_END = 0xC0
        private const val SLIP_ESC = 0xDB
        private const val SLIP_ESC_END = 0xDC
        private const val SLIP_ESC_ESC = 0xDD
    }

    // ---------------- SLIP ----------------

    private fun slipEncode(packet: ByteArray): ByteArray {
        val out = ArrayList<Byte>(packet.size + 8)
        out.add(SLIP_END.toByte())
        for (b in packet) {
            when (b.toInt() and 0xFF) {
                SLIP_END -> { out.add(SLIP_ESC.toByte()); out.add(SLIP_ESC_END.toByte()) }
                SLIP_ESC -> { out.add(SLIP_ESC.toByte()); out.add(SLIP_ESC_ESC.toByte()) }
                else -> out.add(b)
            }
        }
        out.add(SLIP_END.toByte())
        return out.toByteArray()
    }

    // Buffer de recepcion para ir extrayendo tramas SLIP completas.
    private val rxBuffer = ArrayList<Byte>()

    /** Extrae la siguiente trama SLIP del buffer, leyendo mas bytes si hace falta. */
    private fun readSlipFrame(timeoutMs: Int): ByteArray? {
        val deadline = System.currentTimeMillis() + timeoutMs
        while (true) {
            // Busca una trama completa 0xC0 ... 0xC0 en el buffer.
            var start = -1
            var i = 0
            while (i < rxBuffer.size) {
                if ((rxBuffer[i].toInt() and 0xFF) == SLIP_END) {
                    if (start == -1) {
                        start = i
                    } else if (i > start + 1) {
                        // Trama entre start y i (ambos 0xC0).
                        val raw = rxBuffer.subList(start + 1, i).toByteArray()
                        // Elimina lo consumido (incluido el 0xC0 de cierre).
                        val remaining = ArrayList(rxBuffer.subList(i, rxBuffer.size))
                        rxBuffer.clear(); rxBuffer.addAll(remaining)
                        return slipDecode(raw)
                    } else {
                        // 0xC0 0xC0 seguidos: reinicia el inicio.
                        start = i
                    }
                }
                i++
            }
            if (System.currentTimeMillis() >= deadline) return null
            val chunk = io.read((deadline - System.currentTimeMillis()).toInt().coerceIn(1, timeoutMs))
            if (chunk.isNotEmpty()) for (b in chunk) rxBuffer.add(b)
        }
    }

    private fun slipDecode(raw: ByteArray): ByteArray {
        val out = ArrayList<Byte>(raw.size)
        var j = 0
        while (j < raw.size) {
            val c = raw[j].toInt() and 0xFF
            if (c == SLIP_ESC && j + 1 < raw.size) {
                val n = raw[j + 1].toInt() and 0xFF
                when (n) {
                    SLIP_ESC_END -> out.add(SLIP_END.toByte())
                    SLIP_ESC_ESC -> out.add(SLIP_ESC.toByte())
                    else -> out.add(raw[j])
                }
                j += 2
            } else {
                out.add(raw[j]); j++
            }
        }
        return out.toByteArray()
    }

    // ---------------- empaquetado de comandos ----------------

    private fun le32(v: Long): ByteArray = byteArrayOf(
        (v and 0xFF).toByte(),
        ((v ushr 8) and 0xFF).toByte(),
        ((v ushr 16) and 0xFF).toByte(),
        ((v ushr 24) and 0xFF).toByte(),
    )

    private fun buildPacket(cmd: Int, data: ByteArray, checksum: Long): ByteArray {
        val pkt = ByteArray(8 + data.size)
        pkt[0] = 0x00 // request
        pkt[1] = cmd.toByte()
        pkt[2] = (data.size and 0xFF).toByte()
        pkt[3] = ((data.size ushr 8) and 0xFF).toByte()
        val cs = le32(checksum)
        System.arraycopy(cs, 0, pkt, 4, 4)
        System.arraycopy(data, 0, pkt, 8, data.size)
        return pkt
    }

    data class Response(val value: Long, val data: ByteArray)

    /** Envia un comando y espera la respuesta con el mismo opcode. */
    private fun command(
        cmd: Int, data: ByteArray = ByteArray(0), checksum: Long = 0,
        timeoutMs: Int = 3000, attempts: Int = 1,
    ): Response {
        var last: String = "sin respuesta"
        repeat(attempts) {
            io.write(slipEncode(buildPacket(cmd, data, checksum)))
            val r = awaitResponse(cmd, timeoutMs)
            if (r != null) return r
            last = "timeout"
        }
        throw EspException("comando 0x%02X: %s".format(cmd, last))
    }

    private fun awaitResponse(cmd: Int, timeoutMs: Int): Response? {
        val deadline = System.currentTimeMillis() + timeoutMs
        while (System.currentTimeMillis() < deadline) {
            val frame = readSlipFrame((deadline - System.currentTimeMillis()).toInt().coerceAtLeast(1))
                ?: continue
            if (frame.size < 8) continue
            if ((frame[0].toInt() and 0xFF) != 0x01) continue // direccion respuesta
            if ((frame[1].toInt() and 0xFF) != cmd) continue // opcode distinto -> descarta
            val size = (frame[2].toInt() and 0xFF) or ((frame[3].toInt() and 0xFF) shl 8)
            val value = ((frame[4].toInt() and 0xFF).toLong()) or
                ((frame[5].toInt() and 0xFF).toLong() shl 8) or
                ((frame[6].toInt() and 0xFF).toLong() shl 16) or
                ((frame[7].toInt() and 0xFF).toLong() shl 24)
            val payload = if (frame.size >= 8 + size) frame.copyOfRange(8, 8 + size)
                          else frame.copyOfRange(8, frame.size)
            return Response(value, payload)
        }
        return null
    }

    private fun checkStatus(cmd: Int, r: Response) {
        if (r.data.size >= STATUS_BYTES) {
            val status = r.data[r.data.size - STATUS_BYTES].toInt() and 0xFF
            if (status != 0) {
                val err = r.data[r.data.size - STATUS_BYTES + 1].toInt() and 0xFF
                throw EspException("comando 0x%02X fallo (status=%d err=0x%02X)".format(cmd, status, err))
            }
        }
    }

    // ---------------- secuencia de alto nivel ----------------

    /** Reset "classic" de esptool: deja la ESP32 en modo descarga (download). */
    fun resetToBootloader() {
        io.setDtr(false)      // IO0 = alto
        io.setRts(true)       // EN = bajo (reset)
        io.sleep(100)
        io.setDtr(true)       // IO0 = bajo (entrar en bootloader)
        io.setRts(false)      // EN = alto (sale del reset)
        io.sleep(50)
        io.setDtr(false)      // suelta IO0
        io.sleep(50)
        io.purge()
        rxBuffer.clear()
    }

    /** Reset normal para arrancar el firmware recien escrito. */
    fun hardReset() {
        io.setRts(true)   // EN bajo
        io.sleep(100)
        io.setRts(false)  // EN alto -> arranca
        io.setDtr(false)
    }

    /** Sincroniza con el ROM loader. Lanza excepcion si no responde. */
    fun sync() {
        val payload = ByteArray(36)
        payload[0] = 0x07; payload[1] = 0x07; payload[2] = 0x12; payload[3] = 0x20
        for (k in 4 until 36) payload[k] = 0x55
        var lastErr: Exception? = null
        for (attempt in 1..3) {
            resetToBootloader()
            io.purge(); rxBuffer.clear()
            for (s in 1..7) {
                try {
                    io.write(slipEncode(buildPacket(CMD_SYNC, payload, 0)))
                    val r = awaitResponse(CMD_SYNC, 150)
                    if (r != null) {
                        // Vacia respuestas de sync sobrantes.
                        repeat(8) { awaitResponse(CMD_SYNC, 50) }
                        log("Sincronizado con el ROM loader.")
                        return
                    }
                } catch (e: Exception) { lastErr = e }
            }
        }
        throw EspException("No se pudo sincronizar (reset OTG). " + (lastErr?.message ?: ""))
    }

    private fun spiAttach() {
        // ROM: dos palabras (pines por defecto + reservado).
        checkStatus(CMD_SPI_ATTACH, command(CMD_SPI_ATTACH, le32(0) + le32(0), timeoutMs = 3000, attempts = 2))
    }

    private fun spiSetParams(flashSize: Long = ESP32_FLASH_SIZE.toLong()) {
        val data = le32(0) + le32(flashSize) + le32(0x10000) + le32(0x1000) + le32(0x100) + le32(0xFFFF)
        checkStatus(CMD_SPI_SET_PARAMS, command(CMD_SPI_SET_PARAMS, data, timeoutMs = 3000, attempts = 2))
    }

    private fun flashBegin(size: Long, offset: Long) {
        val numBlocks = (size + FLASH_BLOCK - 1) / FLASH_BLOCK
        val data = le32(size) + le32(numBlocks) + le32(FLASH_BLOCK.toLong()) + le32(offset)
        // El borrado puede tardar varios segundos en una region grande.
        checkStatus(CMD_FLASH_BEGIN, command(CMD_FLASH_BEGIN, data, timeoutMs = 30000, attempts = 1))
    }

    private fun checksumOf(data: ByteArray): Long {
        var cs = 0xEF
        for (b in data) cs = cs xor (b.toInt() and 0xFF)
        return (cs and 0xFF).toLong()
    }

    private fun flashBlock(block: ByteArray, seq: Int) {
        val header = le32(block.size.toLong()) + le32(seq.toLong()) + le32(0) + le32(0)
        checkStatus(
            CMD_FLASH_DATA,
            command(CMD_FLASH_DATA, header + block, checksumOf(block), timeoutMs = 5000, attempts = 2),
        )
    }

    private fun flashEnd(reboot: Boolean) {
        // param: 0 = reiniciar, 1 = quedarse en el loader.
        val param = if (reboot) 0L else 1L
        try {
            command(CMD_FLASH_END, le32(param), timeoutMs = 2000, attempts = 1)
        } catch (e: Exception) {
            // Tras FLASH_END el chip puede reiniciarse antes de responder; no es error.
            log("FLASH_END sin respuesta (normal si reinicia).")
        }
    }

    /** MD5 de la flash escrita (verificacion de integridad). */
    private fun flashMd5(offset: Long, size: Long): String? {
        return try {
            val data = le32(offset) + le32(size) + le32(0) + le32(0)
            val r = command(CMD_SPI_FLASH_MD5, data, timeoutMs = 10000, attempts = 1)
            // ROM: 32 bytes ASCII hex (+ status). Quita los STATUS_BYTES finales.
            val body = if (r.data.size > STATUS_BYTES) r.data.copyOfRange(0, r.data.size - STATUS_BYTES) else r.data
            if (body.size >= 32) String(body, 0, 32, Charsets.US_ASCII).lowercase() else null
        } catch (e: Exception) {
            log("MD5 no disponible: ${e.message}")
            null
        }
    }

    private fun md5Hex(data: ByteArray): String {
        val d = MessageDigest.getInstance("MD5").digest(data)
        val sb = StringBuilder()
        for (b in d) sb.append("%02x".format(b.toInt() and 0xFF))
        return sb.toString()
    }

    /**
     * Flashea [image] (imagen fusionada) en [offset] (0x0 para la imagen de
     * Bruce). Informa del progreso 0..100 por [onProgress].
     */
    fun flashImage(image: ByteArray, offset: Long = 0, onProgress: (Int) -> Unit = {}) {
        log("Conectando...")
        sync()
        spiAttach()
        spiSetParams()
        log("Borrando flash y preparando escritura (${image.size} B)...")
        flashBegin(image.size.toLong(), offset)

        val total = (image.size + FLASH_BLOCK - 1) / FLASH_BLOCK
        var seq = 0
        var pos = 0
        while (pos < image.size) {
            val end = minOf(pos + FLASH_BLOCK, image.size)
            var block = image.copyOfRange(pos, end)
            if (block.size < FLASH_BLOCK) {
                // Relleno con 0xFF hasta el tamano de bloque.
                val padded = ByteArray(FLASH_BLOCK) { 0xFF.toByte() }
                System.arraycopy(block, 0, padded, 0, block.size)
                block = padded
            }
            flashBlock(block, seq)
            seq++; pos = end
            onProgress((seq * 100 / total).coerceIn(0, 100))
        }
        log("Escritura completa. Verificando MD5...")
        val romMd5 = flashMd5(offset, image.size.toLong())
        if (romMd5 != null) {
            val localMd5 = md5Hex(image)
            if (romMd5 == localMd5) log("MD5 OK: $localMd5")
            else log("AVISO: MD5 no coincide\n  flash=$romMd5\n  bin  =$localMd5")
        }
        flashEnd(reboot = true)
        hardReset()
        log("Hecho. El dispositivo deberia arrancar Bruce.")
    }
}
