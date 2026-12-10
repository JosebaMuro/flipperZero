# Guía de usuario de Flipper Remote

## 1. Instalar el APK

1. Copia `FlipperRemote-debug.apk` al móvil (cable USB, Drive, Telegram...).
2. Ábrelo desde el gestor de archivos. Android pedirá permitir "Instalar apps desconocidas" para esa app: actívalo solo para la instalación.
3. Con cable y depuración USB también sirve: `adb install -r FlipperRemote-debug.apk`.

Requisitos: Android 8 o superior con Bluetooth LE. Para la IA en el móvil, 6-8 GB de RAM.

## 2. Primera conexión

1. En el Flipper: Ajustes > Bluetooth > ON. Si estaba emparejado con la app oficial, puedes mantenerlo.
2. En la app pulsa **Conectar**, concede los permisos de Bluetooth y elige tu Flipper.
3. La primera vez el Flipper muestra un **PIN de 6 cifras**: escríbelo en el diálogo de Android.
4. Arriba verás `● Nombre del Flipper` en naranja: ya está conectado.

Si no aparece en la lista: acerca el móvil, sal de cualquier app del Flipper que use Bluetooth y vuelve a pulsar Conectar.

## 3. Remoto

- Ves la pantalla del Flipper en tiempo real.
- Toque corto = clic. Mantener = pulsación larga y, si sigues, repetición (igual que en el Flipper).
- **↩** es el botón Atrás. **Cerrar app abierta** sale de la app actual.

## 4. Apps

- Botones para las apps integradas (Sub-GHz, NFC, RFID, Infrarrojos, iButton, Bad KB...).
- **Cargar lista** muestra todas las `.fap` de la SD; toca una para abrirla y la app salta a Remoto.
- **Abrir por nombre o ruta** acepta el nombre del menú o una ruta `/ext/apps/.../x.fap`.

## 5. Firmware

1. **Consultar versión** muestra lo que tienes instalado.
2. Opción A: **Buscar última versión de Momentum** y después **Descargar e instalar la última**.
3. Opción B: **Instalar desde archivo .tgz** para un paquete que tengas en el móvil (por ejemplo tu firmware compilado: `dist/f7-C/flipper-z-f7-update-*.tgz`).
4. La app descomprime el paquete, lo sube a `/ext/update/`, el Flipper lo valida y se reinicia para instalarse. Por Bluetooth tarda 10-30 minutos: batería > 50 %, móvil cerca y la app abierta.

Si algo falla durante la subida, no pasa nada: el Flipper sigue con su firmware actual. Vuelve a intentarlo, o instala por USB con qFlipper o el actualizador web.

## 6. Estudio de herramientas

1. **Plantilla…** carga un ejemplo: menú, escáner RSSI, reproducir .sub, mando IR, BadUSB, GPIO o vacía.
2. Edita el código y el nombre (sin espacios).
3. **Validar** detecta errores típicos antes de subir.
4. **Probar en Flipper** lo sube a `/ext/apps/Scripts/.dev/`, lo ejecuta y te lleva a Remoto para usarlo.
5. **Añadir a la ROM** lo deja instalado en `/ext/apps/Scripts/` (lo verás en el JS Runner del Flipper) y lo marca para el pack.
6. **Exportar pack ROM (.zip)** genera un zip para el código fuente del firmware: descomprímelo en la raíz de Momentum y compila `fbt updater_package`; tus herramientas irán dentro del paquete de actualización.
7. **Guardar / Abrir… / Borrar** gestionan tus herramientas en el móvil.

### Buscar en la documentación

Escribe lo que necesitas ("leer RSSI", "menu submenu", "enviar infrarrojo") y la app muestra los fragmentos del dossier que mejor encajan. Funciona sin IA y sin internet.

### IA local (opcional)

1. **Configurar IA**: elige "En el móvil" u "Ollama en mi red local".
2. En el móvil: descarga un modelo `.task` (ver [IA_LOCAL.md](IA_LOCAL.md)) y pulsa **Cargar modelo .task**. Marca "admite visión" si es Gemma 3n.
3. Escribe qué quieres ("haz un menú para elegir entre 315, 433 y 868 MHz y mostrar el RSSI") y pulsa **Generar con IA**. El código aparece en el editor; revísalo, valida y prueba.
4. Con visión, marca "Adjuntar la pantalla actual del Flipper" para que la IA vea lo que muestra el Flipper (útil para corregir una interfaz).

## 7. Problemas frecuentes

| Problema | Solución |
|---|---|
| No aparece el Flipper | Bluetooth del Flipper en ON, móvil cerca, vuelve a escanear. |
| Pide PIN y falla | En Android: Ajustes > Bluetooth > olvidar el Flipper; en el Flipper: Ajustes > Bluetooth > Unpair. Repite. |
| "ERROR_APP_SYSTEM_LOCKED" | Hay otra app abierta en el Flipper: pulsa Cerrar app abierta. |
| El script no arranca | Valida; revisa la consola del JS Runner en Remoto. Evita `=>`, clases y variables externas en callbacks. |
| La IA tarda mucho | Normal en el móvil (1-3 min). Usa un modelo más pequeño u Ollama en el PC. |

## 8. Auditoría (demostrador de exposición)

Herramienta **defensiva**: sirve para ver qué datos de **tus** dispositivos y tu entorno quedan al alcance de un Flipper, y para que la IA te aconseje cómo protegerlos. Úsala solo con lo tuyo o con permiso expreso.

1. **Capturar**: abre en el Flipper la app de exposición del firmware (botón "Abrir demostrador"). Haz que lea tu entorno; deja sus informes en `/ext/apps_data/exposure_demo/`.
2. **Cargar informes del Flipper**: la app descarga por Bluetooth los informes y los lista con el número de hallazgos y cuántos son graves. Toca uno para ver el detalle.
3. **Informe de seguridad**: escribe qué quieres proteger (tarjetas, mando del garaje, llaves...) y pulsa **Generar informe de seguridad**. La IA local explica qué quedó expuesto, qué datos están en riesgo y qué hacer, ordenado por prioridad. Si no tienes IA configurada, verás igualmente el resumen de lo captado.

Nada sale del móvil ni del Flipper: la captura queda en tu SD y el análisis corre en local.

## 9. Herramientas en C (.fap)

Cuando JavaScript no basta (temporización fina, drivers, protocolos nuevos), la IA puede generar una **app en C (.fap)**. Como el móvil no puede compilar, la compilación se hace en **GitHub Actions** y la app instala el `.fap` resultante por Bluetooth.

1. **Token de GitHub** (una vez): en Estudio → *Token GitHub*. Crea en github.com → Settings → Developer settings → **Fine-grained token** con acceso al repo del firmware y permisos **Contents** y **Actions** (lectura/escritura). Pégalo en la app; se guarda solo en el móvil.
2. **Generar C con IA**: escribe qué debe hacer y pulsa *Generar C con IA*. Revisa el código.
3. **Compilar en GitHub**: la app sube el proyecto a una rama, lanza el build y espera (varios minutos). Si el build falla, verás el motivo.
4. **Instalar .fap**: se escribe en `/ext/apps/Tools/` del Flipper por Bluetooth. Ábrelo desde Apps → Tools.

Uso legal y autorizado. Para módulos del M5StickC (ESP32) el flujo equivalente llegará en una fase posterior.
