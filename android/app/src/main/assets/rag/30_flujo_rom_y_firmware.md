# Flujo: diseñar, probar y añadir herramientas a la ROM

## Flujo en la app Flipper Remote

1. Estudio > Plantilla: elige un punto de partida, o describe la herramienta a la IA local.
2. Validar: comprobación rápida (llaves, módulos conocidos, sintaxis que mJS no admite).
3. Probar en Flipper: sube el script a `/ext/apps/Scripts/.dev/<nombre>.js`, abre el JS Runner con esa ruta y cambia a la pestaña Remoto para ver la pantalla y pulsar botones.
4. Añadir a la ROM: copia el script a `/ext/apps/Scripts/<nombre>.js` (aparece en el JS Runner) y lo marca para el pack.
5. Exportar pack ROM (.zip): genera `applications/system/js_app/examples/apps/Scripts/<nombre>.js` para el código fuente del firmware.

## Incluir herramientas en el build del firmware Momentum

1. Descomprime el pack en la raíz del repositorio del firmware (Momentum-Firmware).
2. Los scripts quedan en `applications/system/js_app/examples/apps/Scripts/`, que el app `js_app` declara como `resources="examples"`: se empaquetan en `resources.tar` del paquete de actualización.
3. Compila: `./fbt updater_package` (Windows: `fbt.cmd updater_package`). Resultado: `dist/f7-C/f7-update-<versión>/` y un `.tgz`.
4. Instala el `.tgz` desde la app: Firmware > Instalar desde archivo .tgz.

## Herramientas nativas (.fap en C)

Para lo que JS no cubre (temporización precisa, drivers, protocolos nuevos) se escribe una app en C:

- Carpeta `applications_user/<appid>/` con `application.fam` y el código `.c`.
- `application.fam` mínimo:

```python
App(
    appid="mi_tool",
    name="Mi Tool",
    apptype=FlipperAppType.EXTERNAL,
    entry_point="mi_tool_app",
    fap_category="Tools",
    requires=["gui"],
    stack_size=2 * 1024,
)
```

- Compilar solo la app: `./fbt fap_mi_tool` o con el SDK ligero `ufbt` dentro de la carpeta de la app (`ufbt`, `ufbt launch`).
- Para integrarla en la ROM: dejarla en `applications_user/` y compilar `./fbt updater_package`; el .fap va a `/ext/apps/Tools/`. En el firmware Lean Audit, añade el appid a `EXTRA_EXT_APPS` en `config/fbt_options_local.py` (ver sección de apps en C).
- Compilar C no es posible dentro del móvil: hazlo en el PC (la IA del PC puede usar este mismo dossier).

## Rutas útiles en la SD

- `/ext/apps/<Categoría>/*.fap`: apps externas.
- `/ext/apps/Scripts`: scripts JS.
- `/ext/subghz`, `/ext/infrared`, `/ext/nfc`, `/ext/lfrfid`, `/ext/badusb`: archivos guardados de cada app.
- `/ext/update/<carpeta>/update.fuf`: paquete de actualización subido.
