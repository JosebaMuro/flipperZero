package net.bruce.m5flasher

import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : AppCompatActivity() {

    private val ACTION_USB_PERMISSION = "net.bruce.m5flasher.USB_PERMISSION"
    private val RELEASES_API = "https://api.github.com/repos/JosebaMuro/flipperZero/releases"
    private val FW_ASSET = "Bruce-m5stack-cplus2.bin"

    private lateinit var usbManager: UsbManager
    private lateinit var statusView: TextView
    private lateinit var fwInfo: TextView
    private lateinit var logView: TextView
    private lateinit var logScroll: ScrollView
    private lateinit var progress: ProgressBar
    private lateinit var btnFlash: Button

    @Volatile private var firmware: ByteArray? = null
    @Volatile private var busy = false

    private val pickFile = registerForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        if (uri != null) loadFirmwareFromUri(uri)
    }

    private val usbReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            if (intent.action == ACTION_USB_PERMISSION) {
                val granted = intent.getBooleanExtra(UsbManager.EXTRA_PERMISSION_GRANTED, false)
                val device: UsbDevice? = intent.getParcelableExtra(UsbManager.EXTRA_DEVICE)
                if (granted && device != null) startFlashing(device)
                else log("Permiso USB denegado.")
            } else if (intent.action == UsbManager.ACTION_USB_DEVICE_ATTACHED ||
                       intent.action == UsbManager.ACTION_USB_DEVICE_DETACHED) {
                refreshDevice()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        usbManager = getSystemService(Context.USB_SERVICE) as UsbManager

        statusView = findViewById(R.id.status)
        fwInfo = findViewById(R.id.fwInfo)
        logView = findViewById(R.id.log)
        logScroll = findViewById(R.id.logScroll)
        progress = findViewById(R.id.progress)
        btnFlash = findViewById(R.id.btnFlash)

        findViewById<Button>(R.id.btnPick).setOnClickListener {
            pickFile.launch(arrayOf("application/octet-stream", "*/*"))
        }
        findViewById<Button>(R.id.btnDownload).setOnClickListener { downloadFirmware() }
        btnFlash.setOnClickListener { requestPermissionAndFlash() }

        val filter = IntentFilter(ACTION_USB_PERMISSION).apply {
            addAction(UsbManager.ACTION_USB_DEVICE_ATTACHED)
            addAction(UsbManager.ACTION_USB_DEVICE_DETACHED)
        }
        ContextCompat.registerReceiver(this, usbReceiver, filter, ContextCompat.RECEIVER_NOT_EXPORTED)

        log("Conecta el M5StickC Plus2 por USB-OTG, elige o descarga el firmware y pulsa Flashear.")
        refreshDevice()
        updateFlashButton()
    }

    override fun onResume() { super.onResume(); refreshDevice() }

    override fun onDestroy() {
        super.onDestroy()
        try { unregisterReceiver(usbReceiver) } catch (e: Exception) {}
    }

    // ---------------- dispositivo ----------------

    private fun refreshDevice() {
        val dev = SerialFinder.firstDevice(usbManager)
        statusView.text = if (dev != null)
            "Dispositivo: ${hex(dev.vendorId)}:${hex(dev.productId)} (${dev.productName ?: "USB serie"})"
        else
            "Sin dispositivo USB. Conecta el stick por OTG."
        updateFlashButton()
    }

    private fun hex(v: Int) = "0x%04X".format(v)

    private fun updateFlashButton() {
        runOnUiThread {
            val dev = SerialFinder.firstDevice(usbManager)
            btnFlash.isEnabled = !busy && dev != null && firmware != null
        }
    }

    // ---------------- firmware ----------------

    private fun loadFirmwareFromUri(uri: Uri) {
        try {
            val bytes = contentResolver.openInputStream(uri)?.use { it.readBytes() }
            if (bytes == null || bytes.isEmpty()) { log("No se pudo leer el archivo."); return }
            firmware = bytes
            fwInfo.text = "Firmware: ${bytes.size / 1024} KB (archivo local)"
            log("Firmware cargado: ${bytes.size} bytes.")
        } catch (e: Exception) {
            log("Error leyendo archivo: ${e.message}")
        }
        updateFlashButton()
    }

    private fun downloadFirmware() {
        if (busy) return
        log("Buscando el ultimo firmware en GitHub Releases...")
        Thread {
            try {
                val releasesJson = httpGet(RELEASES_API)
                val releases = JSONArray(releasesJson)
                var assetUrl: String? = null
                var tag: String? = null
                outer@ for (i in 0 until releases.length()) {
                    val rel = releases.getJSONObject(i)
                    val assets = rel.optJSONArray("assets") ?: continue
                    for (j in 0 until assets.length()) {
                        val a = assets.getJSONObject(j)
                        if (a.optString("name") == FW_ASSET) {
                            assetUrl = a.optString("browser_download_url")
                            tag = rel.optString("tag_name")
                            break@outer
                        }
                    }
                }
                if (assetUrl == null) {
                    runOnUiThread { log("No hay ningun Release con $FW_ASSET todavia.\nCrea un tag v* (Release unificado) o esp32-v*, o usa 'Elegir .bin'.") }
                    return@Thread
                }
                runOnUiThread { log("Descargando $FW_ASSET ($tag)...") }
                val bytes = httpGetBytes(assetUrl!!)
                firmware = bytes
                runOnUiThread {
                    fwInfo.text = "Firmware: ${bytes.size / 1024} KB (Release $tag)"
                    log("Firmware descargado: ${bytes.size} bytes.")
                    updateFlashButton()
                }
            } catch (e: Exception) {
                runOnUiThread { log("Fallo la descarga: ${e.message}") }
            }
        }.start()
    }

    private fun httpGet(urlStr: String): String = String(httpGetBytes(urlStr), Charsets.UTF_8)

    private fun httpGetBytes(urlStr: String): ByteArray {
        var url = URL(urlStr)
        var redirects = 0
        while (true) {
            val c = url.openConnection() as HttpURLConnection
            c.connectTimeout = 15000; c.readTimeout = 30000
            c.instanceFollowRedirects = false
            c.setRequestProperty("User-Agent", "BruceM5Flasher")
            c.setRequestProperty("Accept", "application/octet-stream, application/vnd.github+json")
            val code = c.responseCode
            if (code in 301..308) {
                val loc = c.getHeaderField("Location") ?: throw Exception("redireccion sin Location")
                c.disconnect()
                if (++redirects > 5) throw Exception("demasiadas redirecciones")
                url = URL(url, loc)
                continue
            }
            if (code != 200) { c.disconnect(); throw Exception("HTTP $code") }
            val bytes = c.inputStream.use { it.readBytes() }
            c.disconnect()
            return bytes
        }
    }

    // ---------------- flasheo ----------------

    private fun requestPermissionAndFlash() {
        val device = SerialFinder.firstDevice(usbManager)
        if (device == null) { log("No se detecta el dispositivo."); return }
        if (firmware == null) { log("Primero elige o descarga el firmware."); return }
        if (usbManager.hasPermission(device)) {
            startFlashing(device)
        } else {
            val flags = PendingIntent.FLAG_MUTABLE
            val pi = PendingIntent.getBroadcast(this, 0, Intent(ACTION_USB_PERMISSION).setPackage(packageName), flags)
            usbManager.requestPermission(device, pi)
        }
    }

    private fun startFlashing(device: UsbDevice) {
        val image = firmware ?: return
        if (busy) return
        busy = true
        updateFlashButton()
        runOnUiThread { progress.progress = 0 }

        Thread {
            var port: com.hoho.android.usbserial.driver.UsbSerialPort? = null
            try {
                val driver = SerialFinder.findDrivers(usbManager).firstOrNull { it.device.deviceId == device.deviceId }
                    ?: SerialFinder.findDrivers(usbManager).firstOrNull()
                    ?: throw Exception("No hay driver serie para el dispositivo")
                val connection = usbManager.openDevice(driver.device)
                    ?: throw Exception("No se pudo abrir el dispositivo (permiso?)")
                port = driver.ports[0]
                port.open(connection)
                port.setParameters(115200, 8, com.hoho.android.usbserial.driver.UsbSerialPort.STOPBITS_1,
                    com.hoho.android.usbserial.driver.UsbSerialPort.PARITY_NONE)

                val loader = EspLoader(UsbSerialIo(port), { msg -> runOnUiThread { log(msg) } })
                loader.flashImage(image, 0) { p -> runOnUiThread { progress.progress = p } }
                runOnUiThread { log("FLASHEO CORRECTO. Desconecta y usa Bruce.") }
            } catch (e: Exception) {
                runOnUiThread {
                    log("ERROR: ${e.message}")
                    log("Pista: si no sincroniza, prueba otro cable OTG, o reinicia el stick y reintenta.")
                }
            } finally {
                try { port?.close() } catch (e: Exception) {}
                busy = false
                updateFlashButton()
            }
        }.start()
    }

    // ---------------- log ----------------

    private fun log(msg: String) {
        runOnUiThread {
            logView.append(msg + "\n")
            logScroll.post { logScroll.fullScroll(View.FOCUS_DOWN) }
        }
    }
}
