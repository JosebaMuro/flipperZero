# user_faps/ — tools .fap generadas por la IA de la app

Carpeta donde la app Android deja los proyectos de tools que genera su IA para
compilarlos en GitHub Actions (el móvil no compila C). Cada tool es una
subcarpeta con su `application.fam` y sus fuentes `.c`.

## Flujo de compilación

1. La IA genera el proyecto y la app lo escribe en `user_faps/<nombre>/`
   (p. ej. vía la API de GitHub con un PAT fine-grained: solo este repo,
   permisos `contents` + `actions`).
2. La app dispara el workflow **`build-fap.yml`** (`workflow_dispatch`) con el
   input `project_path = user_faps/<nombre>` (y opcionalmente `ref` = la rama,
   y `release_tag` = el Release del que tomar el SDK; vacío = el último).
3. El workflow compila con **ufbt**, fijando el SDK al publicado en el Release
   unificado (`flipper-z-f7-sdk-*.zip`), así el `.fap` coincide con la API
   exacta del firmware instalado.
4. El `.fap` sale como artifact **`user-fap-<appid>`**. La app lo descarga y lo
   instala por BLE en `/ext/apps/<categoría>/`.

Fallback sin token: la app exporta el proyecto en un `.zip` y el usuario lo
sube a mano / lo dispara desde la pestaña Actions.

## Contrato para la IA al escribir la tool

- Llama SOLO a funciones de [`docs/API_INDEX.md`](../docs/API_INDEX.md) (API
  pública exportada a los `.fap`, versión 87.1). Un símbolo que no esté ahí no
  carga aunque exista en las cabeceras.
- `application.fam` mínimo:

  ```python
  App(
      appid="mi_tool",            # [A-Za-z0-9_]
      name="Mi Tool",
      apptype=FlipperAppType.EXTERNAL,
      entry_point="mi_tool_app",  # int32_t mi_tool_app(void*)
      stack_size=2 * 1024,
      fap_category="Tools",
      fap_description="...",
  )
  ```

- Usa `example_hello/` como plantilla de partida (ViewPort + Gui + cola de
  eventos de entrada). Compila en limpio y es el smoke test del workflow.

## Encuadre

Las tools son para **auditar material y equipos propios o con autorización
explícita**, nunca terceros sin consentimiento.
