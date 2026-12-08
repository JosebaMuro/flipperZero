// audit_i2c_scan.js — Escaneo de bus I2C (recon de hardware).
// USO AUTORIZADO: solo sobre tu propio dispositivo. Conecta SDA=pin15, SCL=pin16,
// GND comun y alimentacion adecuada. Lista las direcciones que responden.
let i2c = require("i2c");
let notify = require("notification");

print("== Escaneo I2C (uso autorizado) ==");
let found = 0;
for (let addr = 1; addr < 128; addr++) {
    if (i2c.isDeviceReady(addr)) {
        print("Dispositivo en 0x" + addr.toString(16));
        found++;
    }
}
print("Total dispositivos: " + to_string(found));
if (found > 0) {
    notify.success();
    print("Cada direccion es un chip accesible por el bus (EEPROM, sensor, RTC...).");
} else {
    notify.error();
    print("Sin respuesta. Revisa conexiones/pull-ups.");
}
