# Scripts de auditoría (flujos de trabajo) para Bruce

`audit.js` es un **único script con menú** que agrupa los flujos de auditoría más
útiles para un **administrador de redes y sistemas domóticos** que revisa su
propia infraestructura. Se navega con los 3 botones del M5StickC Plus2.

> ⚠️ **Uso autorizado.** Ejecútalo solo sobre equipos y redes **propios** o con
> permiso expreso. No incluye ataques a terceros ni denegación de servicio.

## Cómo cargarlo en el stick

El M5StickC Plus2 **no tiene ranura microSD**: los scripts van en la **flash
interna (LittleFS)**. Dos formas:

1. **Interfaz web de Bruce** (lo más cómodo): en Bruce entra en
   *Connect → WiFi AP* (o conéctalo a tu red) y abre su IP en el navegador →
   pestaña de archivos → sube `audit.js` a la carpeta del intérprete.
2. **Por serie/USB** con la propia app o con `curl` contra la web de Bruce.

Luego: **Others → Interpreter → `audit.js`**.

## Flujos incluidos

| # | Flujo | Qué hace | Informe |
|---|-------|----------|---------|
| 1 | **Inventario WiFi** | Escanea y clasifica APs por riesgo (abiertas/WEP/WPA débil/WPA2/WPA3). | `/BruceAudit_wifi_inventory.json` |
| 2 | **Survey de canales** | Cuenta APs por canal 2.4 GHz y recomienda el menos saturado (1/6/11). | `/BruceAudit_channel_survey.json` |
| 3 | **Rogue AP / evil twin** | Marca SSIDs con varios BSSID y compara contra una lista blanca guardada. | `/BruceAudit_rogue_ap_check.json` |
| 4 | **Auditar MI red** | Se conecta a tu red y comprueba si el panel del router responde por HTTP. | `/BruceAudit_own_audit.json` |
| 5 | **Sondeo IoT/HTTP** | Prueba una lista de IPs/URLs tuyas (`/BruceAudit_hosts.txt`) y anota estado/servidor. | `/BruceAudit_iot_http_probe.json` |
| 6 | **Estado del equipo** | Placa y batería. | `/BruceAudit_device_health.json` |

Cada flujo deja un **informe JSON** en la flash (prefijo `/BruceAudit_`), pensado
para revisarlo en el propio stick, descargarlo por la web de Bruce, o alimentarlo
a la IA local del proyecto.

## El resto del arsenal está en los menús nativos de Bruce

Bruce ya trae **todas** sus herramientas compiladas en este firmware (no es la
versión *LITE*). Lo que no cubre `audit.js` se usa desde su menú:

- **WiFi:** AP, sniffer, deauth, Evil Portal (captive portal de pruebas),
  TelNet/SSH, escáner de red, ARP, Wireguard, Pwnagotchi.
- **BLE:** escaneo, Bad BLE (Ducky), spam de anuncios.
- **IR:** TV-B-Gone, receptor, replay (útil para mandos de domótica).
- **RF/SubGHz:** con módulo CC1101 externo (replay, spectrum, jammer).
- **RFID/NFC:** con módulo PN532/RC522 externo.
- **BadUSB**, **FM**, herramientas de bus (**UART/I2C/SPI/JTAG**), **ESP-NOW**,
  intérprete **JavaScript**.

> Las funciones ofensivas (deauth, spam, portales) son para **pruebas
> autorizadas en tu entorno**. Úsalas con consentimiento.
