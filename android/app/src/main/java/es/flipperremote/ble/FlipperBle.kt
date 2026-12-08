package es.flipperremote.ble

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothGattDescriptor
import android.bluetooth.BluetoothProfile
import android.bluetooth.BluetoothStatusCodes
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeout
import java.io.IOException
import java.util.UUID
import java.util.concurrent.atomic.AtomicLong

/**
 * Transporte BLE con el servicio "serial" del Flipper Zero.
 *
 * - RX (0x...62fe): el móvil escribe aquí los bytes RPC.
 * - TX (0x...61fe): el Flipper envía indicaciones con los bytes RPC de respuesta.
 * - FLOW (0x...63fe): notifica (uint32 big-endian) cuántos bytes libres tiene el buffer del Flipper.
 *
 * Todas las operaciones GATT se serializan (Android solo admite una a la vez).
 */
@SuppressLint("MissingPermission")
class FlipperBle(private val ctx: Context, private val scope: CoroutineScope) {

    companion object {
        val SERVICE: UUID = UUID.fromString("8fe5b3d5-2e7f-4a98-2a48-7acc60fe0000")
        val TX: UUID = UUID.fromString("19ed82ae-ed21-4c9d-4145-228e61fe0000")
        val RX: UUID = UUID.fromString("19ed82ae-ed21-4c9d-4145-228e62fe0000")
        val FLOW: UUID = UUID.fromString("19ed82ae-ed21-4c9d-4145-228e63fe0000")
        val CCCD: UUID = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb")
    }

    enum class State { DISCONNECTED, BONDING, CONNECTING, READY }

    val state = MutableStateFlow(State.DISCONNECTED)
    val deviceName = MutableStateFlow<String?>(null)

    /** Bytes recibidos del Flipper (TX). Se llama desde un hilo del stack Bluetooth. */
    var onBytes: ((ByteArray) -> Unit)? = null
    var onDisconnected: (() -> Unit)? = null
    var log: (String) -> Unit = {}

    private var gatt: BluetoothGatt? = null
    private var rxChar: BluetoothGattCharacteristic? = null
    private var mtu = 23
    private val credit = AtomicLong(0)
    private val creditSignal = Channel<Unit>(Channel.CONFLATED)
    private val opMutex = Mutex()
    @Volatile private var opDone: CompletableDeferred<Int>? = null
    @Volatile private var connectWaiter: CompletableDeferred<Boolean>? = null
    private var outgoing = Channel<ByteArray>(8)
    private var writerJob: Job? = null
    val bytesSent = AtomicLong(0)

    // ---------------------------------------------------------------- API pública

    suspend fun connect(device: BluetoothDevice) {
        disconnect()
        deviceName.value = device.name ?: device.address
        try {
            if (device.bondState != BluetoothDevice.BOND_BONDED) {
                state.value = State.BONDING
                log("Emparejando: introduce en el móvil el PIN que muestra el Flipper")
                bond(device)
            }
            state.value = State.CONNECTING
            val waiter = CompletableDeferred<Boolean>()
            connectWaiter = waiter
            gatt = device.connectGatt(ctx, false, callback, BluetoothDevice.TRANSPORT_LE)
            val ok = withTimeout(20_000) { waiter.await() }
            if (!ok) throw IOException("No se pudo conectar")

            gattOp { it.requestMtu(512) }
            gatt?.requestConnectionPriority(BluetoothGatt.CONNECTION_PRIORITY_HIGH)
            check(gattOp { it.discoverServices() } == BluetoothGatt.GATT_SUCCESS) { "Fallo al descubrir servicios" }

            val svc = gatt?.getService(SERVICE)
                ?: throw IOException("Este dispositivo no expone el servicio serie del Flipper")
            val tx = svc.getCharacteristic(TX) ?: throw IOException("Falta característica TX")
            val flow = svc.getCharacteristic(FLOW) ?: throw IOException("Falta característica FLOW")
            rxChar = svc.getCharacteristic(RX) ?: throw IOException("Falta característica RX")

            enableNotify(tx, indicate = true)
            enableNotify(flow, indicate = false)
            gattOp { it.readCharacteristic(flow) } // rellena el crédito inicial

            outgoing = Channel(8)
            startWriter()
            state.value = State.READY
            log("Conectado a ${deviceName.value} (MTU $mtu)")
        } catch (e: Exception) {
            disconnect()
            throw e
        }
    }

