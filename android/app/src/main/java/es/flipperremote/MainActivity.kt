package es.flipperremote

import android.Manifest
import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.flipperdevices.protobuf.Flipper
import com.flipperdevices.protobuf.screen.Gui
import es.flipperremote.ai.AiBackend
import es.flipperremote.ai.AiSettings
import es.flipperremote.ai.OllamaBackend
import es.flipperremote.ai.OnDeviceAi
import es.flipperremote.ai.PromptBuilder
import es.flipperremote.audit.ExposureParser
import es.flipperremote.audit.ExposureReport
import es.flipperremote.gh.GhSettings
import es.flipperremote.gh.GitHubBuilder
import es.flipperremote.studio.FapProject
import es.flipperremote.ble.FlipperBle
import es.flipperremote.fw.FirmwareUpdater
import es.flipperremote.studio.Linter
import es.flipperremote.studio.Rag
import es.flipperremote.studio.Templates
import es.flipperremote.studio.ToolRunner
import es.flipperremote.studio.ToolStore
import es.flipperremote.ui.ScreenView
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

@SuppressLint("MissingPermission", "SetTextI18n", "ClickableViewAccessibility")
class MainActivity : Activity() {

    companion object {
        private const val REQ_PERMS = 10
        private const val REQ_TGZ = 11
        private const val REQ_MODEL = 12
        private const val REQ_EXPORT = 13
        private val ORANGE = Color.rgb(255, 130, 0)
        private val BG = Color.rgb(18, 18, 18)
        private val CARD = Color.rgb(36, 36, 36)
    }

    private val hub get() = Hub.instance
    private val ui: CoroutineScope = MainScope()
    private lateinit var status: TextView
    private lateinit var connectBtn: Button
    private lateinit var content: LinearLayout
    private var currentPage = ""
    private var screen: ScreenView? = null
    private val inputQueue = Channel<Pair<Gui.InputKey, Gui.InputType>>(Channel.UNLIMITED)

    private val tools by lazy { ToolStore(this) }
    private val runner by lazy { ToolRunner(hub.api) }
    private val rag by lazy { Rag(this) }
    private val aiSettings by lazy { AiSettings(this) }
    private var ai: AiBackend? = null
    private val updater by lazy { FirmwareUpdater(hub.api) }

    // Estado del estudio
    private var toolName: EditText? = null
    private var toolCode: EditText? = null
    private val ghSettings by lazy { GhSettings(this) }
    private var lastFap: ByteArray? = null
    private var lastFapName: String = "mi_tool"

