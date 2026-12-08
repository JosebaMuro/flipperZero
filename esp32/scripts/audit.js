// audit.js — Arsenal de auditoria para M5StickC Plus2 (firmware Bruce)
// =====================================================================
// Un unico script con menu que agrupa los flujos de auditoria mas utiles
// para un ADMINISTRADOR DE REDES Y SISTEMAS DOMOTICOS que revisa SU PROPIA
// infraestructura. Navegacion con los 3 botones del StickC (Prev/Sel/Next);
// Esc (boton lateral) sale.
//
// Cargar desde: Bruce -> Others -> Interpreter -> audit.js
//
// AVISO LEGAL: usar solo sobre equipos y redes propios o con autorizacion
// expresa por escrito. No incluye ataques a terceros ni denegacion de servicio.
// Los flujos ofensivos de Bruce (deauth, evil portal, etc.) estan en sus menus
// nativos y deben usarse igualmente solo en entornos autorizados.
//
// Cada flujo guarda un informe JSON en la flash interna (prefijo /BruceAudit_)
// para revisarlo despues o alimentarlo a la IA local del proyecto.

var wifi = require('wifi');
var dialog = require('dialog');
var storage = require('storage');
var device = require('device');
var serial = require('serial');

var TFT_W = 240, TFT_H = 135; // M5StickC Plus2 en horizontal (ROTATION=3)

// ---------- utilidades ----------

function log(s) { try { serial.println(s); } catch (e) {} }

function nowStamp() {
    // No hay RTC fiable sin configurar; usamos millis como id de informe.
    return "" + Date.now();
}

function saveReport(name, obj) {
    var path = "/BruceAudit_" + name + ".json";
    var json = JSON.stringify(obj, null, 1);
    try {
        storage.write(path, json);
        log("Informe guardado: " + path);
        return path;
    } catch (e) {
        log("No se pudo guardar " + path + ": " + e);
        return null;
    }
}

function showText(title, text) {
    try {
        dialog.createTextViewer(text, {
            fontSize: 1, startX: 8, startY: 20,
            width: TFT_W - 16, height: TFT_H - 28,
            indentWrappedLines: true
        });
    } catch (e) {
        dialog.info(text.substring(0, 300), true);
    }
}

// Clasifica el cifrado de un AP en nivel de riesgo.
function classify(enc) {
    enc = ("" + enc).toUpperCase();
    if (enc.indexOf("OPEN") >= 0) return { lvl: 3, tag: "ABIERTA" };
    if (enc.indexOf("WEP") >= 0) return { lvl: 3, tag: "WEP(obsoleto)" };
    if (enc.indexOf("WPA3") >= 0) return { lvl: 0, tag: "WPA3" };
    if (enc === "WPA_PSK" || enc.indexOf("WPA_PSK") >= 0) return { lvl: 2, tag: "WPA(debil)" };
    if (enc.indexOf("ENTERPRISE") >= 0) return { lvl: 1, tag: "Enterprise" };
    if (enc.indexOf("WPA2") >= 0) return { lvl: 1, tag: "WPA2" };
    return { lvl: 1, tag: enc };
}

function scan() {
    dialog.info("Escaneando WiFi...", false);
    var nets = [];
    try { nets = wifi.scan() || []; } catch (e) { dialog.error("Scan fallo: " + e, true); }
    return nets;
}

// ---------- flujo 1: inventario WiFi ----------
function wifiInventory() {
    var nets = scan();
    var open = 0, weak = 0, strong = 0;
    var risky = [];
    var list = [];
    for (var i = 0; i < nets.length; i++) {
        var n = nets[i];
        var c = classify(n.encryptionType);
        var entry = {
            ssid: n.SSID, bssid: n.MAC, rssi: n.RSSI,
            channel: n.channel, enc: n.encryptionType, risk: c.tag
        };
        list.push(entry);
        if (c.lvl === 3) { open++; risky.push(entry); }
        else if (c.lvl === 2) { weak++; risky.push(entry); }
        else if (c.lvl === 0) { strong++; }
    }
    var report = {
        tool: "wifi_inventory", ts: nowStamp(),
        total: nets.length, open_or_wep: open, weak_wpa: weak, wpa3: strong,
        networks: list
    };
    saveReport("wifi_inventory", report);

    var txt = "== Inventario WiFi ==\n";
    txt += "APs: " + nets.length + "  |  Abiertas/WEP: " + open + "\n";
    txt += "WPA debil: " + weak + "  |  WPA3: " + strong + "\n\n";
    if (risky.length) {
        txt += "-- En riesgo --\n";
        for (var j = 0; j < risky.length && j < 20; j++) {
            txt += "[" + risky[j].risk + "] " + risky[j].ssid +
                   " (ch" + risky[j].channel + ", " + risky[j].rssi + "dBm)\n";
        }
    } else {
        txt += "Sin APs abiertos/WEP/WPA debil a la vista.\n";
    }
    txt += "\nInforme: /BruceAudit_wifi_inventory.json";
    showText("Inventario", txt);
}

