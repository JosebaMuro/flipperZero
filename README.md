# Flipper Zero — Momentum "Lean Audit"

Firmware **Momentum** para Flipper Zero compilado en modo *eficiente* y con un
**set de herramientas de auditoría basado únicamente en los periféricos de
fábrica** del Flipper (sin hardware externo: nada de ESP32/WiFi, NRF24, módulos
de sensores, etc.).

> **Uso previsto:** pruebas de seguridad **autorizadas** (pentesting) de
> sistemas automatizados. No se incluyen funciones orientadas a saltar
> mecanismos de seguridad ni a denegación de servicio.

Este repositorio **no** contiene una copia del firmware. Es un *harness* ligero:
una configuración de build (`config/fbt_options_local.py`) y un workflow de
GitHub Actions que clona Momentum fijado a un commit concreto, aplica la
configuración y compila con el **toolchain oficial de Flipper**, publicando el
paquete instalable como *Release*.

---

## Qué hace "eficiente" a este build

| Ajuste | Valor | Efecto |
|---|---|---|
| `COMPACT` | `1` | Optimiza el binario para **tamaño** |
| `DEBUG` | `0` | Sin símbolos de depuración (binario más pequeño y rápido) |
| `COPRO_STACK_TYPE` | `ble_light` | Stack BLE ligero → más flash libre |
| `SKIP_EXTERNAL` | `True` | No compila las ~245 apps de serie; solo el set de abajo |

El binario del firmware (lo que se flashea) lo forman las apps **integradas**,
que coinciden exactamente con las herramientas de los periféricos de fábrica:
NFC, Sub-GHz, RFID 125 kHz, Infrarrojos, iButton/1-Wire, GPIO, BadUSB/BadKB,
U2F y Archive. Las herramientas del set van como `.fap` en la SD.

---

## Set de herramientas de auditoría (por periférico)

### 📡 Sub-GHz — CC1101 (300–928 MHz)
- **subghz_bruteforcer** — fuerza bruta de mandos/garajes (secuencias de-Bruijn)
- **protoview** — análisis y decodificación de protocolos en vivo
- **sub_analyzer** — analizador de señales
- **subghz_playlist** — reproducir secuencias de capturas `.sub`
- **subghz_remote** — mando universal multi-botón
- **subghz_scheduler** — envío programado de señales
- **spectrum_analyzer** — analizador de espectro (barrido de banda)
- **radio_scanner** — escáner de frecuencias activas
- **pocsag_pager** — decodificar buscapersonas POCSAG
- **fmf_to_sub** — convertir `.fmf` a `.sub`
- **esubghz_chat** — chat cifrado Sub-GHz (prueba de enlace)

### 💳 RFID 125 kHz (LF)
- **fuzzer_rfid** — fuzzing de tarjetas LF (EM / HID / Indala…)
- **t5577_multiwriter** — clonado/escritura T5577 por lotes
- **t5577_writer** — escritura T5577 en crudo
- **em4100_generator** — generar IDs EM4100 secuenciales

### 📶 NFC 13.56 MHz (HF)
- **mfkey** — recuperar claves MIFARE Classic (nested / darkside)
- **nfc_magic** — escritura en tarjetas "magic" (Gen1a/Gen2/Gen4)
- **mfc_editor** — editar volcados MIFARE Classic
- **mifare_fuzzer** — emular/fuzzear UID y sectores
- **picopass** — HID iCLASS / Picopass
- **seader** — SAM / iCLASS SE vía lector
- **nfc_apdu_runner** — enviar secuencias APDU a tarjetas
- **nfc_maker** — crear etiquetas NDEF (URL, WiFi, etc.)
- **metroflip** — lectura de tarjetas de transporte

### 🔴 Infrarrojos
- **flipper_xremote** — mando IR avanzado y aprendizaje
- **ir_scope** — osciloscopio / captura de tramas IR

### 🔑 iButton / 1-Wire
- **fuzzer_ibtn** — fuzzing de llaves iButton (Dallas/Cyfral/Metakom)
- **ibutton_converter** — conversión entre formatos iButton

### 🔌 GPIO / UART / SPI / I²C (bus hacking con pines de fábrica)
- **uart_terminal** — terminal serie UART (consolas de debug)
- **i2ctools** — escaneo y sondeo de buses I²C
- **spi_mem_manager** — volcar/escribir memorias SPI (flash 25xx)
- **signal_generator** — generador de señales en GPIO
- **gpio_controller** — control manual de pines GPIO

