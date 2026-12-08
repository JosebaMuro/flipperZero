# Documento técnico de Flipper Remote

## Objetivos de diseño

- **Ligera**: sin AndroidX ni Compose; vistas nativas creadas en código. Dependencias: coroutines, protobuf-javalite y MediaPipe tasks-genai (esta última solo se carga si se usa la IA en el móvil).
- **Una conexión**: la conexión BLE vive en `Hub` (la clase `Application`), no en la pantalla, para que no se corte al girar o cambiar de pestaña.
- **Sin nube**: el único acceso a internet es la descarga opcional del firmware desde GitHub. La IA corre en el móvil o en tu red local.

## Estructura

```
app/src/main/java/
├── com/flipperdevices/protobuf/...   Código generado (protoc 35.1, java lite) de flipperzero-protobuf
└── es/flipperremote/
    ├── Hub.kt                 Application: FlipperBle + RpcClient + FlipperApi y registro
    ├── MainActivity.kt        UI: Remoto, Apps, Firmware, Estudio, Info
    ├── ble/FlipperBle.kt      GATT: emparejado, MTU, indicaciones, control de flujo, cola de escritura
    ├── rpc/RpcClient.kt       Marco varint + PB.Main, emparejado por command_id, has_next
    ├── rpc/FlipperApi.kt      Operaciones: info, storage, apps, pantalla, botones, actualización
    ├── fw/FirmwareUpdater.kt  Lector tar.gz, subida a /ext/update, update_request, reinicio
    ├── ui/ScreenView.kt       Decodificación 128x64 1 bpp y dibujo sin suavizado
    ├── studio/Templates.kt    Plantillas JS + linter para mJS
    ├── studio/Rag.kt          BM25 sobre assets/rag (fragmentos por "## ")
    ├── studio/Tools.kt        Almacén de herramientas, pack ROM (.zip), ejecución con JS Runner
    ├── ai/LocalAi.kt          Interfaz AiBackend, Ollama, ajustes y construcción del prompt
    └── ai/OnDeviceAi.kt       MediaPipe LLM Inference (texto y visión)
app/src/main/assets/rag/       Dossier RAG (también útil para una IA en el PC)
```

## BLE

1. Si el dispositivo no está emparejado: `createBond()` y espera a `BOND_BONDED` (el usuario escribe el PIN del Flipper).
2. `connectGatt(TRANSPORT_LE)` → `requestMtu(512)` → prioridad alta → `discoverServices()`.
3. Activa indicaciones en TX y notificaciones en control de flujo; lee el crédito inicial.
4. Escritor: una corrutina saca bloques de un canal (capacidad 8, aporta contrapresión) y los trocea a `min(MTU-3, crédito)`. Cada notificación de control de flujo restablece el crédito.

Todas las operaciones GATT pasan por `gattOp`, que las serializa con un `Mutex` y espera su callback (Android solo admite una operación GATT a la vez). En API 33+ se usan las variantes nuevas de `writeCharacteristic`/`writeDescriptor`/`onCharacteristicChanged`; en versiones anteriores, las deprecadas.

## RPC

- Envío: `Main.writeDelimitedTo()`.
- Recepción: buffer acumulado; se extraen mensajes cuando la longitud varint y el cuerpo están completos.
- `call(parts)` asigna un `command_id`, envía cada parte con `has_next` salvo la última y espera la respuesta final. Error si `command_status != OK` (`RpcException`).
- Los `gui_screen_frame` se enrutan a `onScreenFrame` sin pasar por las peticiones pendientes.

## Actualización de firmware

1. Paquete: `.tgz` generado por `fbt updater_package` (Momentum publica `flipper-z-f7-update-<ver>.tgz`).
2. Se descomprime en memoria (GZIP + tar ustar, nombres largos GNU y PAX), se rechazan rutas con `..`.
3. La carpeta que contiene `update.fuf` se sube completa a `/ext/update/<carpeta>/` en trozos de 512 bytes.
4. `system_update_request(update_manifest)` debe devolver `OK`; luego `system_reboot_request(UPDATE)`.
5. El Flipper instala desde la SD: radio, firmware y recursos (`resources.tar`).

La última release se consulta en `api.github.com/repos/Next-Flip/Momentum-Firmware/releases/latest` (primer asset `.tgz` que contenga "update").

## Estudio de herramientas

- Las herramientas son scripts JS para el JS Runner de Momentum (`js_app`). En Momentum el runner es un `.fap`: la app lo busca en `/ext/apps/*/js_app.fap` y, si no lo encuentra, usa el nombre "JS Runner" (firmware oficial).
- Prueba: `/ext/apps/Scripts/.dev/<nombre>.js`. ROM: `/ext/apps/Scripts/<nombre>.js`.
- Pack ROM: zip con `applications/system/js_app/examples/apps/Scripts/<nombre>.js`, ruta que el build empaqueta en `resources.tar`.
- Linter: balance de llaves y cadenas, módulos conocidos y sintaxis no soportada por mJS (`=>`, `class`, comillas invertidas, async/import).

## IA

- Prompt = reglas de mJS + 4 fragmentos BM25 (búsqueda con la petición y el inicio del código actual) + código actual + petición. Se pide la respuesta en un bloque ```js y se extrae.
- En el móvil: `LlmInference` (máx. 2048 tokens) y una `LlmInferenceSession` por petición (top-k 40, temperatura 0,3). Con visión: `GraphOptions.setEnableVisionModality(true)` y `addImage()` con la última captura del Flipper.
- El modelo `.task` se copia a `files/models/model.task` (la API necesita una ruta de archivo).
- Ollama: `POST /api/generate` con `stream=false` e `images` en base64.

## Ampliar la app

- Nuevo comando RPC: añade un método en `FlipperApi` con el builder correspondiente de `Flipper.Main`.
- Nueva plantilla: añade un `Template` en `Templates.kt` y regenera `assets/rag/20_ejemplos.md`.
- Nueva documentación para el RAG: añade un `.md` a `assets/rag/` con secciones `## `.
- Regenerar protobuf: `protoc -I flipperzero-protobuf --java_out=lite:app/src/main/java *.proto` y alinea la versión de `protobuf-javalite`.

## Limitaciones conocidas

- La subida por BLE es lenta (~5-15 KB/s según el móvil). Por USB sería más rápida; no está implementado en esta versión.
- El JS Runner muestra los errores en su consola del Flipper; la app no los recibe por RPC.
- Las versiones de MediaPipe y el formato de los modelos cambian a menudo: si un `.task` no carga, prueba otra variante o usa Ollama.
