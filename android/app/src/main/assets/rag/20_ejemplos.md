# Ejemplos de herramientas JS (plantillas probadas como punto de partida)


## Ejemplo: Menú básico

Submenú + diálogo + salir con Atrás. Punto de partida para cualquier herramienta.

```js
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
```


## Ejemplo: Escáner RSSI Sub-GHz

Escucha una frecuencia y muestra la intensidad de señal cada 500 ms.

```js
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
```


## Ejemplo: Reproducir .sub

Elige un archivo .sub de la SD y lo transmite (solo equipos propios o autorizados).

```js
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
```


## Ejemplo: Mando IR (NEC)

Mando infrarrojo con varios botones. Ajusta protocolo, dirección y comando.

```js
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
```


## Ejemplo: BadUSB: texto de prueba

Escribe un texto como teclado USB. Solo en equipos propios o con autorización.

```js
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
```


## Ejemplo: GPIO: parpadeo

Hace parpadear un LED conectado al pin 7 (PC3) diez veces.

```js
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
```


## Ejemplo: Vacía

Script mínimo que escribe en la consola del JS Runner.

```js
// Herramienta nueva
print("Hola, Flipper");
```
