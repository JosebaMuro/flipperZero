package net.bruce.m5flasher

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.security.MessageDigest

/**
 * Prueba end-to-end del protocolo contra un ROM falso en memoria: valida el
 * framing SLIP (ida y vuelta), el flujo comando/respuesta, el orden de bloques,
 * el relleno del ultimo bloque y la verificacion MD5. No sustituye la prueba en
 * hardware real, pero fija la logica del protocolo.
 */
class EspLoaderTest {

    private val SLIP_END = 0xC0
    private val SLIP_ESC = 0xDB
    private val SLIP_ESC_END = 0xDC
    private val SLIP_ESC_ESC = 0xDD

    private fun slipEncode(packet: ByteArray): ByteArray {
        val out = ArrayList<Byte>()
        out.add(SLIP_END.toByte())
        for (b in packet) when (b.toInt() and 0xFF) {
            SLIP_END -> { out.add(SLIP_ESC.toByte()); out.add(SLIP_ESC_END.toByte()) }
            SLIP_ESC -> { out.add(SLIP_ESC.toByte()); out.add(SLIP_ESC_ESC.toByte()) }
            else -> out.add(b)
        }
        out.add(SLIP_END.toByte())
        return out.toByteArray()
    }

    private fun le32(v: Long) = byteArrayOf(
        (v and 0xFF).toByte(), ((v ushr 8) and 0xFF).toByte(),
        ((v ushr 16) and 0xFF).toByte(), ((v ushr 24) and 0xFF).toByte(),
    )

    private fun response(cmd: Int, value: Long = 0, data: ByteArray = byteArrayOf(0, 0)): ByteArray {
        val pkt = ByteArray(8 + data.size)
        pkt[0] = 0x01; pkt[1] = cmd.toByte()
        pkt[2] = (data.size and 0xFF).toByte(); pkt[3] = ((data.size ushr 8) and 0xFF).toByte()
        System.arraycopy(le32(value), 0, pkt, 4, 4)
        System.arraycopy(data, 0, pkt, 8, data.size)
        return slipEncode(pkt)
    }

