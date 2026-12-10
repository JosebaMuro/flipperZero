# Documentación técnica — Momentum "Lean Audit"

## 1. Qué es este proyecto

Un *harness* de build reproducible, no una copia del firmware. Compila
**Momentum** (fork de la familia Unleashed/OFW para Flipper Zero) fijado a un
commit concreto, aplicando una configuración que:

1. Optimiza el binario para tamaño (`COMPACT=1`, `DEBUG=0`).
2. Usa el stack BLE *light* (`ble_light`) para dejar más flash libre.
3. No compila las ~245 apps externas de serie (`SKIP_EXTERNAL=True`) y en su
   lugar construye solo un set de auditoría (`EXTRA_EXT_APPS`).

La compilación la hace GitHub Actions con el **toolchain oficial de Flipper**
(`arm-none-eabi-gcc` 12.3/13.2 que descarga `fbt`), garantizando binarios
equivalentes a los oficiales.

## 2. Hardware objetivo

- MCU: **STM32WB55** (Cortex-M4 @ 64 MHz, 1 MB flash, 256 KB RAM; radio BLE en el
  core M0+ "copro").
- `TARGET_HW = 7` (Flipper Zero f7).
- Periféricos de fábrica usados por el set: CC1101 (Sub-GHz), lector 125 kHz
  (RFID LF), ST25R3916 (NFC HF), LED IR + receptor, 1-Wire (iButton), GPIO/UART/
  SPI/I²C en el header, USB, Bluetooth LE.

## 3. Estructura del firmware (Momentum)

```
applications/
  main/        apps del menú principal (nfc, subghz, lfrfid, infrared,
               ibutton, gpio, bad_usb, u2f, archive, momentum_app)
  services/    servicios de sistema (gui, input, storage, bt, cli, loader,
               notification, power, dialogs, desktop…)
  settings/    apps del menú de ajustes
  system/      apps de sistema (js_app, hid, updater, findmy)
  debug/       apps de depuración
  external/    submódulo Momentum-Apps: apps .fap de la comunidad
assets/        iconos, animaciones del dolphin, protobuf, asset packs
furi/          núcleo (RTOS wrapper, record store, threads, memmgr)
lib/           submódulos (stm32wb_hal, FreeRTOS, mbedtls, nanopb, mlib…)
targets/f7/    HAL específico, linker, startup, api_symbols.csv
scripts/       fbt helpers (version.py, get_env.py, assets…)
site_scons/    definición del build (cc.scons = flags del compilador)
fbt_options.py config por defecto del build
```

## 4. Sistema de build: `fbt`

`fbt` (Flipper Build Tool) es un wrapper de SCons. Comandos relevantes:

| Comando | Qué produce |
|---|---|
| `./fbt` | firmware (config Release por defecto) |
| `./fbt updater_package` | el `.tgz` instalable (firmware + updater + recursos) |
| `./fbt fap_dist` | compila las `.fap` y las copia a `dist/` |
| `./fbt copro_dist` | prepara el binario del coprocesador de radio |
| `./fbt faps` / `./fbt fap_<appid>` | todas las FAP / una sola |
| `./fbt launch APPSRC=applications_user/<app>` | compila y sube una FAP por USB |
| `./fbt get_apiversion` | versión del API para FAPs |

Salidas (en `dist/f7-*/`):
- `flipper-z-f7-update-<suf>.tgz` — paquete de actualización (lo que se instala).
- `flipper-z-f7-full-<suf>.dfu` — imagen completa para USB DFU.
- `flipper-z-f7-sdk-<suf>.zip` — SDK para compilar FAPs con `ufbt`.
- `build/latest/resources/` — recursos para la SD (asset packs + FAPs).

### Flags de compilación (`site_scons/cc.scons`)
Se compila para `cortex-m4` con FPU `fpv4-sp-d16`, `-Wall -Wextra -Werror`,
*function/data sections* para *garbage collection* del linker. `COMPACT`/`DEBUG`
ajustan `-Og/-Os` y los símbolos de depuración.

## 5. La configuración ligera (`config/fbt_options_local.py`)

`fbt_options.py` ejecuta, si existe, `fbt_options_local.py` al final, de modo que
este fichero **sobrescribe** los valores por defecto. Está en `.gitignore` de
Momentum, así que no rompe el check de "working tree limpio" de su CI.

Puntos clave:
- `SKIP_EXTERNAL = True` + `EXTRA_EXT_APPS = [...]` → solo se compilan las FAP
  listadas (por su **appid**, no por el nombre de carpeta).
- `COMPACT = 1`, `DEBUG = 0`, `COPRO_STACK_TYPE = "ble_light"`.

Para cambiar el set, edita `EXTRA_EXT_APPS` con los **appid** correctos (ver el
dossier RAG para el mapa carpeta→appid).

## 6. CI (`.github/workflows/build.yml`)

Pasos: checkout del harness → `git clone` de Momentum + `submodule update
--recursive --depth 1` → `git remote remove origin` (evita un crash de
`version.py` con HEAD *detached*) → copia de la config → `./fbt ... copro_dist
updater_package fap_dist` → recoge artefactos → `upload-artifact` →
en tags `v*`, `release.yml` llama a este workflow (y a los del M5StickC y el
APK) como reutilizables, en paralelo, y publica un único Release con todo.

`MOMENTUM_REF` fija el commit base; súbelo para actualizar la base del firmware.

## 7. Diferencias al compilar en local con toolchain del sistema

El `arm-none-eabi-gcc` de distribución (p. ej. Ubuntu 13.2.1) es **más estricto**
que el toolchain de Flipper y rompe el build con `-Werror` (strict-aliasing en el
HAL, `PRIu64` en mjs, etc.). Por eso el build fiable usa el toolchain oficial que
descarga `fbt`. Si compilas con el del sistema, añade `-Wno-error` en
`site_scons/cc.scons` (solo para ese build local).

## 8. CI de tools de usuario (`.github/workflows/build-fap.yml`)

Workflow APARTE de `build.yml`/`release.yml` para compilar una `.fap` suelta
(p. ej. la que genera la IA de la app), sin que un fallo bloquee el firmware.

- Disparadores: `workflow_call`, `workflow_dispatch` (inputs `project_path`,
  `ref`, `release_tag`) y `pull_request` (valida `user_faps/example_hello/`).
- Pasos: lee el `appid` de `application.fam` → `gh release download` del
  `flipper-z-f7-sdk-*.zip` del Release → `ufbt update --hw-target=f7 --local=<zip>`
  (el `--hw-target` es obligatorio con `--local`) → `ufbt` en la carpeta del
  proyecto → sube el artifact **`user-fap-<appid>`**.
- Fijar ufbt al SDK publicado garantiza que la `.fap` case con la API del
  firmware instalado. El índice de esa API está en `docs/API_INDEX.md`.

La app lo dispara por la API de GitHub una vez el workflow esté en `main`
(`workflow_dispatch` solo corre en la rama por defecto). Ver el dossier RAG para
el flujo completo (`user_faps/<nombre>/` → dispatch → artifact → instalar por BLE).
