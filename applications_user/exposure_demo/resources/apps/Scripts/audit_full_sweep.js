// audit_full_sweep.js — ORQUESTACION: barrido de exposicion del entorno.
// Secuencia varios sondeos simples (Sub-GHz + I2C + UART) para un objetivo
// concreto: "que expone mi entorno ahora mismo". Escribe un informe JSON en
// /ext/apps_data/exposure_demo/ con el mismo formato que la app Exposure Demo,
// para que la IA del APK lo analice junto al resto.
// USO AUTORIZADO: solo tu propio entorno o con permiso.
let subghz = require("subghz");
let i2c = require("i2c");
let serial = require("serial");
let notify = require("notification");
let storage = require("storage");

let findings = [];

function addFinding(source, data_type, severity, detail, reveals, categories) {
    findings.push({
        source: source, data_type: data_type, severity: severity,
        detail: detail, raw_ref: null, capture: "live_read",
        reveals: reveals, data_categories: categories
    });
}

print("== Barrido de exposicion (orquestacion) ==");
notify.blink("magenta", "long");

// --- Paso 1: Sub-GHz ---
print("[1/3] Sub-GHz...");
let freqs = [315000000, 433920000, 868350000, 915000000];
subghz.setup();
for (let i = 0; i < freqs.length; i++) {
    let f = subghz.setFrequency(freqs[i]);
    subghz.setRx();
    delay(80);
    let rssi = subghz.getRssi();
    subghz.setIdle();
    if (rssi > -85) {
        addFinding("subghz", "Transmisor activo @ " + to_string(f / 1000000) + " MHz",
            "med", "RSSI " + to_string(rssi) + " dBm",
            "Hay un emisor Sub-GHz activo cerca (mando/sensor); podria capturarse o replicarse.",
            ["telemetry", "identifier"]);
    }
}
subghz.end();

// --- Paso 2: I2C ---
print("[2/3] I2C...");
let i2cFound = 0;
for (let addr = 1; addr < 128; addr++) {
    if (i2c.isDeviceReady(addr)) {
        i2cFound++;
        addFinding("gpio", "Chip I2C en 0x" + addr.toString(16),
            "low", "Responde en el bus I2C",
            "Chip accesible por el bus (EEPROM/sensor/RTC); legible si hay acceso fisico.",
            ["device_fingerprint"]);
    }
}
print("  I2C: " + to_string(i2cFound) + " dispositivos");

// --- Paso 3: UART ---
print("[3/3] UART...");
let bauds = [9600, 115200];
for (let i = 0; i < bauds.length; i++) {
    serial.setup("usart", bauds[i]);
    let line = serial.readln(1200);
    serial.end();
    if (line !== undefined && line.length > 0) {
        addFinding("gpio", "Consola UART @ " + to_string(bauds[i]) + " baud",
            "high", "Banner: " + line,
            "Consola de debug expuesta por UART; suele dar acceso al sistema.",
            ["access_credential", "device_fingerprint"]);
        break;
    }
}

// --- Informe ---
let maxSev = "none";
for (let i = 0; i < findings.length; i++) {
    let s = findings[i].severity;
    if (s === "high") maxSev = "high";
    else if (s === "med" && maxSev !== "high") maxSev = "med";
    else if (s === "low" && maxSev === "none") maxSev = "low";
}

let report = {
    version: 1,
    device: "Flipper Zero",
    firmware: "Momentum Lean Audit",
    captured_at: "",
    scope_ack: "self_audit_or_authorized_test",
    summary: to_string(findings.length) + " hallazgos; max severidad: " + maxSev,
    findings: findings
};

storage.makeDirectory("/ext/apps_data");
storage.makeDirectory("/ext/apps_data/exposure_demo");
let path = "/ext/apps_data/exposure_demo/sweep.json";
let f = storage.openFile(path, "w", "create_always");
f.write(JSON.stringify(report));
f.close();

notify.success();
print("Hallazgos: " + to_string(findings.length) + " (max " + maxSev + ")");
print("Informe: " + path);
print("Pasalo al APK para consejos de proteccion.");