    // ================================================================ Ciclo de vida

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = BG

        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(BG) }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(10), dp(12), dp(6))
        }
        status = TextView(this).apply {
            setTextColor(Color.WHITE); textSize = 15f
            layoutParams = LinearLayout.LayoutParams(0, -2, 1f)
        }
        connectBtn = button("Conectar") { onConnectClicked() }
        header.addView(status); header.addView(connectBtn)
        root.addView(header)

        val nav = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; setPadding(dp(4), 0, dp(4), 0) }
        listOf("Remoto", "Apps", "Firmware", "Estudio", "Auditoría", "Info").forEach { name ->
            nav.addView(button(name, small = true) { show(name) }.apply {
                layoutParams = LinearLayout.LayoutParams(0, -2, 1f)
            })
        }
        root.addView(nav)

        val scroll = ScrollView(this).apply { layoutParams = LinearLayout.LayoutParams(-1, 0, 1f) }
        content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(12), dp(8), dp(12), dp(24)) }
        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)

        ui.launch {
            hub.ble.state.collectLatest { st ->
                status.text = when (st) {
                    FlipperBle.State.DISCONNECTED -> "● Desconectado"
                    FlipperBle.State.BONDING -> "● Emparejando… (PIN en el Flipper)"
                    FlipperBle.State.CONNECTING -> "● Conectando…"
                    FlipperBle.State.READY -> "● ${hub.ble.deviceName.value ?: "Flipper"}"
                }
                status.setTextColor(if (st == FlipperBle.State.READY) ORANGE else Color.LTGRAY)
                connectBtn.text = if (st == FlipperBle.State.DISCONNECTED) "Conectar" else "Desconectar"
                if (st == FlipperBle.State.READY && currentPage == "Remoto") startStream()
            }
        }
        // Envío ordenado de eventos de botones
        ui.launch(Dispatchers.Default) {
            for ((k, t) in inputQueue) {
                try { hub.api.input(k, t) } catch (_: Exception) {}
            }
        }
        frameBuffer.invalidate() // crea el búfer en el hilo principal
        hub.rpc.onScreenFrame = { f -> screen?.setFrame(f); frameBuffer.setFrame(f); hasFrame = true }

        requestBlePermissions()
        show("Remoto")
    }

    override fun onDestroy() {
        hub.rpc.onScreenFrame = null
        ai?.close()
        ui.cancel()
        super.onDestroy()
    }

    // ================================================================ Utilidades UI

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun button(text: String, small: Boolean = false, onClick: () -> Unit) = Button(this).apply {
        this.text = text
        isAllCaps = false
        textSize = if (small) 12f else 14f
        setTextColor(Color.BLACK)
        setBackgroundColor(ORANGE)
        setPadding(dp(6), dp(4), dp(6), dp(4))
        layoutParams = LinearLayout.LayoutParams(-2, -2).apply { setMargins(dp(3), dp(3), dp(3), dp(3)) }
        setOnClickListener { onClick() }
    }

    private fun text(s: String, size: Float = 14f, color: Int = Color.WHITE, mono: Boolean = false) = TextView(this).apply {
        text = s; textSize = size; setTextColor(color)
        if (mono) typeface = Typeface.MONOSPACE
        setPadding(0, dp(4), 0, dp(4))
        setTextIsSelectable(true)
    }

    private fun title(s: String) = text(s, 18f, ORANGE).apply { setTypeface(typeface, Typeface.BOLD) }

    private fun edit(hint: String, value: String = "", multiline: Boolean = false) = EditText(this).apply {
        this.hint = hint; setText(value)
        setTextColor(Color.WHITE); setHintTextColor(Color.GRAY); setBackgroundColor(CARD)
        setPadding(dp(8), dp(8), dp(8), dp(8))
        layoutParams = LinearLayout.LayoutParams(-1, -2).apply { setMargins(0, dp(4), 0, dp(4)) }
        if (multiline) {
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE or InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS
            typeface = Typeface.MONOSPACE; textSize = 12f; gravity = Gravity.TOP; minLines = 14
            setHorizontallyScrolling(true)
        }
    }

    private fun row(vararg views: View) = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        views.forEach { addView(it) }
    }

    private fun toast(s: String) = Toast.makeText(this, s, Toast.LENGTH_LONG).show()

    private fun requireReady(): Boolean {
        if (hub.ble.state.value != FlipperBle.State.READY) { toast("Conecta primero el Flipper"); return false }
        return true
    }

    /** Lanza una operación contra el Flipper mostrando errores de forma amable. */
    private fun task(label: String, block: suspend () -> Unit) {
        if (!requireReady()) return
        ui.launch {
            try { withContext(Dispatchers.Default) { block() } } catch (e: Exception) {
                hub.log("$label: ${e.message}")
                toast("$label: ${e.message}")
            }
        }
    }

    private fun show(page: String) {
        if (currentPage == "Remoto" && page != "Remoto") stopStream()
        currentPage = page
        content.removeAllViews()
        screen = null
        when (page) {
            "Remoto" -> pageRemote()
            "Apps" -> pageApps()
            "Firmware" -> pageFirmware()
            "Estudio" -> pageStudio()
            "Auditoría" -> pageAudit()
            "Info" -> pageInfo()
        }
    }

    // ================================================================ Conexión

    private fun requestBlePermissions() {
        val perms = if (Build.VERSION.SDK_INT >= 31)
            arrayOf(Manifest.permission.BLUETOOTH_SCAN, Manifest.permission.BLUETOOTH_CONNECT)
        else arrayOf(Manifest.permission.ACCESS_FINE_LOCATION)
        val missing = perms.filter { checkSelfPermission(it) != PackageManager.PERMISSION_GRANTED }
        if (missing.isNotEmpty()) requestPermissions(missing.toTypedArray(), REQ_PERMS)
    }

    private fun onConnectClicked() {
        if (hub.ble.state.value != FlipperBle.State.DISCONNECTED) { hub.ble.disconnect(); return }
        val adapter = (getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager).adapter
        if (adapter == null || !adapter.isEnabled) { toast("Activa el Bluetooth"); return }
        requestBlePermissions()

        val found = LinkedHashMap<String, BluetoothDevice>()
        val names = ArrayList<String>()
        adapter.bondedDevices?.filter { (it.name ?: "").contains("Flipper", true) }?.forEach {
            found[it.address] = it; names.add("${it.name} (emparejado)")
        }
        val listAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, names)
        val scanner = adapter.bluetoothLeScanner
        val cb = object : ScanCallback() {
            override fun onScanResult(callbackType: Int, result: ScanResult) {
                val d = result.device
                val name = result.scanRecord?.deviceName ?: d.name ?: return
                val uuids = result.scanRecord?.serviceUuids?.map { it.uuid.toString().substring(4, 8) } ?: emptyList()
                val isFlipper = name.contains("Flipper", true) || uuids.any { it in setOf("3080", "3081", "3082", "3083") }
                if (!isFlipper || found.containsKey(d.address)) return
                found[d.address] = d
                runOnUiThread { listAdapter.add("$name  ${result.rssi} dBm") }
            }
        }
        val dialog = AlertDialog.Builder(this)
            .setTitle("Elige tu Flipper")
            .setAdapter(listAdapter) { _, which ->
                val dev = found.values.toList()[which]
                ui.launch {
                    try {
                        withContext(Dispatchers.Default) { hub.ble.connect(dev) }
                        getSharedPreferences("app", MODE_PRIVATE).edit().putString("last", dev.address).apply()
                    } catch (e: Exception) {
                        toast("No se pudo conectar: ${e.message}")
                    }
                }
            }
            .setNegativeButton("Cancelar", null)
            .create()
        dialog.setOnDismissListener { try { scanner?.stopScan(cb) } catch (_: Exception) {} }
        dialog.show()
        try {
            scanner?.startScan(null, ScanSettings.Builder().setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY).build(), cb)
        } catch (e: Exception) { toast("No se pudo escanear: ${e.message}") }
    }

    // ================================================================ Remoto

    private var streamJob: Job? = null

    private fun startStream() {
        if (hub.ble.state.value != FlipperBle.State.READY) return
        streamJob?.cancel()
        streamJob = ui.launch(Dispatchers.Default) {
            try { hub.api.startScreenStream() } catch (e: Exception) { hub.log("Stream: ${e.message}") }
        }
    }

    private fun stopStream() {
        streamJob?.cancel()
        if (hub.ble.state.value == FlipperBle.State.READY) {
            hub.scope.launch { try { hub.api.stopScreenStream() } catch (_: Exception) {} }
        }
    }

    private fun pageRemote() {
        val sv = ScreenView(this)
        screen = sv
        content.addView(sv)

        fun key(label: String, k: Gui.InputKey): Button = button(label) {}.apply {
            textSize = 20f
            layoutParams = LinearLayout.LayoutParams(dp(78), dp(64)).apply { setMargins(dp(4), dp(4), dp(4), dp(4)) }
            var job: Job? = null
            var long = false
            setOnTouchListener { v, ev ->
                when (ev.action) {
                    MotionEvent.ACTION_DOWN -> {
                        v.isPressed = true
                        long = false
                        inputQueue.trySend(k to Gui.InputType.PRESS)
                        job = ui.launch {
                            delay(400); long = true
                            inputQueue.trySend(k to Gui.InputType.LONG)
                            while (true) { delay(150); inputQueue.trySend(k to Gui.InputType.REPEAT) }
                        }
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        v.isPressed = false
                        job?.cancel()
                        if (!long) inputQueue.trySend(k to Gui.InputType.SHORT)
                        inputQueue.trySend(k to Gui.InputType.RELEASE)
                    }
                }
                true
            }
        }

        fun spacer() = View(this).apply { layoutParams = LinearLayout.LayoutParams(dp(86), dp(64)) }
        val pad = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER_HORIZONTAL; setPadding(0, dp(12), 0, 0) }
        pad.addView(row(spacer(), key("▲", Gui.InputKey.UP), key("↩", Gui.InputKey.BACK)).apply { gravity = Gravity.CENTER })
        pad.addView(row(key("◀", Gui.InputKey.LEFT), key("OK", Gui.InputKey.OK), key("▶", Gui.InputKey.RIGHT)).apply { gravity = Gravity.CENTER })
        pad.addView(row(spacer(), key("▼", Gui.InputKey.DOWN), spacer()).apply { gravity = Gravity.CENTER })
        content.addView(pad)

        content.addView(row(
            button("Cerrar app abierta") { task("Cerrar app") { hub.api.exitApp() } },
            button("Reanudar vídeo") { startStream() },
        ).apply { gravity = Gravity.CENTER })
        content.addView(text("Pulsación corta = clic; mantener = pulsación larga con repetición, igual que en el Flipper.", 12f, Color.GRAY))
        startStream()
    }

    // ================================================================ Apps

    private fun launch(name: String, args: String = "") = task("Abrir $name") {
        try { hub.api.startApp(name, args) } catch (e: es.flipperremote.rpc.RpcException) {
            if (e.status == Flipper.CommandStatus.ERROR_APP_SYSTEM_LOCKED) {
                hub.api.exitApp(); delay(600); hub.api.startApp(name, args)
            } else throw e
        }
        withContext(Dispatchers.Main) { show("Remoto") }
    }

    private fun pageApps() {
        content.addView(title("Apps integradas"))
        val builtins = listOf("Sub-GHz", "NFC", "125 kHz RFID", "Infrared", "iButton", "Bad KB", "Bad USB", "GPIO", "U2F")
        var r: LinearLayout? = null
        builtins.forEachIndexed { i, n ->
            if (i % 3 == 0) { r = row(); content.addView(r) }
            r!!.addView(button(n, small = true) { launch(n) }.apply { layoutParams = LinearLayout.LayoutParams(0, -2, 1f).apply { setMargins(dp(3), dp(3), dp(3), dp(3)) } })
        }
        content.addView(text("Si una no abre, tu firmware la llama distinto (p. ej. Bad KB en Momentum).", 12f, Color.GRAY))

        content.addView(title("Abrir por nombre o ruta"))
        val nameField = edit("Nombre del menú o ruta .fap (p. ej. /ext/apps/Tools/xx.fap)")
        content.addView(nameField)
        content.addView(button("Abrir") { launch(nameField.text.toString().trim()) })

        content.addView(title("Apps en la SD (.fap)"))
        val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        content.addView(button("Cargar lista") {
            task("Listar apps") {
                val items = ArrayList<Pair<String, String>>()
                for (cat in hub.api.list("/ext/apps").filter { it.isDir }.sortedBy { it.name }) {
                    hub.api.list("/ext/apps/${cat.name}").filter { it.name.endsWith(".fap") }.sortedBy { it.name }.forEach {
                        items.add("${cat.name} / ${it.name.removeSuffix(".fap")}" to "/ext/apps/${cat.name}/${it.name}")
                    }
                }
                withContext(Dispatchers.Main) {
                    list.removeAllViews()
                    items.forEach { (label, path) ->
                        list.addView(text("▸ $label", 15f).apply {
                            setTextIsSelectable(false)
                            setPadding(dp(4), dp(10), dp(4), dp(10))
                            setOnClickListener { launch(path) }
                        })
                    }
                    if (items.isEmpty()) list.addView(text("No hay .fap en /ext/apps"))
                }
            }
        })
        content.addView(list)
    }

    // ================================================================ Firmware

    private lateinit var fwStatus: TextView
    private lateinit var fwBar: ProgressBar
    private var latest: FirmwareUpdater.Release? = null

    private fun pageFirmware() {
        content.addView(title("Firmware del Flipper"))
        val current = text("Versión instalada: (conecta y pulsa Consultar)")
        content.addView(current)
        content.addView(button("Consultar versión") {
            task("Info") {
                val info = hub.api.deviceInfo().toMap()
                val s = listOf("firmware_version", "firmware.version.major", "firmware_branch", "firmware.branch.name", "firmware_origin_fork", "firmware.origin.fork", "firmware_commit", "firmware.commit.hash")
                    .mapNotNull { k -> info[k]?.let { "$k: $it" } }.joinToString("\n").ifEmpty { info.entries.take(8).joinToString("\n") { "${it.key}: ${it.value}" } }
                withContext(Dispatchers.Main) { current.text = s }
            }
        })

        content.addView(title("Actualizar"))
        content.addView(text("• Batería por encima del 50 % y el móvil cerca.\n• Por Bluetooth tarda entre 10 y 30 minutos (los recursos de la SD pesan).\n• No cierres la app durante la subida. Al terminar, el Flipper se reinicia y se instala solo.", 13f, Color.LTGRAY))
        fwStatus = text("")
        fwBar = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply { max = 1000; layoutParams = LinearLayout.LayoutParams(-1, -2) }
        content.addView(button("Buscar última versión de Momentum") {
            ui.launch {
                try {
                    val r = withContext(Dispatchers.IO) { updater.latestMomentum() }
                    latest = r
                    fwStatus.text = "Disponible: ${r.tag}\n${r.fileName}"
                } catch (e: Exception) { fwStatus.text = "Error consultando GitHub: ${e.message}" }
            }
        })
        content.addView(button("Descargar e instalar la última") {
            val r = latest ?: run { toast("Primero busca la última versión"); return@button }
            if (!requireReady()) return@button
            installFromDownload(r)
        })
        content.addView(button("Instalar desde archivo .tgz (Momentum o tu build)") {
            if (!requireReady()) return@button
            startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE); type = "*/*"
            }, REQ_TGZ)
        })
        content.addView(fwBar)
        content.addView(fwStatus)
    }

    private fun fwProgress(msg: String, f: Float) = runOnUiThread {
        if (currentPage == "Firmware") { fwStatus.text = msg; fwBar.progress = (f * 1000).toInt() }
    }

    private fun installFromDownload(r: FirmwareUpdater.Release) {
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        hub.scope.launch {
            try {
                val f = File(cacheDir, r.fileName)
                updater.download(r.url, f) { done, total ->
                    fwProgress("Descargando ${done / 1024} KB" + if (total > 0) " de ${total / 1024} KB" else "", if (total > 0) done.toFloat() / total else 0f)
                }
                f.inputStream().use { updater.install(it, ::fwProgress) }
                fwProgress("Paquete enviado. El Flipper se está actualizando.", 1f)
                f.delete()
            } catch (e: Exception) {
                hub.log("Actualización: ${e.message}")
                fwProgress("Error: ${e.message}", 0f)
            } finally {
                runOnUiThread { window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) }
            }
        }
    }

    private fun installFromUri(uri: Uri) {
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        hub.scope.launch {
            try {
                contentResolver.openInputStream(uri)!!.use { updater.install(it, ::fwProgress) }
                fwProgress("Paquete enviado. El Flipper se está actualizando.", 1f)
            } catch (e: Exception) {
                hub.log("Actualización: ${e.message}")
                fwProgress("Error: ${e.message}", 0f)
            } finally {
                runOnUiThread { window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) }
            }
        }
    }

    // ================================================================ Estudio de herramientas

    private fun currentToolName() = ToolStore.sanitize(toolName?.text?.toString() ?: "")

    private fun pageStudio() {
        content.addView(title("Estudio de herramientas"))
        content.addView(text("Diseña herramientas en JavaScript para el JS Runner de Momentum, pruébalas en el Flipper y añádelas a tu ROM.", 12f, Color.LTGRAY))

        val nameField = edit("Nombre (sin espacios)", "mi_herramienta")
        val codeField = edit("Código JavaScript", Templates.all.first().code, multiline = true)
        toolName = nameField; toolCode = codeField

        content.addView(row(
            button("Plantilla…", small = true) { pickTemplate() },
            button("Abrir…", small = true) { pickSaved() },
            button("Guardar", small = true) {
                tools.save(currentToolName(), codeField.text.toString()); toast("Guardada")
            },
            button("Borrar", small = true) {
                tools.delete(currentToolName()); toast("Borrada del móvil")
            },
        ))
        content.addView(nameField)
        content.addView(HorizontalScrollView(this).apply { addView(codeField) })

        val result = text("", 12f, Color.LTGRAY, mono = true)
        content.addView(row(
            button("Validar") {
                val issues = Linter.check(codeField.text.toString())
                result.text = if (issues.isEmpty()) "✓ Sin problemas detectados" else issues.joinToString("\n") { "⚠ $it" }
            },
            button("Probar en Flipper") {
                val issues = Linter.check(codeField.text.toString())
                if (issues.isNotEmpty()) result.text = issues.joinToString("\n") { "⚠ $it" } + "\n(se prueba igualmente)"
                val name = currentToolName(); val code = codeField.text.toString()
                tools.save(name, code)
                task("Probar") {
                    val path = runner.test(name, code)
                    hub.log("Ejecutando $path")
                    withContext(Dispatchers.Main) { show("Remoto") }
                }
            },
        ))
        content.addView(row(
            button("Añadir a la ROM") {
                val name = currentToolName(); val code = codeField.text.toString()
                tools.save(name, code); tools.markRom(name, true)
                task("Añadir a la ROM") {
                    val path = runner.upload(name, code, ToolRunner.ROM_DIR)
                    withContext(Dispatchers.Main) { result.text = "✓ Instalada en $path\nAparece en el JS Runner. Exporta el pack para incluirla en tu build del firmware." }
                }
            },
            button("Exportar pack ROM (.zip)") {
                startActivityForResult(Intent(Intent.ACTION_CREATE_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE); type = "application/zip"
                    putExtra(Intent.EXTRA_TITLE, "flipper_tools_pack.zip")
                }, REQ_EXPORT)
            },
        ))
        content.addView(result)

        // ---- Herramientas en C (.fap), compiladas en GitHub Actions
        addFapSection()

        // ---- Documentación (RAG local)
        content.addView(title("Buscar en la documentación"))
        val q = edit("¿Qué necesitas? p. ej. \"leer RSSI subghz\"")
        val docs = text("", 12f, Color.LTGRAY)
        content.addView(q)
        content.addView(button("Buscar") {
            val hits = rag.search(q.text.toString(), 3)
            docs.text = if (hits.isEmpty()) "Sin resultados" else hits.joinToString("\n\n────────\n\n") { "【${it.title}】 (${it.source})\n${it.text.take(1500)}" }
        })
        content.addView(docs)

        // ---- IA local
        content.addView(title("IA local"))
        val aiStatus = text(aiDescription(), 12f, Color.LTGRAY)
        content.addView(aiStatus)
        content.addView(row(
            button("Configurar IA", small = true) { configureAi { aiStatus.text = aiDescription() } },
            button("Cargar modelo .task", small = true) {
                startActivityForResult(Intent(Intent.ACTION_OPEN_DOCUMENT).apply { addCategory(Intent.CATEGORY_OPENABLE); type = "*/*" }, REQ_MODEL)
            },
        ))
        val prompt = edit("Describe la herramienta o el cambio: \"añade un menú para elegir la frecuencia\"")
        val useScreen = CheckBox(this).apply { text = "Adjuntar la pantalla actual del Flipper (visión)"; setTextColor(Color.WHITE) }
        val aiOut = text("", 12f, Color.LTGRAY)
        content.addView(prompt)
        content.addView(useScreen)
        content.addView(button("Generar con IA") {
            val request = prompt.text.toString().trim()
            if (request.isEmpty()) { toast("Escribe qué quieres"); return@button }
            aiOut.text = "Pensando… (en el móvil puede tardar 1-3 min)"
            ui.launch {
                try {
                    val backend = withContext(Dispatchers.Default) { getAi() }
                    val image = if (useScreen.isChecked) lastFrame else null
                    if (useScreen.isChecked && image == null) toast("Aún no hay pantalla: abre Remoto con el Flipper conectado")
                    val p = PromptBuilder.build(rag, request, codeField.text.toString(), image != null)
                    val answer = withContext(Dispatchers.Default) { backend.generate(p, image) }
                    val code = PromptBuilder.extractCode(answer)
                    codeField.setText(code)
                    val issues = Linter.check(code)
                    aiOut.text = "✓ Código generado con ${backend.label}. Revísalo y pulsa Probar." +
                        if (issues.isEmpty()) "" else "\n" + issues.joinToString("\n") { "⚠ $it" }
                } catch (e: Exception) {
                    aiOut.text = "IA no disponible: ${e.message}"
                }
            }
        })
        content.addView(aiOut)
    }

    // ---------------------------------------------------------------- Herramientas en C (.fap)

    private fun addFapSection() {
        content.addView(title("Herramientas en C (.fap)"))
        content.addView(text(
            "Para lo que JavaScript no cubre, la IA genera una app en C y se compila en GitHub Actions (el móvil no compila). El .fap resultante se instala por Bluetooth. Requiere un token de GitHub.",
            12f, Color.LTGRAY,
        ))

        val nameF = edit("Nombre del tool", lastFapName)
        val codeF = edit("Código C (.fap)", FapProject.cTemplate, multiline = true)
        val reqF = edit("¿Qué debe hacer la app en C? (p. ej. contador con GPIO)")
        val fapOut = text("", 12f, Color.LTGRAY, mono = true)

        content.addView(row(
            button("Plantilla C", small = true) { codeF.setText(FapProject.cTemplate) },
            button("Token GitHub", small = true) { configureGitHub() },
        ))
        content.addView(nameF)
        content.addView(HorizontalScrollView(this).apply { addView(codeF) })
        content.addView(reqF)

        content.addView(button("Generar C con IA") {
            val request = reqF.text.toString().trim()
            if (request.isEmpty()) { toast("Escribe qué debe hacer"); return@button }
            fapOut.text = "Generando C… (en el móvil puede tardar 1-3 min)"
            ui.launch {
                try {
                    val backend = withContext(Dispatchers.Default) { getAi() }
                    val p = PromptBuilder.buildFapC(rag, request, codeF.text.toString(), FapProject.cTemplate)
                    val answer = withContext(Dispatchers.Default) { backend.generate(p, null) }
                    val name = FapProject.appId(nameF.text.toString())
                    codeF.setText(FapProject.ensureEntryPoint(nameF.text.toString(), PromptBuilder.extractCode(answer)))
                    fapOut.text = "✓ C generado con ${backend.label} (entry_point ${name}_app). Revísalo y pulsa Compilar."
                } catch (e: Exception) { fapOut.text = "IA no disponible: ${e.message}" }
            }
        })

        content.addView(button("Compilar en GitHub") {
            if (!ghSettings.configured) { toast("Configura primero el token de GitHub"); configureGitHub(); return@button }
            val name = FapProject.appId(nameF.text.toString())
            val code = FapProject.ensureEntryPoint(nameF.text.toString(), codeF.text.toString())
            codeF.setText(code)
            lastFapName = nameF.text.toString()
            fapOut.text = "Compilando en GitHub Actions… (varios minutos)"
            window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
            ui.launch {
                try {
                    val fap = withContext(Dispatchers.IO) {
                        GitHubBuilder(ghSettings).buildFap(name, FapProject.files(nameF.text.toString(), code)) { m ->
                            runOnUiThread { if (currentPage == "Estudio") fapOut.text = m }
                        }
                    }
                    lastFap = fap
                    fapOut.text = "✓ Compilado: ${fap.size / 1024} KB. Pulsa Instalar .fap."
                } catch (e: Exception) {
                    fapOut.text = "Error al compilar: ${e.message}"
                } finally {
                    runOnUiThread { window.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON) }
                }
            }
        })

        content.addView(button("Instalar .fap en el Flipper") {
            val fap = lastFap ?: run { toast("Primero compila el .fap"); return@button }
            val id = FapProject.appId(lastFapName)
            task("Instalar .fap") {
                hub.api.mkdirs("/ext/apps/Tools")
                val path = "/ext/apps/Tools/$id.fap"
                hub.api.writeFile(path, fap) { }
                withContext(Dispatchers.Main) { fapOut.text = "✓ Instalado en $path. Ábrelo desde Apps > Tools en el Flipper." }
            }
        })
        content.addView(fapOut)
    }

    private fun configureGitHub() {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(16), dp(8), dp(16), 0) }
        val token = edit("Token (PAT fine-grained)", ghSettings.token)
        val owner = edit("Owner", ghSettings.owner)
        val repo = edit("Repo", ghSettings.repo)
        val branch = edit("Rama de trabajo", ghSettings.branch)
        val wf = edit("Workflow", ghSettings.workflow)
        box.addView(text("El token se guarda solo en el móvil. Créalo en github.com → Settings → Developer settings → Fine-grained tokens, con acceso a este repo y permisos Contents (RW) y Actions (RW).", 11f, Color.GRAY))
        listOf(token, owner, repo, branch, wf).forEach { box.addView(it) }
        AlertDialog.Builder(this)
            .setTitle("GitHub para compilar .fap")
            .setView(ScrollView(this).apply { addView(box) })
            .setPositiveButton("Guardar") { _, _ ->
                ghSettings.token = token.text.toString()
                ghSettings.owner = owner.text.toString()
                ghSettings.repo = repo.text.toString()
                ghSettings.branch = branch.text.toString()
                ghSettings.workflow = wf.text.toString()
                toast("Guardado")
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    /** Búfer oculto que recibe siempre los frames: da la última pantalla a la IA con visión. */
    private val frameBuffer by lazy { ScreenView(this) }
    private var hasFrame = false
    private val lastFrame: android.graphics.Bitmap?
        get() = if (hasFrame) frameBuffer.snapshot() else null

    private fun aiDescription(): String = when (aiSettings.backend) {
        "device" -> "Motor: en el móvil (MediaPipe). Modelo: " +
            (if (aiSettings.modelFile(this).exists()) "${aiSettings.modelFile(this).length() / 1_000_000} MB cargado" else "ninguno, pulsa Cargar modelo .task") +
            if (aiSettings.vision) " · visión activada" else ""
        "ollama" -> "Motor: Ollama en tu red local (${aiSettings.ollamaUrl}, ${aiSettings.ollamaModel})"
        else -> "IA desactivada. La búsqueda en la documentación funciona sin IA."
    }

    private fun getAi(): AiBackend {
        ai?.let { return it }
        val b: AiBackend = when (aiSettings.backend) {
            "device" -> {
                val f = aiSettings.modelFile(this)
                if (!f.exists()) throw IllegalStateException("carga primero un modelo .task")
                OnDeviceAi(this, f.absolutePath, aiSettings.vision)
            }
            "ollama" -> OllamaBackend(aiSettings.ollamaUrl, aiSettings.ollamaModel)
            else -> throw IllegalStateException("actívala en Configurar IA")
        }
        ai = b
        return b
    }

    private fun configureAi(done: () -> Unit) {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(16), dp(8), dp(16), 0) }
        val options = arrayOf("none", "device", "ollama")
        val labels = arrayOf("Desactivada", "En el móvil (MediaPipe .task)", "Ollama en mi red local")
        var selected = options.indexOf(aiSettings.backend).coerceAtLeast(0)
        val url = EditText(this).apply { hint = "URL de Ollama"; setText(aiSettings.ollamaUrl) }
        val model = EditText(this).apply { hint = "Modelo Ollama"; setText(aiSettings.ollamaModel) }
        val vision = CheckBox(this).apply { text = "El modelo del móvil admite visión (Gemma 3n)"; isChecked = aiSettings.vision }
        box.addView(url); box.addView(model); box.addView(vision)
        AlertDialog.Builder(this)
            .setTitle("Motor de IA")
            .setSingleChoiceItems(labels, selected) { _, w -> selected = w }
            .setView(box)
            .setPositiveButton("Guardar") { _, _ ->
                aiSettings.backend = options[selected]
                aiSettings.ollamaUrl = url.text.toString().trim()
                aiSettings.ollamaModel = model.text.toString().trim()
                aiSettings.vision = vision.isChecked
                ai?.close(); ai = null
                done()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    private fun pickTemplate() {
        AlertDialog.Builder(this)
            .setTitle("Plantillas")
            .setItems(Templates.all.map { "${it.title}\n  ${it.description}" }.toTypedArray()) { _, w ->
                val t = Templates.all[w]
                toolName?.setText(t.id)
                toolCode?.setText(t.code)
            }.show()
    }

    private fun pickSaved() {
        val list = tools.list()
        if (list.isEmpty()) { toast("No hay herramientas guardadas"); return }
        AlertDialog.Builder(this)
            .setTitle("Mis herramientas")
            .setItems(list.map { if (tools.isInRom(it)) "$it  (ROM)" else it }.toTypedArray()) { _, w ->
                toolName?.setText(list[w]); toolCode?.setText(tools.load(list[w]))
            }.show()
    }

    // ================================================================ Auditoría / exposición

    private fun pageAudit() {
        content.addView(title("Demostrador de exposición"))
        content.addView(text(
            "Herramienta DEFENSIVA. Audita TUS dispositivos y tu entorno (o con permiso expreso) para ver qué datos quedan al alcance de un Flipper, y deja que la IA te aconseje cómo protegerlos. No la uses con datos de terceros sin consentimiento.",
            12f, Color.rgb(255, 180, 120),
        ))

        content.addView(title("1. Capturar en el Flipper"))
        content.addView(text("Abre en el Flipper la app de exposición del firmware (deja sus informes en ${ExposureParser.DIR}). Puedes lanzarla desde aquí:", 13f, Color.LTGRAY))
        content.addView(row(
            button("Abrir demostrador") { launch("exposure_demo") },
            button("Ver en Remoto") { show("Remoto") },
        ))

        content.addView(title("2. Informes en la SD"))
        val reports = ArrayList<ExposureReport>()
        val listView = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        val protect = edit("¿Qué quieres proteger? (tarjetas, mandos del garaje, llaves...)")
        val out = text("", 13f, Color.LTGRAY)

        content.addView(button("Cargar informes del Flipper") {
            task("Leer informes") {
                reports.clear()
                val entries = try { hub.api.list(ExposureParser.DIR) } catch (e: es.flipperremote.rpc.RpcException) {
                    if (e.status == Flipper.CommandStatus.ERROR_STORAGE_NOT_EXIST) emptyList()
                    else throw e
                }
                val files = entries.filter { !it.isDir && (it.name.endsWith(".json") || it.name.endsWith(".ndjson") || it.name.endsWith(".txt")) }
                for (f in files) {
                    val data = hub.api.readFile("${ExposureParser.DIR}/${f.name}")
                    try { reports.add(ExposureParser.parse(f.name, data)) } catch (_: Exception) {}
                }
                withContext(Dispatchers.Main) {
                    listView.removeAllViews()
                    if (reports.isEmpty()) {
                        listView.addView(text("No hay informes en ${ExposureParser.DIR}. Ejecuta primero la captura en el Flipper.", 13f, Color.GRAY))
                    } else {
                        reports.forEach { r ->
                            val sev = r.severityCount()
                            val line = "▸ ${r.source}  ·  ${r.findings.size} hallazgos" +
                                (sev["high"]?.let { "  · $it graves" } ?: "")
                            listView.addView(text(line, 14f).apply {
                                setTextIsSelectable(false)
                                setPadding(dp(4), dp(8), dp(4), dp(8))
                                setOnClickListener { out.text = r.toPromptText() }
                            })
                        }
                    }
                }
            }
        })
        content.addView(listView)

        content.addView(title("3. Informe de seguridad (IA local)"))
        content.addView(text("La IA analiza todos los informes cargados y te da consejos. Configúrala en la pestaña Estudio.", 12f, Color.GRAY))
        content.addView(protect)
        content.addView(button("Generar informe de seguridad") {
            if (reports.isEmpty()) { toast("Carga primero los informes del Flipper"); return@button }
            out.text = "Analizando… (en el móvil puede tardar 1-3 min)"
            ui.launch {
                try {
                    val backend = withContext(Dispatchers.Default) { getAi() }
                    val joined = reports.joinToString("\n\n") { it.toPromptText() }
                    val p = PromptBuilder.buildReport(rag, joined, protect.text.toString().trim())
                    val answer = withContext(Dispatchers.Default) { backend.generate(p, null) }
                    out.text = answer.trim()
                } catch (e: Exception) {
                    out.text = "IA no disponible: ${e.message}\n\nActívala en Estudio > Configurar IA. Mientras tanto, abajo tienes el resumen de lo captado."
                    if (reports.isNotEmpty()) out.append("\n\n" + reports.joinToString("\n\n") { it.toPromptText() })
                }
            }
        })
        content.addView(out)
    }

    // ================================================================ Info

    private fun pageInfo() {
        content.addView(title("Dispositivo"))
        val info = text("", 12f, Color.LTGRAY, mono = true)
        content.addView(button("Leer información y batería") {
            task("Info") {
                val d = hub.api.deviceInfo()
                val p = try { hub.api.powerInfo() } catch (_: Exception) { emptyList() }
                val s = (d + p).joinToString("\n") { "${it.first}: ${it.second}" }
                withContext(Dispatchers.Main) { info.text = s }
            }
        })
        content.addView(info)
        content.addView(title("Registro"))
        val log = text(hub.logLines.value.joinToString("\n"), 11f, Color.GRAY, mono = true)
        content.addView(log)
        content.addView(text("Flipper Remote 1.0 · uso legal y autorizado únicamente.", 11f, Color.DKGRAY))
    }

    // ================================================================ Resultados de selectores

    @Deprecated("Activity API")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        @Suppress("DEPRECATION")
        super.onActivityResult(requestCode, resultCode, data)
        val uri = data?.data ?: return
        if (resultCode != RESULT_OK) return
        when (requestCode) {
            REQ_TGZ -> installFromUri(uri)
            REQ_EXPORT -> try {
                contentResolver.openOutputStream(uri)!!.use { tools.exportRomPack(it) }
                toast("Pack exportado con ${tools.romTools().size} herramienta(s)")
            } catch (e: Exception) { toast("Error exportando: ${e.message}") }
            REQ_MODEL -> {
                toast("Copiando modelo… puede tardar un par de minutos")
                ui.launch {
                    try {
                        withContext(Dispatchers.IO) {
                            val dest = aiSettings.modelFile(this@MainActivity)
                            dest.parentFile?.mkdirs()
                            contentResolver.openInputStream(uri)!!.use { ins -> dest.outputStream().use { ins.copyTo(it, 1 shl 20) } }
                        }
                        aiSettings.backend = "device"
                        ai?.close(); ai = null
                        toast("Modelo listo")
                        if (currentPage == "Estudio") show("Estudio")
                    } catch (e: Exception) { toast("Error copiando el modelo: ${e.message}") }
                }
            }
        }
    }

    override fun onBackPressed() {
        if (currentPage != "Remoto") show("Remoto") else @Suppress("DEPRECATION") super.onBackPressed()
    }

    @Suppress("unused")
    private fun ViewGroup.clear() = removeAllViews()
}
