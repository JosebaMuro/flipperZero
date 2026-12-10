# Dossier RAG — crear y modificar herramientas del firmware Flipper Zero (Momentum)

Corpus estructurado para que una IA (local o la del estudio de herramientas de la
app Android) pueda **añadir, modificar o eliminar herramientas** del firmware.
Cada sección `## ` es un fragmento autocontenido pensado para recuperación (RAG).
Complementa al dossier de la app Android (que cubre el JS Runner / mJS y el SDK
`.d.ts`): esto cubre las **apps en C (.fap)**, el manifiesto `application.fam`, el
set de auditoría y el flujo ROM/fbt.

## Resumen del objetivo

Una "herramienta" del firmware es casi siempre una app externa `.fap`
(`apptype=FlipperAppType.EXTERNAL`): un `.elf` para Cortex-M4 con metadatos y
assets, que vive en `SD:/apps/<categoría>/<appid>.fap` y se carga bajo demanda.
Alternativamente, puede ser un script JS para el **JS Runner** (ver dossier de la
app Android). Para incluir una herramienta en este firmware "Lean Audit" basta
con añadir su `appid` a `EXTRA_EXT_APPS` en `config/fbt_options_local.py`.

## Hardware y plataforma

- MCU STM32WB55, Cortex-M4 @ 64 MHz, 1 MB flash, 256 KB RAM. `TARGET_HW=7` (f7).
- SO: FuriOS sobre FreeRTOS. API en C. Compilador `arm-none-eabi-gcc` (toolchain
  oficial de Flipper, lo descarga `fbt`).
- Periféricos de fábrica: CC1101 (Sub-GHz 300-928 MHz), lector 125 kHz (LF RFID),
  ST25R3916 (NFC 13.56 MHz), IR (TX LED + RX), 1-Wire (iButton), GPIO/UART/SPI/I²C
  en el header externo, USB, BLE.

## Estructura de carpetas del firmware

```
applications/main       apps del menú principal (nfc, subghz, lfrfid, infrared,
                        ibutton, gpio, bad_usb, u2f, archive)
applications/services   servicios de sistema (gui, input, storage, bt, cli,
                        loader, notification, power, dialogs, desktop, region)
applications/settings   apps del menú de ajustes
applications/system     js_app, hid, updater, findmy
applications/debug      apps de depuración
applications/external   submódulo Momentum-Apps: .fap de la comunidad
applications_user       carpeta para TUS apps nuevas (recomendado para ufbt)
assets                  iconos, animaciones, protobuf, asset packs
furi                    núcleo: record store, threads, memmgr, event loop
lib                     submódulos (stm32wb_hal, FreeRTOS, mbedtls, nanopb, mlib)
targets/f7              HAL, linker, startup, api_symbols.csv (API exportada)
scripts, site_scons     build (fbt / SCons); cc.scons = flags del compilador
fbt_options.py          configuración por defecto del build
```

## El manifiesto `application.fam`

Cada componente declara sus propiedades con una llamada a `App(...)`. Solo
**appid** y **apptype** son obligatorios. Un fichero `.fam` puede contener varias
`App(...)` (p. ej. una app y sus plugins).

### Parámetros principales
- **appid** (str): ID único en el build. Se usa en `EXTRA_EXT_APPS`, `requires`,
  `provides`, `conflicts`. Debe casar con `^[a-z0-9_]+$`.
- **apptype** (FlipperAppType.*): `EXTERNAL` (.fap), `APP` (menú principal),
  `SERVICE`, `SYSTEM`, `SETTINGS`, `PLUGIN`, `DEBUG`, `ARCHIVE`, `STARTUP`,
  `METAPACKAGE`.
- **name** (str): nombre mostrado en menús.
- **entry_point** (str): función C de entrada. En C++ envuélvela en `extern "C"`.
- **requires** / **provides** (list[str]): appids a incluir cuando se construye
  esta app. **conflicts**: appids incompatibles (abortan el build).
- **stack_size** (int, bytes): pila al arrancar la app. Poca → crash por overflow;
  mucha → menos heap. Típico 1-4 KB. Perfílalo con `top`/`free` en CLI.
