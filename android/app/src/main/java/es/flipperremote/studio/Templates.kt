package es.flipperremote.studio

/**
 * Plantillas de herramientas en JavaScript para el JS Runner de Momentum (motor mJS).
 * Reglas de mJS: usar `let` y `function` (sin funciones flecha, clases ni closures);
 * el estado se pasa a los callbacks como argumentos extra de eventLoop.subscribe().
 */
object Templates {
    data class Template(val id: String, val title: String, val description: String, val code: String)

    val all = listOf(
        Template(
            "menu", "Menú básico", "Submenú + diálogo + salir con Atrás. Punto de partida para cualquier herramienta.",
            """
            // Menú básico. Atrás en el menú principal cierra la herramienta.
            let eventLoop = require("event_loop");
            let gui = require("gui");
            let submenu = require("gui/submenu");
            let dialog = require("gui/dialog");

            let views = {
                menu: submenu.makeWith({ header: "Mi herramienta" }, ["Opcion 1", "Opcion 2", "Salir"]),
                info: dialog.makeWith({ header: "Resultado", text: "", center: "OK" }),
            };

            eventLoop.subscribe(views.menu.chosen, function (_sub, index, gui, eventLoop, views) {
                if (index === 2) { eventLoop.stop(); return; }
                views.info.set("text", "Elegiste la opcion " + (index + 1).toString());
                gui.viewDispatcher.switchTo(views.info);
            }, gui, eventLoop, views);

            eventLoop.subscribe(views.info.input, function (_sub, _button, gui, views) {
                gui.viewDispatcher.switchTo(views.menu);
            }, gui, views);

            eventLoop.subscribe(gui.viewDispatcher.navigation, function (_sub, _item, gui, eventLoop, views) {
                if (gui.viewDispatcher.currentView === views.menu) { eventLoop.stop(); return; }
                gui.viewDispatcher.switchTo(views.menu);
            }, gui, eventLoop, views);

            gui.viewDispatcher.switchTo(views.menu);
            eventLoop.run();
            """.trimIndent(),
        ),
        Template(
            "rssi", "Escáner RSSI Sub-GHz", "Escucha una frecuencia y muestra la intensidad de señal cada 500 ms.",
            """
            // Monitor de RSSI en una frecuencia Sub-GHz (solo recepción).
            let eventLoop = require("event_loop");
            let gui = require("gui");
            let textBox = require("gui/text_box");
            let subghz = require("subghz");

            let FREQ = 433920000; // Hz. Respeta las bandas legales de tu región.

            subghz.setup();
            subghz.setFrequency(FREQ);
            subghz.setRx();

            let box = textBox.makeWith({ text: "Iniciando...", font: "text", focus: "start" });

            eventLoop.subscribe(eventLoop.timer("periodic", 500), function (_sub, _item, box, subghz, freq) {
                let rssi = subghz.getRssi();
                let txt = "Frecuencia: " + (freq / 1000).toString() + " kHz\n";
                txt += "RSSI: " + (rssi === undefined ? "--" : rssi.toString()) + " dBm\n";
                txt += "Atras para salir";
                box.set("text", txt);
            }, box, subghz, FREQ);

            eventLoop.subscribe(gui.viewDispatcher.navigation, function (_sub, _item, eventLoop) {
                eventLoop.stop();
            }, eventLoop);

            gui.viewDispatcher.switchTo(box);
            eventLoop.run();
            subghz.setIdle();
            subghz.end();
            """.trimIndent(),
        ),
        Template(
            "subtx", "Reproducir .sub", "Elige un archivo .sub de la SD y lo transmite (solo equipos propios o autorizados).",
            """
            // Transmite un archivo .sub elegido en la SD.
            let subghz = require("subghz");
            let notify = require("notification");
            let picker = require("gui/file_picker");

            let path = picker.pickFile("/ext/subghz", "sub");
            if (path === undefined) {
                print("Cancelado");
            } else {
                subghz.setup();
                print("Transmitiendo " + path);
                subghz.transmitFile(path, 1);
                subghz.end();
                notify.success();
                print("Hecho");
            }
            """.trimIndent(),
        ),
        Template(
            "ir", "Mando IR (NEC)", "Mando infrarrojo con varios botones. Ajusta protocolo, dirección y comando.",
            """
            // Mando IR sencillo. Cambia address/command por los de tu aparato.
            let eventLoop = require("event_loop");
            let gui = require("gui");
            let submenu = require("gui/submenu");
            let ir = require("infrared");
            let notify = require("notification");

            let codes = [
                { name: "Power", address: 0x04, command: 0x08 },
                { name: "Vol +", address: 0x04, command: 0x02 },
                { name: "Vol -", address: 0x04, command: 0x03 },
            ];
            let names = [];
            for (let i = 0; i < codes.length; i++) names.push(codes[i].name);

            let menu = submenu.makeWith({ header: "Mando IR" }, names);

            eventLoop.subscribe(menu.chosen, function (_sub, index, ir, notify, codes) {
                ir.sendSignal("NEC", codes[index].address, codes[index].command);
                notify.blink("cyan", "short");
            }, ir, notify, codes);

            eventLoop.subscribe(gui.viewDispatcher.navigation, function (_sub, _item, eventLoop) {
                eventLoop.stop();
            }, eventLoop);

            gui.viewDispatcher.switchTo(menu);
            eventLoop.run();
            """.trimIndent(),
        ),
        Template(
            "badusb", "BadUSB: texto de prueba", "Escribe un texto como teclado USB. Solo en equipos propios o con autorización.",
            """
            // Escribe un texto como teclado USB (pruebas autorizadas).
            let badusb = require("badusb");
            let notify = require("notification");

            badusb.setup({ vid: 0xAAAA, pid: 0xBBBB, mfrName: "Flipper", prodName: "Zero" });
            print("Conecta el Flipper por USB...");
            let tries = 0;
            while (!badusb.isConnected() && tries < 50) { delay(200); tries++; }

            if (badusb.isConnected()) {
                badusb.println("Hola desde el Flipper Zero", 20);
                notify.success();
                print("Texto enviado");
            } else {
                notify.error();
                print("No se detecto el USB");
            }
            badusb.quit();
            """.trimIndent(),
        ),
        Template(
            "gpio", "GPIO: parpadeo", "Hace parpadear un LED conectado al pin 7 (PC3) diez veces.",
            """
            // Parpadeo en el pin 7 (PC3). LED + resistencia de 330 ohm a GND.
            let gpio = require("gpio");
            let led = gpio.get("pc3");
            led.init({ direction: "out", outMode: "push_pull" });
            for (let i = 0; i < 10; i++) {
                led.write(true);
                delay(250);
                led.write(false);
                delay(250);
            }
            print("Fin del parpadeo");
            """.trimIndent(),
        ),
        Template(
            "vacia", "Vacía", "Script mínimo que escribe en la consola del JS Runner.",
            """
            // Herramienta nueva
            print("Hola, Flipper");
            """.trimIndent(),
        ),
    )
}