    /** ROM falso: decodifica peticiones y encola respuestas validas. */
    private inner class FakeRom : EspLoader.SerialIo {
        val rx = ArrayDeque<Byte>()          // bytes hacia el loader
        val inBuf = ArrayList<Byte>()        // bytes desde el loader (acumulador SLIP)
        var beginOffset = 0L
        val flash = HashMap<Int, Byte>()

        override fun write(data: ByteArray) {
            for (b in data) inBuf.add(b)
            // Extrae tramas completas.
            var start = -1; var i = 0
            val consumedTo = intArrayOf(-1)
            while (i < inBuf.size) {
                if ((inBuf[i].toInt() and 0xFF) == SLIP_END) {
                    if (start == -1) start = i
                    else if (i > start + 1) { handle(decode(inBuf.subList(start + 1, i).toByteArray())); consumedTo[0] = i; start = i }
                    else start = i
                }
                i++
            }
            if (consumedTo[0] >= 0) {
                val rest = ArrayList(inBuf.subList(consumedTo[0], inBuf.size)); inBuf.clear(); inBuf.addAll(rest)
            }
        }

        private fun decode(raw: ByteArray): ByteArray {
            val out = ArrayList<Byte>(); var j = 0
            while (j < raw.size) {
                val c = raw[j].toInt() and 0xFF
                if (c == SLIP_ESC && j + 1 < raw.size) {
                    when (raw[j + 1].toInt() and 0xFF) {
                        SLIP_ESC_END -> out.add(SLIP_END.toByte())
                        SLIP_ESC_ESC -> out.add(SLIP_ESC.toByte())
                        else -> out.add(raw[j])
                    }; j += 2
                } else { out.add(raw[j]); j++ }
            }
            return out.toByteArray()
        }

        private fun readLe32(d: ByteArray, off: Int): Long {
            return ((d[off].toInt() and 0xFF).toLong()) or ((d[off + 1].toInt() and 0xFF).toLong() shl 8) or
                ((d[off + 2].toInt() and 0xFF).toLong() shl 16) or ((d[off + 3].toInt() and 0xFF).toLong() shl 24)
        }

        private fun enqueue(bytes: ByteArray) { for (b in bytes) rx.addLast(b) }

        private fun handle(pkt: ByteArray) {
            if (pkt.size < 8) return
            val cmd = pkt[1].toInt() and 0xFF
            val size = (pkt[2].toInt() and 0xFF) or ((pkt[3].toInt() and 0xFF) shl 8)
            val payload = pkt.copyOfRange(8, 8 + size)
            when (cmd) {
                EspLoader.CMD_SYNC -> enqueue(response(cmd))
                EspLoader.CMD_SPI_ATTACH -> enqueue(response(cmd))
                EspLoader.CMD_SPI_SET_PARAMS -> enqueue(response(cmd))
                EspLoader.CMD_FLASH_BEGIN -> { beginOffset = readLe32(payload, 12); enqueue(response(cmd)) }
                EspLoader.CMD_FLASH_DATA -> {
                    val dlen = readLe32(payload, 0).toInt()
                    val seq = readLe32(payload, 4).toInt()
                    val block = payload.copyOfRange(16, 16 + dlen)
                    val base = (beginOffset + seq.toLong() * EspLoader.FLASH_BLOCK).toInt()
                    for (k in block.indices) flash[base + k] = block[k]
                    enqueue(response(cmd))
                }
                EspLoader.CMD_SPI_FLASH_MD5 -> {
                    val off = readLe32(payload, 0).toInt()
                    val len = readLe32(payload, 4).toInt()
                    val buf = ByteArray(len) { (flash[off + it] ?: 0xFF.toByte()) }
                    val md5 = MessageDigest.getInstance("MD5").digest(buf)
                    val hex = md5.joinToString("") { "%02x".format(it.toInt() and 0xFF) }
                    enqueue(response(cmd, 0, hex.toByteArray(Charsets.US_ASCII) + byteArrayOf(0, 0)))
                }
                EspLoader.CMD_FLASH_END -> enqueue(response(cmd))
            }
        }

        override fun read(timeoutMs: Int): ByteArray {
            if (rx.isEmpty()) return ByteArray(0)
            val n = minOf(rx.size, 512)
            val out = ByteArray(n)
            for (k in 0 until n) out[k] = rx.removeFirst()
            return out
        }

        override fun setDtr(value: Boolean) {}
        override fun setRts(value: Boolean) {}
        override fun purge() {}
        override fun sleep(ms: Long) {}

        fun flashImage(size: Int): ByteArray = ByteArray(size) { (flash[it] ?: 0xFF.toByte()) }
    }

    @Test
    fun flashesImageEndToEnd() {
        val rom = FakeRom()
        val loader = EspLoader(rom)
        // Imagen que NO es multiplo del tamano de bloque, para probar el relleno.
        val image = ByteArray(1024 * 2 + 300) { (it % 251).toByte() }
        var lastProgress = 0
        loader.flashImage(image, 0) { p -> lastProgress = p }

        assertEquals(100, lastProgress)
        // Los primeros image.size bytes de la flash deben coincidir exactamente.
        val written = rom.flashImage(image.size)
        assertArrayEquals(image, written)
        // El resto del ultimo bloque debe ser relleno 0xFF.
        val fullBlocks = (image.size + EspLoader.FLASH_BLOCK - 1) / EspLoader.FLASH_BLOCK
        val padded = rom.flashImage(fullBlocks * EspLoader.FLASH_BLOCK)
        for (k in image.size until padded.size) assertEquals(0xFF.toByte(), padded[k])
    }

    @Test
    fun syncSucceedsWithFakeRom() {
        val rom = FakeRom()
        val loader = EspLoader(rom)
        loader.sync() // no debe lanzar
        assertTrue(true)
    }
}
