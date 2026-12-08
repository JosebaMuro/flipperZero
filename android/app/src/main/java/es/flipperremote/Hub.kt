package es.flipperremote

import android.app.Application
import es.flipperremote.ble.FlipperBle
import es.flipperremote.rpc.FlipperApi
import es.flipperremote.rpc.RpcClient
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow

/** Estado global de la app: una única conexión con el Flipper que sobrevive a la UI. */
class Hub : Application() {
    companion object {
        lateinit var instance: Hub
            private set
    }

    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    lateinit var ble: FlipperBle
        private set
    lateinit var rpc: RpcClient
        private set
    lateinit var api: FlipperApi
        private set

    /** Últimas líneas de registro, visibles en la pestaña Info. */
    val logLines = MutableStateFlow<List<String>>(emptyList())

    fun log(msg: String) {
        logLines.value = (logLines.value + msg).takeLast(200)
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        ble = FlipperBle(this, scope)
        rpc = RpcClient { bytes -> ble.send(bytes) }
        api = FlipperApi(rpc)
        ble.log = ::log
        ble.onBytes = { rpc.onBytes(it) }
        ble.onDisconnected = { rpc.failAll("Flipper desconectado") }
    }
}