- **requires=["gui"]** es lo habitual para apps con interfaz.

### Parámetros solo para EXTERNAL (.fap)
- **sources** (list): máscaras de fuentes, por defecto `["*.c*"]`. Prefijo `!`
  excluye. La carpeta `lib/` está reservada a `fap_private_libs`.
- **fap_version** (str o (x,y)): versión; por defecto `"0.1"`.
- **fap_icon** (str): PNG 1-bit 10x10 embebido.
- **fap_category** (str): subcategoría y **ruta en la SD**
  (`SD:/apps/<fap_category>/<appid>.fap`). Ej.: `"NFC"`, `"Sub-GHz"`, `"Tools"`.
- **fap_description**, **fap_author**, **fap_weburl** (str): metadatos.
- **fap_icon_assets** (str): carpeta de imágenes; se compilan y se usan con
  `#include "{APPID}_icons.h"`.
- **fap_libs** (list): librerías extra del firmware a enlazar.
- **fap_private_libs** (list[Lib]): librerías 3rd-party como fuentes en `lib/`.
- **targets** (list): p. ej. `["f7"]`.

### Ejemplo mínimo de `.fam` (EXTERNAL)
```python
App(
    appid="mi_herramienta",
    name="Mi Herramienta",
    apptype=FlipperAppType.EXTERNAL,
    entry_point="mi_herramienta_app",
    requires=["gui"],
    stack_size=2 * 1024,
    fap_category="Tools",
    fap_icon="icon.png",
    fap_description="Descripción corta",
    fap_author="tu_nombre",
)
```

## Esqueleto mínimo de una herramienta en C (.fap)

Estructura de carpeta en `applications_user/mi_herramienta/`:
```
application.fam
mi_herramienta.c
icon.png            (10x10, 1-bit)
```

`mi_herramienta.c` (patrón ViewDispatcher):
```c
#include <furi.h>
#include <gui/gui.h>
#include <gui/view_dispatcher.h>
#include <gui/modules/widget.h>

typedef enum { ViewMain } ViewId;

typedef struct {
    ViewDispatcher* view_dispatcher;
    Widget* widget;
} App;

static bool nav_cb(void* ctx) {
    App* app = ctx;
    // Devuelve false para salir cuando se pulsa Back en la vista raíz
    UNUSED(app);
    return false;
}

// Punto de entrada declarado en application.fam (entry_point)
int32_t mi_herramienta_app(void* p) {
    UNUSED(p);
    App* app = malloc(sizeof(App));

    Gui* gui = furi_record_open(RECORD_GUI);
    app->view_dispatcher = view_dispatcher_alloc();
    app->widget = widget_alloc();
    widget_add_string_element(
        app->widget, 64, 32, AlignCenter, AlignCenter, FontPrimary, "Hola Flipper");

    view_dispatcher_add_view(app->view_dispatcher, ViewMain, widget_get_view(app->widget));
    view_dispatcher_set_event_callback_context(app->view_dispatcher, app);
    view_dispatcher_set_navigation_event_callback(app->view_dispatcher, nav_cb);
    view_dispatcher_attach_to_gui(app->view_dispatcher, gui, ViewDispatcherTypeFullscreen);
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewMain);

    view_dispatcher_run(app->view_dispatcher);

    view_dispatcher_remove_view(app->view_dispatcher, ViewMain);
    widget_free(app->widget);
    view_dispatcher_free(app->view_dispatcher);
    furi_record_close(RECORD_GUI);
    free(app);
    return 0;
}
```

Reglas clave: toda memoria `malloc` se libera; todo `furi_record_open` se cierra
con `furi_record_close`; el `entry_point` del `.fam` debe coincidir con el nombre
de la función; `requires=["gui"]` si usas GUI.

## APIs del firmware más usadas (C)

- **Records** (servicios compartidos): `furi_record_open(RECORD_GUI/RECORD_STORAGE/
  RECORD_NOTIFICATION/RECORD_DIALOGS/RECORD_GPIO…)`, `furi_record_close(...)`.
- **GUI**: `view_dispatcher_*`, módulos `submenu`, `widget`, `variable_item_list`,
  `text_input`, `byte_input`, `popup`, `loading`, `dialog_ex`.
