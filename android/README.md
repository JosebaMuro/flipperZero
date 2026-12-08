# Flipper Remote

App Android ligera (sin AndroidX, ~unos MB) para controlar un Flipper Zero con firmware Momentum por Bluetooth LE:

- **Remoto**: pantalla del Flipper en vivo y cruceta con pulsación corta, larga y repetición.
- **Apps**: abrir apps integradas o cualquier `.fap` de la SD.
- **Firmware**: actualizar a la última Momentum o instalar tu propio `.tgz` (por ejemplo el build del firmware eficiente).
- **Estudio**: diseñar herramientas en JavaScript, probarlas en el Flipper, añadirlas a la ROM y exportarlas al build del firmware. Búsqueda en el dossier sin IA (BM25) e IA local opcional (en el móvil con MediaPipe, o Ollama en tu red).

Uso legal y autorizado únicamente.

## Compilar

- Windows: `powershell -ExecutionPolicy Bypass -File build.ps1` (descarga JDK 17 y el SDK mínimo si faltan). Resultado: `FlipperRemote-debug.apk`.
- Linux/macOS: `./build.sh` (JDK 17+).
- Android Studio: abrir la carpeta y ejecutar `app`.

## Documentación

- [Guía de usuario](docs/GUIA_USUARIO.md)
- [Documento técnico](docs/TECNICO.md)
- [IA local: modelos y compromisos](docs/IA_LOCAL.md)
- Dossier RAG: `app/src/main/assets/rag/` (JS/mJS, API, ejemplos, flujo ROM, BLE/RPC y apps en C del firmware). Va dentro del APK y sirve también para una IA en el PC.
- Firmware: [guía](docs/FIRMWARE_GUIA_USUARIO.md) y [técnico](docs/FIRMWARE_TECNICO.md) (repo JosebaMuro/flipperZero).
