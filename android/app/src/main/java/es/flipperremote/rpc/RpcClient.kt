package es.flipperremote.rpc

import com.flipperdevices.protobuf.Flipper
import com.flipperdevices.protobuf.screen.Gui
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.withTimeout
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger

class RpcException(val status: Flipper.CommandStatus) : IOException("Flipper respondió ${status.name}")

/**
 * Cliente RPC protobuf del Flipper: mensajes PB.Main delimitados por longitud varint.
 * Las respuestas se emparejan por command_id; las que llevan has_next=true se acumulan.
 */
class RpcClient(private val send: suspend (ByteArray) -> Unit) {

    private class Pending {
        val parts = ArrayList<Flipper.Main>()
        val done = CompletableDeferred<List<Flipper.Main>>()
    }

    private val nextId = AtomicInteger(1)
    private val pending = ConcurrentHashMap<Int, Pending>()
    private val rx = ByteArrayOutputStream()

    /** Frames de pantalla (128x64, 1 bpp) enviados por el Flipper durante el streaming. */
    @Volatile var onScreenFrame: ((Gui.ScreenFrame) -> Unit)? = null

    // ------------------------------------------------------------ Recepción

    fun onBytes(bytes: ByteArray) = synchronized(rx) {
        rx.write(bytes)
        var buf = rx.toByteArray()
        var pos = 0
        while (true) {
            // Lee longitud varint
            var len = 0L
            var shift = 0
            var i = pos
            var complete = false
            while (i < buf.size && shift < 35) {
                val b = buf[i].toInt() and 0xff
                len = len or ((b and 0x7f).toLong() shl shift)
                i++
                if (b and 0x80 == 0) { complete = true; break }
                shift += 7
            }
            if (!complete || buf.size - i < len) break
            val end = i + len.toInt()
            val msg = try {
                Flipper.Main.parseFrom(buf.copyOfRange(i, end))
            } catch (e: Exception) {
                null
            }
            pos = end
            if (msg != null) dispatch(msg)
        }
        rx.reset()
        if (pos < buf.size) rx.write(buf, pos, buf.size - pos)
        buf = ByteArray(0)
    }

    private fun dispatch(m: Flipper.Main) {
        if (m.contentCase == Flipper.Main.ContentCase.GUI_SCREEN_FRAME) {
            onScreenFrame?.invoke(m.guiScreenFrame)
            return
        }
        val p = pending[m.commandId] ?: return
        synchronized(p) { p.parts.add(m) }
        if (!m.hasNext || m.commandStatus != Flipper.CommandStatus.OK) {
            pending.remove(m.commandId)
            p.done.complete(synchronized(p) { p.parts.toList() })
        }
    }

    fun failAll(reason: String) {
        val all = pending.values.toList()
        pending.clear()
        all.forEach { it.done.completeExceptionally(IOException(reason)) }
        synchronized(rx) { rx.reset() }
    }

    // ------------------------------------------------------------ Envío

    private fun encode(m: Flipper.Main): ByteArray {
        val out = ByteArrayOutputStream(m.serializedSize + 5)
        m.writeDelimitedTo(out)
        return out.toByteArray()
    }

    /**
     * Envía una petición (o una secuencia de partes con el mismo command_id y has_next)
     * y espera la respuesta completa. Lanza [RpcException] si el estado no es OK.
     */
    suspend fun call(
        parts: List<Flipper.Main.Builder>,
        timeoutMs: Long = 20_000,
        onPartSent: ((Int) -> Unit)? = null,
    ): List<Flipper.Main> {
        require(parts.isNotEmpty())
        val id = nextId.getAndIncrement().let { if (it == 0) nextId.getAndIncrement() else it }
        val p = Pending()
        pending[id] = p
        try {
            parts.forEachIndexed { idx, b ->
                send(encode(b.setCommandId(id).setHasNext(idx < parts.size - 1).build()))
                onPartSent?.invoke(idx)
            }
            val res = withTimeout(timeoutMs) { p.done.await() }
            val last = res.last()
            if (last.commandStatus != Flipper.CommandStatus.OK) throw RpcException(last.commandStatus)
            return res
        } finally {
            pending.remove(id)
        }
    }

    suspend fun call(b: Flipper.Main.Builder, timeoutMs: Long = 20_000) = call(listOf(b), timeoutMs)

    /** Envía sin esperar respuesta (p. ej. reinicio, que corta la conexión). */
    suspend fun fire(b: Flipper.Main.Builder) {
        send(encode(b.setCommandId(nextId.getAndIncrement()).build()))
    }
}