- **Storage**: `storage_file_alloc`, `storage_file_open`, `storage_file_read/write`,
  `storage_file_close`; rutas en `APP_DATA_PATH("archivo")` o `EXT_PATH(...)`.
- **Notification**: `notification_message(notifications, &sequence_...)` para LED,
  vibración y sonido.
- **Periféricos**: `furi_hal_gpio_*`, `furi_hal_subghz_*`, `furi_hal_nfc_*`,
  `furi_hal_rfid_*`, `furi_hal_infrared_*`, `furi_hal_i2c_*`, `furi_hal_spi_*`,
  `furi_hal_uart_*` / `furi_hal_serial_*`.
- **Threads/sync**: `furi_thread_*`, `furi_mutex_*`, `furi_message_queue_*`,
  `furi_timer_*`, `furi_event_loop_*`.

Solo son usables los símbolos exportados en `targets/f7/api_symbols.csv`. Si una
función no está exportada, enlaza con `fap_libs=["..."]` o inclúyela como
`fap_private_libs`.

El **índice completo de la API exportada a los `.fap`** (firmas de ~2623
funciones, 567 variables y 335 cabeceras, versión de API 87.1) está en
`docs/API_INDEX.md`, generado desde `api_symbols.csv` del commit base. La IA debe
escribir C usando SOLO símbolos de ese índice e incluir la cabecera que declara
cada función; un símbolo que no esté en el índice no carga aunque exista en el
código del firmware.

## Compilar, probar y desplegar una herramienta

### Con el firmware completo (fbt)
1. Pon la app en `applications_user/<app>/`.
2. Añade su `appid` a `EXTRA_EXT_APPS` en `config/fbt_options_local.py` (o quita
   `SKIP_EXTERNAL`).
3. `./fbt fap_<appid>` compila solo esa FAP; `./fbt fap_dist` todas.
4. `./fbt launch APPSRC=applications_user/<app>` compila y la sube por USB.
5. Para incluirla en el `.tgz` instalable: entra en el `updater_package`
   (va dentro de `resources` → `SD:/apps/<cat>/`).

### Con el SDK aparte (ufbt) — recomendado para desarrollo rápido
```bash
pip install ufbt
cd applications_user/<app>
ufbt            # compila la .fap contra el SDK del firmware instalado
ufbt launch     # la sube y la ejecuta en el Flipper por USB
```
La `.fap` resultante se puede copiar a `SD:/apps/<fap_category>/`.

### Dónde acaba cada cosa
- `.fap` compilada: `build/f7-firmware-C/.extapps/<appid>.fap` y `dist/`.
- En la ROM/paquete: las FAP y asset packs van en `build/latest/resources/` →
  `resources.tgz` → `SD:/apps/...`. El `updater_package` las incluye.

## Compilar en la nube desde la app (build-fap.yml)

La app Android no compila C en el móvil: la IA genera el proyecto y la
**compilación corre en GitHub Actions** con ufbt, fijado al SDK publicado en el
Release unificado (`flipper-z-f7-sdk-*.zip`), de modo que la `.fap` coincide con
la API exacta del firmware instalado.

Flujo:
1. La IA escribe el proyecto en `user_faps/<nombre>/` (application.fam + fuentes)
   en una rama, vía la API de GitHub (PAT fine-grained: este repo,
   permisos `contents` + `actions`).
2. Dispara el workflow **`build-fap.yml`** por `workflow_dispatch`:
   `POST /repos/<owner>/<repo>/actions/workflows/build-fap.yml/dispatches`
   con `ref` (la rama) e `inputs` `{ project_path: "user_faps/<nombre>", ref, release_tag }`.
3. El workflow compila con ufbt (`ufbt update --hw-target=f7 --local=<sdk.zip>`,
   con el SDK bajado del Release) y sube el artifact **`user-fap-<appid>`**
   (dentro va `<appid>.fap`).
4. La app descarga el artifact y lo instala por BLE en `SD:/apps/<categoría>/`.

`workflow_dispatch` solo está disponible cuando `build-fap.yml` está en la rama
por defecto (main). Plantilla de partida: `user_faps/example_hello/`. Fallback
sin token: exportar el proyecto en un `.zip` y subirlo a mano. Es un workflow
APARTE del Release: un `.fap` roto nunca bloquea la compilación del firmware.

