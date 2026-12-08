# IA local: qué modelo usar y por qué

## Resumen

| Pieza | Qué hace | Coste | Dónde |
|---|---|---|---|
| Búsqueda BM25 | Encuentra en el dossier la API y ejemplos relevantes | Unos KB de RAM, milisegundos | Siempre, en la app |
| Modelo pequeño de texto (Gemma 3 1B, int4) | Genera y modifica scripts | ~0,6 GB de disco, ~1-1,5 GB de RAM | En el móvil |
| Modelo con visión (Gemma 3n E2B) | Igual que el anterior y además "ve" la pantalla del Flipper | ~3 GB de disco, 3-4 GB de RAM | En el móvil (gama media-alta) |
| Ollama en el PC (qwen2.5-coder 3B/7B; gemma3 4B o qwen2.5vl para visión) | Generación más fiable | Lo pone el PC | En tu red local |

## Por qué no basta con un modelo de embeddings

Un modelo de embeddings convierte texto en vectores para **buscar**; no razona ni escribe código. Para la búsqueda, el dossier es pequeño y muy técnico (nombres de funciones exactos), así que BM25 da resultados igual de buenos sin cargar ningún modelo. Por eso la app no usa embeddings: ahorra memoria y batería. La parte que razona y escribe necesita un modelo generativo, aunque sea pequeño.

## Por qué JavaScript y no .fap en C

Un `.fap` se compila con un toolchain ARM (gcc + SDK de Flipper) que no corre de forma práctica en un móvil, y los modelos de 1-3 B parámetros fallan a menudo con C embebido. JavaScript para el JS Runner de Momentum no se compila, tiene una API pequeña y bien documentada (va entera en el dossier) y un modelo pequeño acierta mucho más. Para herramientas en C, usa el PC con `ufbt` y el mismo dossier.

## Cómo conseguir el modelo para el móvil

1. En Hugging Face busca la organización **litert-community** (o Google) y descarga la variante **.task** de *Gemma 3 1B IT int4* (solo texto) o *Gemma 3n E2B IT int4* (texto + visión). Algunos modelos piden aceptar la licencia de Gemma con tu cuenta.
2. Copia el `.task` al móvil y en la app: Estudio > Cargar modelo .task.
3. En Configurar IA marca "admite visión" solo con Gemma 3n.

Si la app da error al cargar el modelo, prueba la otra variante: la versión de la librería de MediaPipe y el formato del modelo deben coincidir.

## Ollama en tu red (alternativa ligera para el móvil)

1. En el PC: instala Ollama y ejecuta `ollama pull qwen2.5-coder:3b` (o `gemma3:4b` para visión).
2. Arranca el servidor accesible en la red: variable `OLLAMA_HOST=0.0.0.0` y reinicia Ollama.
3. En la app: Configurar IA > Ollama, URL `http://IP-del-PC:11434` y el nombre del modelo.

Todo queda dentro de tu red; nada sale a internet.