// ---------- flujo 2: survey de canales (2.4 GHz) ----------
function channelSurvey() {
    var nets = scan();
    var perCh = {};
    for (var i = 0; i < nets.length; i++) {
        var ch = nets[i].channel;
        perCh[ch] = (perCh[ch] || 0) + 1;
    }
    // Canales no solapados recomendados en 2.4 GHz: 1, 6, 11.
    var best = [1, 6, 11].sort(function (a, b) {
        return (perCh[a] || 0) - (perCh[b] || 0);
    })[0];

    var report = { tool: "channel_survey", ts: nowStamp(), per_channel: perCh, recommended: best };
    saveReport("channel_survey", report);

    var txt = "== Survey de canales (2.4GHz) ==\n\n";
    for (var ch = 1; ch <= 13; ch++) {
        var cnt = perCh[ch] || 0;
        if (cnt > 0) txt += "ch" + (ch < 10 ? " " : "") + ch + ": " + bar(cnt) + " " + cnt + "\n";
    }
    txt += "\nCanal recomendado: " + best + " (menos saturado de 1/6/11)";
    showText("Canales", txt);
}
function bar(n) { var s = ""; for (var i = 0; i < n && i < 16; i++) s += "#"; return s; }

// ---------- flujo 3: deteccion de rogue AP / evil twin ----------
function rogueApCheck() {
    var nets = scan();
    // SSIDs vistos con mas de un BSSID = posible gemelo malvado (o roaming legitimo).
    var bySsid = {};
    for (var i = 0; i < nets.length; i++) {
        var s = nets[i].SSID;
        if (!s) continue;
        bySsid[s] = bySsid[s] || {};
        bySsid[s][nets[i].MAC] = nets[i].channel;
    }

    // Base de referencia (lista blanca) de BSSIDs conocidos.
    var baseline = null;
    try { baseline = JSON.parse(storage.read("/BruceAudit_baseline.json")); } catch (e) {}

    if (!baseline) {
        var save = dialog.choice({ "Guardar base actual": "y", "Solo ver duplicados": "n" });
        if (save === "y") {
            var bl = {};
            for (var k = 0; k < nets.length; k++) bl[nets[k].MAC] = nets[k].SSID;
            saveReport("baseline", bl);
            dialog.success("Base guardada como lista blanca.", true);
        }
    }

    var newAps = [], twins = [];
    for (var ssid in bySsid) {
        var macs = Object.keys(bySsid[ssid]);
        if (macs.length > 1) twins.push({ ssid: ssid, bssids: macs });
    }
    if (baseline) {
        for (var m = 0; m < nets.length; m++) {
            if (!baseline[nets[m].MAC]) newAps.push({ ssid: nets[m].SSID, bssid: nets[m].MAC });
        }
    }

    var report = { tool: "rogue_ap_check", ts: nowStamp(), possible_evil_twins: twins, new_aps_vs_baseline: newAps };
    saveReport("rogue_ap_check", report);

    var txt = "== Rogue AP / Evil twin ==\n\n";
    txt += "SSID con >1 BSSID: " + twins.length + "\n";
    for (var t = 0; t < twins.length && t < 8; t++)
        txt += " * " + twins[t].ssid + " (" + twins[t].bssids.length + " BSSIDs)\n";
    if (baseline) {
        txt += "\nNuevos vs base: " + newAps.length + "\n";
        for (var a = 0; a < newAps.length && a < 8; a++)
            txt += " + " + newAps[a].ssid + " " + newAps[a].bssid + "\n";
    } else {
        txt += "\n(Sin base de referencia aun)";
    }
    showText("Rogue AP", txt);
}

// ---------- conexion a la red propia ----------
function connectOwn() {
    var nets = scan();
    var opts = {};
    for (var i = 0; i < nets.length && i < 25; i++) {
        if (nets[i].SSID) opts[nets[i].SSID + " (" + nets[i].RSSI + "dBm)"] = nets[i].SSID;
    }
    opts["(escribir SSID a mano)"] = "__manual";
    var pick = dialog.choice(opts);
    if (pick === "" || pick === undefined) return null;

    var ssid = pick;
    var keyboard = require('keyboard');
    if (pick === "__manual") ssid = keyboard.keyboard("", 32, "SSID de tu red");
    if (!ssid) return null;

    var pwd = keyboard.keyboard("", 63, "Password de " + ssid);
    dialog.info("Conectando a " + ssid + "...", false);
    var ok = false;
    try { ok = wifi.connect(ssid, 8, pwd); } catch (e) { log("connect err " + e); }
    if (!ok) { dialog.error("No conecto a " + ssid, true); return null; }
    return ssid;
}

function httpProbe(url) {
    var r = { url: url, ok: false, status: 0, server: "", note: "" };
    try {
        var res = wifi.httpFetch(url, { method: "GET" });
        r.status = res.status || res.response || 0;
        r.ok = !!res.ok;
        var h = res.headers || {};
        r.server = h["Server"] || h["server"] || "";
    } catch (e) { r.note = "" + e; }
    return r;
}

