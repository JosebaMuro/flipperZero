// audit_uart_probe.js — Sondeo de consolas UART de debug.
// USO AUTORIZADO: solo sobre tu propio dispositivo. Conecta TX=pin13, RX=pin14,
// GND comun. Prueba baudios comunes y vuelca cualquier banner que aparezca:
// muchos equipos exponen una consola de debug sin proteger.
let serial = require("serial");
let notify = require("notification");

let bauds = [9600, 19200, 38400, 57600, 115200];

print("== Sondeo UART (uso autorizado) ==");
for (let i = 0; i < bauds.length; i++) {
    print("-- " + to_string(bauds[i]) + " baud --");
    serial.setup("usart", bauds[i]);
    notify.blink("yellow", "short");
    let line = serial.readln(1500);
    if (line !== undefined && line.length > 0) {
        print("  RX: " + line);
    } else {
        print("  (sin datos)");
    }
    serial.end();
}
notify.success();
print("Un banner legible = consola de debug expuesta. Protegela o deshabilitala.");
