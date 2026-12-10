# Reglas para escribir herramientas JS en Momentum

Dossier para IA local. Lee estas reglas antes de generar o modificar una herramienta.

## Qué es una herramienta JS

Una herramienta es un archivo `.js` que ejecuta el JS Runner del firmware Momentum (motor mJS, un subconjunto pequeño de JavaScript). No hace falta compilar: se copia a la SD y se ejecuta. Carpeta estándar: `/ext/apps/Scripts`. La app Flipper Remote usa `/ext/apps/Scripts/.dev` para las pruebas.

El JS Runner recibe la ruta del script como argumento. Por RPC: `app_start_request(name = ruta de js_app.fap o "JS Runner", args = "/ext/apps/Scripts/x.js")`.

## Sintaxis permitida en mJS

- Declara variables con `let`. Funciones con `function nombre(a, b) { ... }` o `function (a) { ... }`.
- NO hay funciones flecha (`=>`), clases, `async/await`, `import/export`, plantillas con comillas invertidas, desestructuración ni operador spread.
- Concatena cadenas con `+`. Convierte números con `n.toString()` y cadenas con `parseInt(texto, 10)`.
- Bucles `for`, `while`, `if/else`, objetos `{}` y arrays `[]` (con `length` y `push`).
- Las funciones NO capturan variables externas (no hay closures). Pasa el estado como argumentos extra de `eventLoop.subscribe(contract, callback, arg1, arg2...)`; el callback los recibe tras `(subscription, item, ...)`.
- `print(...)` escribe en la consola del JS Runner. `delay(ms)` espera. `die("mensaje")` aborta.
- `require("modulo")` carga un módulo. Comprueba compatibilidad con `doesSdkSupport(["feature"])` o `checkSdkCompatibility(major, minor)`.

## Estructura recomendada de una herramienta con interfaz

1. `require` de `event_loop`, `gui` y las vistas (`gui/submenu`, `gui/dialog`, `gui/text_box`, `gui/widget`...).
2. Crea las vistas con `factory.makeWith({props}, [hijos])` y guárdalas en un objeto `views`.
3. Suscríbete a los contratos de entrada: `views.menu.chosen`, `views.dialog.input`, `gui.viewDispatcher.navigation` (botón Atrás), `eventLoop.timer("periodic", ms)`.
4. `gui.viewDispatcher.switchTo(vista)` para mostrar.
5. `eventLoop.run()` al final. `eventLoop.stop()` desde un callback para salir.
6. Después de `run()`, libera hardware: `subghz.end()`, `badusb.quit()`, etc.

## Errores frecuentes

- Olvidar `eventLoop.run()`: la herramienta termina al instante.
- Usar variables de fuera dentro de un callback: valen `undefined`. Pásalas como argumentos extra.
- No gestionar `gui.viewDispatcher.navigation`: el botón Atrás no hace nada y no se puede salir.
- No llamar a `subghz.setup()` antes de usar la radio, o no llamar a `subghz.end()` al salir.
- Cadenas con tildes o eñes: la fuente del Flipper solo muestra ASCII; usa texto sin acentos en pantalla.
- Pantalla 128x64: textos cortos, cabeceras de menos de 20 caracteres.

## Uso legal

Solo pruebas sobre equipos propios o con autorización por escrito. Transmitir en Sub-GHz debe respetar las bandas y potencias legales de tu región. BadUSB solo en equipos propios.