/** Comprobaciones rápidas antes de subir el script (no sustituyen a probarlo en el Flipper). */
object Linter {
    val knownModules = setOf(
        "event_loop", "gui", "gui/loading", "gui/empty_screen", "gui/submenu", "gui/text_input",
        "gui/number_input", "gui/button_panel", "gui/popup", "gui/button_menu", "gui/menu", "gui/vi_list",
        "gui/byte_input", "gui/text_box", "gui/dialog", "gui/file_picker", "gui/widget", "gui/icon",
        "notification", "badusb", "serial", "gpio", "math", "storage", "vgm", "subghz", "infrared",
        "blebeacon", "usbdisk", "i2c", "spi", "flipper", "tests",
    )

    fun check(code: String): List<String> {
        val issues = ArrayList<String>()
        // Balance de llaves/paréntesis/corchetes fuera de cadenas y comentarios
        val stack = ArrayDeque<Pair<Char, Int>>()
        var line = 1
        var i = 0
        var quote: Char? = null
        while (i < code.length) {
            val c = code[i]
            if (c == '\n') line++
            if (quote != null) {
                if (c == '\\') { i += 2; continue }
                if (c == quote) quote = null
            } else if (c == '/' && i + 1 < code.length && code[i + 1] == '/') {
                while (i < code.length && code[i] != '\n') i++
                continue
            } else if (c == '/' && i + 1 < code.length && code[i + 1] == '*') {
                val end = code.indexOf("*/", i + 2)
                val chunk = if (end < 0) code.substring(i) else code.substring(i, end + 2)
                line += chunk.count { it == '\n' }
                i = if (end < 0) code.length else end + 2
                continue
            } else if (c == '"' || c == '\'' || c == '`') {
                quote = c
            } else if (c in "({[") {
                stack.addLast(c to line)
            } else if (c in ")}]") {
                val open = stack.removeLastOrNull()
                val expected = when (c) { ')' -> '('; '}' -> '{'; else -> '[' }
                if (open == null || open.first != expected) issues.add("Línea $line: '$c' sin abrir o mal emparejado")
            }
            i++
        }
        if (quote != null) issues.add("Cadena sin cerrar (comilla $quote)")
        stack.forEach { issues.add("Línea ${it.second}: '${it.first}' sin cerrar") }

        // Módulos
        Regex("require\\(\\s*[\"']([^\"']+)[\"']\\s*\\)").findAll(code).forEach {
            val m = it.groupValues[1]
            if (m !in knownModules) issues.add("Módulo desconocido en Momentum: \"$m\"")
        }
        // Sintaxis no soportada por mJS
        if (code.contains("=>")) issues.add("mJS no admite funciones flecha (=>): usa function () {}")
        if (Regex("\\bclass\\s+\\w").containsMatchIn(code)) issues.add("mJS no admite clases")
        if (code.contains('`')) issues.add("mJS no admite plantillas con comillas invertidas (`)")
        if (Regex("\\b(async|await|import|export)\\b").containsMatchIn(code)) issues.add("mJS no admite async/await ni import/export: usa require()")
        if (code.contains("eventLoop.subscribe") && !code.contains("eventLoop.run()")) {
            issues.add("Hay suscripciones pero falta eventLoop.run()")
        }
        return issues
    }
}
