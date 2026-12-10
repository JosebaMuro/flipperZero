# Guía de usuario — Momentum "Lean Audit"

Firmware para Flipper Zero enfocado en **auditorías de seguridad autorizadas** de
sistemas automatizados, usando solo los periféricos de fábrica.

> ⚠️ **Uso responsable.** Emplea estas herramientas únicamente sobre sistemas de
> tu propiedad o para los que tengas **autorización por escrito**. Capturar,
> clonar o reproducir señales ajenas puede ser ilegal en tu país.

---

## 1. Instalación

### Opción A — qFlipper o app móvil (recomendada)
1. Descarga el paquete `flipper-z-f7-update-*.tgz` del *Release* (o del *artifact*
   de GitHub Actions).
2. Conecta el Flipper por USB (o por Bluetooth con la app móvil).
3. En qFlipper: menú **⋮ → Install from file** → elige el `.tgz`.
4. El Flipper se reinicia en modo actualización y aplica el firmware.

### Opción B — Web updater
1. Abre <https://lab.flipper.net/> en Chrome/Edge con el Flipper conectado.
2. **Install from file** → selecciona el `.tgz`.

### Opción C — USB DFU (recuperación)
Si el Flipper no arranca: mantén **IZQUIERDA + ATRÁS** para entrar en DFU y
flashea `flipper-z-f7-full-*.dfu` con qFlipper o `dfu-util`.

> Haz copia de tu tarjeta SD antes de actualizar. El firmware custom puede anular
> la garantía.

---

## 2. Dónde están las herramientas

- Las herramientas de **periféricos de fábrica** (NFC, Sub-GHz, 125 kHz RFID,
  Infrarrojos, iButton, GPIO, Bad USB, U2F) están en el **menú principal**.
- Las herramientas del **set de auditoría** (las `.fap`) están en **Apps**,
  organizadas por categoría (Sub-GHz, NFC, RFID, Infrared, iButton, GPIO, Tools…).

---

## 3. Flujo típico de auditoría por periférico

### 📶 NFC 13.56 MHz (control de acceso, tarjetas)
1. **NFC → Read** para identificar la tarjeta (tipo, UID, tecnología).
2. Si es MIFARE Classic y pide claves: **Apps → NFC → mfkey** para recuperar las
   claves a partir de capturas *nonce* del lector.
3. Edita o analiza el volcado con **mfc_editor**.
4. Para pruebas de escritura/clonado controlado: **nfc_magic** (tarjetas "magic").
5. Control de accesos HID iCLASS/Picopass: **picopass** / **seader**.
6. Enviar comandos a bajo nivel: **nfc_apdu_runner**.

### 📡 Sub-GHz (mandos, barreras, telemandos industriales)
1. **Sub-GHz → Read / Read RAW** para capturar la señal.
2. Analiza el protocolo en vivo con **protoview** o **sub_analyzer**.
3. Localiza la frecuencia activa con **radio_scanner** / **spectrum_analyzer**.
4. Prueba de mandos de código fijo/rolling mal implementado: **subghz_bruteforcer**.
5. Secuencias y repetición controlada: **subghz_playlist**, **subghz_scheduler**.
6. Buscapersonas industriales: **pocsag_pager**.

### 💳 RFID 125 kHz (fichajes, accesos antiguos)
1. **125 kHz RFID → Read** para leer EM/HID/Indala.
2. Clonar a un T5577 en blanco: **t5577_multiwriter** / **t5577_writer**.
3. Generar IDs de prueba: **em4100_generator**.
4. Fuzzing del lector: **fuzzer_rfid**.

### 🔴 Infrarrojos (paneles, HVAC, kioscos)
1. **Infrared → Learn** para capturar un mando.
2. Captura/analiza tramas crudas con **ir_scope**.
3. Mando universal avanzado y escenas: **flipper_xremote**.

### 🔑 iButton / 1-Wire (cerraduras Dallas)
1. **iButton → Read** para leer la llave.
2. Convierte entre formatos con **ibutton_converter**.
3. Fuzzing del lector: **fuzzer_ibtn**.

### 🔌 GPIO / UART / SPI / I²C (bus hacking)
1. **uart_terminal**: conecta a consolas de debug (UART TX/RX en los pines 13/14).
2. **i2ctools**: escanea direcciones de un bus I²C (pines 15/16).
3. **spi_mem_manager**: vuelca/escribe memorias flash SPI (25xx) de un dispositivo.
4. **signal_generator** / **gpio_controller**: generar señales y controlar pines.

### 🖥️ USB
- **Bad USB** (integrado): ejecuta scripts Ducky/BadKB en el objetivo.
- **mass_storage**: emula una unidad USB.
- **U2F** (integrado): segundo factor FIDO.

### 🛡️ Exposure Demo (auditoría defensiva de TU exposición)
En **Apps → Tools → Exposure Demo**. Demuestra, de forma defensiva, qué datos
exponen tus propias tarjetas, llaves y mandos, y genera un informe para que la
IA de la app te dé consejos de protección. Opciones:
1. **Escanear mi material**: inventaría lo que ya tienes guardado en la SD
   (NFC, RFID 125 kHz, Sub-GHz, Infrarrojos, iButton) y clasifica qué revela cada
   volcado y su riesgo.
2. **Leer en vivo**: acerca TU llave **iButton**, TU tarjeta **RFID 125 kHz** o
   TU tarjeta **NFC** y la app detecta la tecnología y qué expone.
3. Todo se guarda en `SD:/apps_data/exposure_demo/<fecha>.json`; pásalo a la app
   Android (pestaña Auditoría) por BLE para el análisis y los consejos.

> Solo sobre material propio o con autorización; la app avisa al entrar.

---

## 4. Preguntas frecuentes

**¿Puedo añadir más apps?** Sí: cualquier `.fap` compatible se copia a
`SD:/apps/<categoría>/`. Para compilar las tuyas, mira la guía técnica y el
dossier RAG.

**¿Por qué no trae WiFi/ESP32 ni NRF24?** Porque este firmware se centra en los
periféricos **de fábrica**. Esas apps requieren hardware externo y quedan fuera
del alcance.

**¿Cómo vuelvo al firmware oficial?** Instala el `.tgz` oficial desde qFlipper o
el web updater; se puede ir y volver sin problema.