// ---------- flujo 4: auditar MI red (puerta de enlace + servicios) ----------
function ownAudit() {
    var ssid = connectOwn();
    if (!ssid) return;

    var gwBases = ["http://192.168.1.1", "http://192.168.0.1", "http://192.168.1.254", "http://10.0.0.1"];
    var results = [];
    dialog.info("Probando puerta de enlace...", false);
    for (var i = 0; i < gwBases.length; i++) results.push(httpProbe(gwBases[i] + "/"));

    var reachable = [];
    for (var k = 0; k < results.length; k++) if (results[k].status > 0) reachable.push(results[k]);

    var report = { tool: "own_audit", ts: nowStamp(), ssid: ssid, gateway_probes: results };
    saveReport("own_audit", report);

    var txt = "== Auditar MI red ==\nSSID: " + ssid + "\n\n";
    if (reachable.length) {
        txt += "Web del router accesible en:\n";
        for (var r = 0; r < reachable.length; r++) {
            txt += " " + reachable[r].url + " -> " + reachable[r].status +
                   (reachable[r].server ? " (" + reachable[r].server + ")" : "") + "\n";
        }
        txt += "\nRevisa: panel sin HTTPS, credenciales por defecto, UPnP.";
    } else {
        txt += "No respondio ninguna IP de router comun.\nUsa 'Sondeo IoT/HTTP' con tus IPs.";
    }
    try { wifi.disconnect(); } catch (e) {}
    showText("Mi red", txt);
}

// ---------- flujo 5: sondeo IoT/HTTP de mis dispositivos ----------
function iotProbe() {
    var hostsPath = "/BruceAudit_hosts.txt";
    var hosts = [];
    try {
        var raw = storage.read(hostsPath) || "";
        var lines = raw.split("\n");
        for (var i = 0; i < lines.length; i++) {
            var h = lines[i].replace(/\r/g, "").trim();
            if (h && h.indexOf("#") !== 0) hosts.push(h);
        }
    } catch (e) {}

    if (!hosts.length) {
        var kb = require('keyboard');
        dialog.info("No hay lista de hosts.\nCrea " + hostsPath +
                    " (una IP/URL por linea) via la web de Bruce,\no escribe una ahora.", true);
        var one = kb.keyboard("192.168.1.", 40, "IP o URL de un dispositivo");
        if (!one) return;
        hosts = [one];
        try { storage.write(hostsPath, one + "\n"); } catch (e) {}
    }

    var ssid = connectOwn();
    if (!ssid) return;

    var results = [];
    for (var j = 0; j < hosts.length; j++) {
        var url = hosts[j];
        if (url.indexOf("http") !== 0) url = "http://" + url;
        dialog.info("Sondeando " + hosts[j] + " (" + (j + 1) + "/" + hosts.length + ")", false);
        results.push(httpProbe(url));
    }
    try { wifi.disconnect(); } catch (e) {}

    var report = { tool: "iot_http_probe", ts: nowStamp(), ssid: ssid, hosts: results };
    saveReport("iot_http_probe", report);

    var txt = "== Sondeo IoT / HTTP ==\n\n";
    for (var r = 0; r < results.length; r++) {
        var x = results[r];
        txt += (x.status > 0 ? "[" + x.status + "] " : "[---] ") + x.url +
               (x.server ? " " + x.server : "") + "\n";
    }
    txt += "\nExpuesto sin auth? -> pon password/HTTPS.";
    showText("IoT probe", txt);
}

// ---------- flujo 6: estado del equipo ----------
function deviceHealth() {
    var batt = "?", board = "?";
    try { batt = device.getBatteryCharge(); } catch (e) {}
    try { board = device.getBoard(); } catch (e) {}
    var report = { tool: "device_health", ts: nowStamp(), board: board, battery_pct: batt };
    saveReport("device_health", report);
    showText("Equipo", "== Estado ==\nPlaca: " + board + "\nBateria: " + batt + "%\n");
}

// ---------- menu principal ----------
log("audit.js iniciado");
while (true) {
    var opts = {};
    opts["1 Inventario WiFi"] = wifiInventory;
    opts["2 Survey de canales"] = channelSurvey;
    opts["3 Rogue AP / evil twin"] = rogueApCheck;
    opts["4 Auditar MI red"] = ownAudit;
    opts["5 Sondeo IoT/HTTP"] = iotProbe;
    opts["6 Estado del equipo"] = deviceHealth;

    // dialog.choice necesita valores primitivos; mapeamos etiqueta->clave.
    var menu = {};
    var keys = [];
    for (var label in opts) { menu[label] = label; keys.push(label); }
    var choice = dialog.choice(menu);
    if (choice === "" || choice === undefined) break;

    try { opts[choice](); } catch (e) { dialog.error("Error en el flujo:\n" + e, true); }
}
log("audit.js fin");