### 🖥️ USB
- **mass_storage** — emular almacenamiento USB
- *(BadUSB/BadKB, HID y U2F ya vienen integrados en el firmware base)*

---

## Scripts de auditoría y payloads (en la app Exposure Demo)

La app **Exposure Demo** incluye, en sus `resources/`, scripts para el **JS Runner**
y payloads **BadUSB** de demostración, que se instalan en la SD:

- `/ext/apps/Scripts/` — scripts JS (uso autorizado):
  - `audit_subghz_scan.js` — barrido de RSSI por frecuencia (detecta transmisores).
  - `audit_i2c_scan.js` — escaneo de direcciones en un bus I²C.
  - `audit_uart_probe.js` — sondeo de consolas de debug por UART.
  - `audit_badusb_recon.js` — demo de riesgo HID al conectar a tu PC.
  - `audit_full_sweep.js` — **orquestación**: secuencia Sub-GHz + I²C + UART y
    escribe un informe JSON (formato Exposure Demo) para la IA del APK.
- `/ext/badusb/` — payloads BadUSB de concienciación (Windows/macOS), inocuos,
  para auditar tus propios equipos.

> Los scripts y payloads están pensados para **auditar material/equipos propios o
> con permiso**. No exfiltran datos.

## Compilar

### En GitHub Actions (recomendado)
Cada `push` dispara el workflow [`build.yml`](.github/workflows/build.yml), que
clona Momentum, aplica la config y compila. Los artefactos quedan en la pestaña
**Actions → último run → Artifacts**.

Para publicar un Release instalable, haz push de un tag `v*` (o créalo desde
la web: **Releases → Draft a new release → Choose a tag → `v1.0.0` → Create new tag**):

```bash
git tag v1.0.0
git push origin v1.0.0
```

El tag `v*` lanza [`release.yml`](.github/workflows/release.yml), que compila **en
paralelo** el firmware del Flipper, el firmware Bruce del M5StickC Plus2 y el APK
flasher OTG, y publica **un único Release** con todo: el `.tgz` instalable, el
`.dfu` completo, el SDK, el `resources.tgz`, `Bruce-m5stack-cplus2.bin`,
`BruceFlasher-m5stickc-plus2.apk` y un `SHA256SUMS.txt` común.

### En local
Requiere Linux/macOS y ~3 GB libres. El toolchain lo descarga `fbt`:

```bash
git clone https://github.com/Next-Flip/Momentum-Firmware.git
cd Momentum-Firmware
git checkout d3f89dfe2ef6b01839201598e9be1590cba80322
git submodule update --init --recursive --depth 1
cp ../flipperzero/config/fbt_options_local.py .
./fbt COMPACT=1 DEBUG=0 updater_package fap_dist
# salida: dist/f7-*/flipper-z-f7-update-*.tgz
```

---

## Instalar en el Flipper

1. **qFlipper** (escritorio) o la **app móvil**: *Install from file* → elige el
   `flipper-z-f7-update-*.tgz`.
2. **Web updater:** <https://lab.flipper.net/> con el Flipper conectado por USB →
   *Install from file* → el `.tgz`.
3. **USB DFU** (recuperación / si el firmware no arranca): flashea
   `flipper-z-f7-full-*.dfu`.

> ⚠️ Instalar firmware custom puede anular la garantía. Haz copia de la SD antes
> de actualizar. Úsalo solo en sistemas que tengas autorización para auditar.

---

## Estructura del repo

```
config/fbt_options_local.py   Configuración de build (eficiencia + set de apps)
.github/workflows/build.yml   CI: clona Momentum, compila y publica Release
docs/                         Documentación (usuario, técnica, dossier RAG)
esp32/                        Rama ESP32: firmware Bruce + flasher OTG para el
                              M5StickC Plus2 (ver esp32/README.md)
```

## Rama ESP32 (M5StickC Plus2)

La parte **WiFi/ESP32** del arsenal vive en [`esp32/`](esp32/): firmware
**Bruce** para el **M5StickC Plus2** compilado en Actions, un **APK** para
flashearlo por **USB-OTG** desde el móvil, y flujos de auditoría en JavaScript.
Pensado para administradores de redes y sistemas domóticos que auditan su propia
infraestructura.