    /** Encola bytes para enviarlos al Flipper respetando el control de flujo. */
    suspend fun send(data: ByteArray) {
        if (state.value != State.READY) throw IOException("Flipper no conectado")
        outgoing.send(data)
    }

    fun disconnect() {
        writerJob?.cancel()
        writerJob = null
        outgoing.close()
        val g = gatt
        gatt = null
        rxChar = null
        if (g != null) {
            try { g.disconnect() } catch (_: Exception) {}
            try { g.close() } catch (_: Exception) {}
        }
        opDone?.complete(-1)
        connectWaiter?.complete(false)
        if (state.value != State.DISCONNECTED) {
            state.value = State.DISCONNECTED
            onDisconnected?.invoke()
        }
    }

    // ---------------------------------------------------------------- Internos

    private suspend fun bond(device: BluetoothDevice) {
        val result = CompletableDeferred<Boolean>()
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(c: Context, i: Intent) {
                @Suppress("DEPRECATION")
                val d: BluetoothDevice? = i.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
                if (d?.address != device.address) return
                when (i.getIntExtra(BluetoothDevice.EXTRA_BOND_STATE, BluetoothDevice.ERROR)) {
                    BluetoothDevice.BOND_BONDED -> result.complete(true)
                    BluetoothDevice.BOND_NONE -> result.complete(false)
                }
            }
        }
        val filter = IntentFilter(BluetoothDevice.ACTION_BOND_STATE_CHANGED)
        if (Build.VERSION.SDK_INT >= 33) ctx.registerReceiver(receiver, filter, Context.RECEIVER_EXPORTED)
        else ctx.registerReceiver(receiver, filter)
        try {
            if (!device.createBond()) throw IOException("El sistema rechazó el emparejamiento")
            val ok = withTimeout(90_000) { result.await() }
            if (!ok) throw IOException("Emparejamiento cancelado o PIN incorrecto")
        } finally {
            try { ctx.unregisterReceiver(receiver) } catch (_: Exception) {}
        }
    }

    /** Ejecuta una operación GATT y espera su callback. Devuelve el status GATT. */
    private suspend fun gattOp(timeoutMs: Long = 10_000, start: (BluetoothGatt) -> Boolean): Int =
        opMutex.withLock {
            repeat(50) {
                val g = gatt ?: throw IOException("Desconectado")
                val d = CompletableDeferred<Int>()
                opDone = d
                if (start(g)) {
                    try {
                        val st = withTimeout(timeoutMs) { d.await() }
                        if (st == -1) throw IOException("Desconectado")
                        return@withLock st
                    } finally {
                        opDone = null
                    }
                }
                opDone = null
                delay(10) // pila ocupada: reintentar
            }
            throw IOException("La pila Bluetooth no acepta la operación")
        }

    @Suppress("DEPRECATION")
    private suspend fun enableNotify(c: BluetoothGattCharacteristic, indicate: Boolean) {
        val g = gatt ?: throw IOException("Desconectado")
        g.setCharacteristicNotification(c, true)
        val d = c.getDescriptor(CCCD) ?: throw IOException("Falta descriptor CCCD")
        val value = if (indicate) BluetoothGattDescriptor.ENABLE_INDICATION_VALUE
        else BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE
        val st = gattOp { gg ->
            if (Build.VERSION.SDK_INT >= 33) gg.writeDescriptor(d, value) == BluetoothStatusCodes.SUCCESS
            else { d.value = value; gg.writeDescriptor(d) }
        }
        if (st != BluetoothGatt.GATT_SUCCESS) throw IOException("No se pudo activar notificaciones (status $st)")
    }

    private fun startWriter() {
        val ch = outgoing
        writerJob = scope.launch(Dispatchers.IO) {
            try {
                for (data in ch) {
                    var off = 0
                    while (off < data.size) {
                        while (credit.get() <= 0) creditSignal.receive()
                        val n = minOf(data.size - off, mtu - 3, credit.get().toInt())
                        val chunk = data.copyOfRange(off, off + n)
                        val st = gattOp { g -> writeRx(g, chunk) }
                        if (st != BluetoothGatt.GATT_SUCCESS) throw IOException("Error de escritura BLE ($st)")
                        credit.addAndGet(-n.toLong())
                        bytesSent.addAndGet(n.toLong())
                        off += n
                    }
                }
            } catch (e: Exception) {
                log("Escritor BLE detenido: ${e.message}")
            }
        }
    }

    @Suppress("DEPRECATION")
    private fun writeRx(g: BluetoothGatt, chunk: ByteArray): Boolean {
        val rx = rxChar ?: return false
        val type = BluetoothGattCharacteristic.WRITE_TYPE_NO_RESPONSE
        return if (Build.VERSION.SDK_INT >= 33) {
            g.writeCharacteristic(rx, chunk, type) == BluetoothStatusCodes.SUCCESS
        } else {
            rx.writeType = type
            rx.value = chunk
            g.writeCharacteristic(rx)
        }
    }

    private fun handleValue(uuid: UUID, value: ByteArray) {
        when (uuid) {
            TX -> onBytes?.invoke(value)
            FLOW -> if (value.size >= 4) {
                val free = ((value[0].toLong() and 0xff) shl 24) or ((value[1].toLong() and 0xff) shl 16) or
                    ((value[2].toLong() and 0xff) shl 8) or (value[3].toLong() and 0xff)
                credit.set(free)
                creditSignal.trySend(Unit)
            }
        }
    }

    private val callback = object : BluetoothGattCallback() {
        override fun onConnectionStateChange(g: BluetoothGatt, status: Int, newState: Int) {
            if (newState == BluetoothProfile.STATE_CONNECTED && status == BluetoothGatt.GATT_SUCCESS) {
                connectWaiter?.complete(true)
            } else if (newState == BluetoothProfile.STATE_DISCONNECTED) {
                connectWaiter?.complete(false)
                if (g == gatt) {
                    log("Flipper desconectado (status $status)")
                    scope.launch { disconnect() }
                } else {
                    g.close()
                }
            }
        }

        override fun onMtuChanged(g: BluetoothGatt, newMtu: Int, status: Int) {
            if (status == BluetoothGatt.GATT_SUCCESS) mtu = newMtu
            opDone?.complete(status)
        }

        override fun onServicesDiscovered(g: BluetoothGatt, status: Int) {
            opDone?.complete(status)
        }

        override fun onDescriptorWrite(g: BluetoothGatt, d: BluetoothGattDescriptor, status: Int) {
            opDone?.complete(status)
        }

        override fun onCharacteristicWrite(g: BluetoothGatt, c: BluetoothGattCharacteristic, status: Int) {
            opDone?.complete(status)
        }

        override fun onCharacteristicRead(
            g: BluetoothGatt, c: BluetoothGattCharacteristic, value: ByteArray, status: Int,
        ) {
            if (status == BluetoothGatt.GATT_SUCCESS) handleValue(c.uuid, value)
            opDone?.complete(status)
        }

        @Deprecated("API < 33")
        @Suppress("DEPRECATION")
        override fun onCharacteristicRead(g: BluetoothGatt, c: BluetoothGattCharacteristic, status: Int) {
            if (Build.VERSION.SDK_INT >= 33) return
            if (status == BluetoothGatt.GATT_SUCCESS) handleValue(c.uuid, c.value ?: ByteArray(0))
            opDone?.complete(status)
        }

        override fun onCharacteristicChanged(g: BluetoothGatt, c: BluetoothGattCharacteristic, value: ByteArray) {
            handleValue(c.uuid, value)
        }

        @Deprecated("API < 33")
        @Suppress("DEPRECATION")
        override fun onCharacteristicChanged(g: BluetoothGatt, c: BluetoothGattCharacteristic) {
            if (Build.VERSION.SDK_INT >= 33) return
            handleValue(c.uuid, c.value ?: ByteArray(0))
        }
    }
}
