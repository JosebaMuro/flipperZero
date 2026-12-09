# ESP32 — M5StickC Plus2 (firmware Bruce + flasher OTG)

Rama **WiFi/ESP32** del arsenal de auditoría. Mientras el Flipper Zero cubre los
periféricos de radiofrecuencia de fábrica, el **M5StickC Plus2** (ESP32-PICO,
8 MB flash, pantalla 135×240, 3 botones, batería) corre **Bruce**, un multitool
con menú en pantalla orientado a **WiFi / BLE / IR / RF / red / IoT**.

> **Perfil objetivo:** administrador de redes y sistemas domóticos que audita su
> **propia** infraestructura. Interfaz clara en el propio stick, sin PC.
>
> ⚠️ **Uso autorizado.** Solo sobre equipos y redes propios o con permiso
> expreso. No incluye ataques a terceros ni denegación de servicio.

## Qué hay aquí

| Carpeta / archivo | Qué es |
|---|---|
| `.github/workflows/esp32-m5stickc-plus2.yml` | Compila Bruce para `m5stack-cplus2` en GitHub Actions y deja `Bruce-m5stack-cplus2.bin`. |
| `.github/workflows/esp32-flasher-apk.yml` | Compila el APK Android que flashea el stick por USB-OTG (con tests del protocolo). |
| `esp32/scripts/` | Flujos de auditoría en JavaScript (`audit.js`) para cargar en Bruce. |
| `esp32/flasher-app/` | Código del APK flasher (Kotlin + usb-serial-for-android). |

## 1. Firmware (Bruce)

Mismo patrón *harness* que el Flipper: el workflow clona `pr3y/Bruce` fijado a un
commit, lo compila con PlatformIO y produce un **único binario flasheable**
`Bruce-m5stack-cplus2.bin` (bootloader + particiones + app ya fusionados, se
escribe en **0x0**). Es la versión **completa** de Bruce (no *LITE*): trae todas
sus herramientas.

- **Build por push:** el `.bin` queda como *artifact* de la Action.
- **Release unificado:** un tag `v*` (p. ej. `v1.0.0`) publica un único Release
  con el `.bin`, el APK y el firmware del Flipper (`release.yml`).
- **Release suelto:** un tag `esp32-v*` (solo el `.bin`) o `apk-v*` (solo el APK)
  sigue funcionando.

## 2. Cómo flashear el M5StickC Plus2

De más a menos cómodo:

1. **APK por USB-OTG (móvil, sin PC):** instala `BruceFlasher-m5stickc-plus2.apk`,
   conecta el stick por OTG, pulsa *Descargar firmware* y *Flashear*. Ver
   [`flasher-app/`](flasher-app/).
2. **Web flasher (navegador con WebSerial):** Chrome/Edge en PC, o Chrome en
   Android sobre OTG → https://espressif.github.io/esptool-js/ → *Connect* →
   añadir `Bruce-m5stack-cplus2.bin` en **0x0** → *Program*. También sirve el web
   flasher oficial de Bruce.
3. **M5Burner:** importar el `.bin` como *custom firmware*.
4. **esptool (PC):**
   `esptool.py --chip esp32 --baud 921600 write_flash 0x0 Bruce-m5stack-cplus2.bin`

El M5StickC Plus2 usa el conversor USB **CH9102** (VID `0x1A86`). En Windows/macOS
puede hacer falta su driver; en Android el APK ya lo reconoce.

## 3. Flujos de auditoría (scripts)

`esp32/scripts/audit.js` agrupa, en un menú único, inventario WiFi, survey de
canales, detección de rogue AP/evil-twin, auditoría de tu propia red y sondeo
HTTP de dispositivos IoT, cada uno con informe JSON. El resto del arsenal
(deauth, Evil Portal, BLE, IR, BadUSB, etc.) está en los menús nativos de Bruce.
Ver [`scripts/README.md`](scripts/README.md).

## Créditos

Firmware base: [**Bruce**](https://github.com/pr3y/Bruce) (comunidad pr3y/Bruce).
Este repo solo aporta la configuración de build, los flujos de auditoría y el
APK flasher.