## Añadir una herramienta a ESTE firmware "Lean Audit"

1. Localiza el **appid** de la app (no el nombre de carpeta). Mapa de las que ya
   están incluidas en la sección siguiente.
2. Añádelo a `EXTRA_EXT_APPS` en `config/fbt_options_local.py`.
3. Commit + push → GitHub Actions recompila e incluye la FAP en el `.tgz`.
4. Para quitar una, bórrala de la lista.

## Mapa del set de auditoría (carpeta → appid → categoría)

Carpeta en `applications/external/` → `appid` que va en `EXTRA_EXT_APPS` → ruta SD:

| Carpeta | appid | Categoría |
|---|---|---|
| subghz_bruteforcer | subghz_bruteforcer | Sub-GHz |
| protoview | protoview | Sub-GHz |
| sub_analyzer | sub_analyzer | Sub-GHz |
| subghz_playlist | subghz_playlist | Sub-GHz |
| subghz_remote | subghz_remote | Sub-GHz |
| subghz_scheduler | subghz_scheduler | Sub-GHz |
| spectrum_analyzer | spectrum_analyzer | Sub-GHz |
| radio_scanner | radio_scanner | Sub-GHz |
| pocsag_pager | pocsag_pager | Sub-GHz |
| fmf_to_sub | fmf_to_sub | Sub-GHz |
| esubghz_chat | esubghz_chat | Sub-GHz |
| multi_fuzzer | fuzzer_rfid | RFID |
| t5577_multiwriter | t5577_multiwriter | RFID |
| t5577_raw_writer | t5577_writer | RFID |
| em4100_generator | em4100_generator | RFID |
| mfkey | mfkey | NFC |
| nfc_magic | nfc_magic | NFC |
| mfc_editor | mfc_editor | NFC |
| mifare_fuzzer | mifare_fuzzer | NFC |
| picopass | picopass | NFC |
| seader | seader | NFC |
| nfc_apdu_runner | nfc_apdu_runner | NFC |
| nfc_maker | nfc_maker | NFC |
| metroflip | metroflip | NFC |
| cross_remote / xremote | flipper_xremote | Infrared |
| ir_scope | ir_scope | Infrared |
| multi_fuzzer | fuzzer_ibtn | iButton |
| ibutton_converter | ibutton_converter | iButton |
| uart_terminal | uart_terminal | GPIO |
| i2ctools | i2ctools | GPIO/Debug |
| spi_mem_manager | spi_mem_manager | GPIO/Debug |
| signal_generator | signal_generator | GPIO |
| gpio_controller | gpio_controller | GPIO |
| mass_storage | mass_storage | USB |

Nota: `multi_fuzzer` aporta dos appids (`fuzzer_rfid` y `fuzzer_ibtn`); una misma
carpeta puede declarar varias `App(...)` y plugins.

## Versionado de API y compatibilidad

Las FAP no dependen de una versión exacta del firmware: su compatibilidad la
determina la **versión de API** (ver `./fbt get_apiversion` y
`targets/f7/api_symbols.csv`). Si el firmware base cambia la API, puede que haya
que recompilar la FAP. Momentum mantiene la API alineada con el canal `release`
de OFW.

## Convenciones y buenas prácticas

- Nombres de appid/carpetas en minúsculas y `_`.
- Iconos 10x10 1-bit; animaciones según `assets/ReadMe.md`.
- Libera toda la memoria y cierra todos los records.
- Tamaño de pila realista; perfila con `top`/`free`.
- No uses `lib/` para tu propio código (reservado a `fap_private_libs`).
- Trata señales/credenciales capturadas como datos sensibles; uso solo autorizado.

## Límites de alcance (este firmware)

Se centra en **periféricos de fábrica**. Quedan fuera por requerir hardware
externo: apps de ESP32/WiFi (Marauder, Evil Portal, deauth), NRF24, módulos de
sensores, GPS externo, etc. Añadirlas es técnicamente posible (mismo flujo) pero
sale del objetivo "sin hardware externo".
