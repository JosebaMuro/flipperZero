// audit_subghz_scan.js — Barrido de exposicion Sub-GHz (RSSI por frecuencia).
// USO AUTORIZADO: solo en tu propio entorno o con permiso. Detecta transmisores
// activos (mandos, sensores) midiendo la senal en frecuencias comunes.
let subghz = require("subghz");
let notify = require("notification");

let freqs = [300000000, 303875000, 310000000, 315000000, 318000000,
             390000000, 418000000, 433420000, 433920000, 434420000,
             868350000, 915000000];

subghz.setup();
print("== Barrido Sub-GHz (uso autorizado) ==");
notify.blink("blue", "short");

for (let i = 0; i < freqs.length; i++) {
    let f = subghz.setFrequency(freqs[i]);
    subghz.setRx();
    delay(60);
    let rssi = subghz.getRssi();
    subghz.setIdle();
    let active = rssi > -85 ? "  <-- ACTIVA" : "";
    print(to_string(f / 1000000) + " MHz  RSSI " + to_string(rssi) + " dBm" + active);
}

subghz.setIdle();
subghz.end();
notify.success();
print("Fin. Las frecuencias ACTIVAS indican transmisores a tu alrededor.");
