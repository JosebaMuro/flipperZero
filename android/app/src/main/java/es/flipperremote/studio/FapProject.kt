package es.flipperremote.studio

/**
 * Construye un proyecto .fap mínimo para compilar con ufbt: application.fam + un .c.
 * La IA rellena el cuerpo en C; aquí se arma la estructura y el manifiesto.
 */
object FapProject {

    /** Plantilla C de una app "Hello world" con GUI, como punto de partida y ejemplo para la IA. */
    val cTemplate = """
        #include <furi.h>
        #include <gui/gui.h>
        #include <input/input.h>

        typedef struct {
            FuriMessageQueue* input_queue;
            ViewPort* view_port;
            Gui* gui;
        } App;

        static void draw_callback(Canvas* canvas, void* ctx) {
            UNUSED(ctx);
            canvas_clear(canvas);
            canvas_set_font(canvas, FontPrimary);
            canvas_draw_str(canvas, 2, 12, "Mi herramienta");
            canvas_set_font(canvas, FontSecondary);
            canvas_draw_str(canvas, 2, 30, "Pulsa Atras para salir");
        }

        static void input_callback(InputEvent* event, void* ctx) {
            App* app = ctx;
            furi_message_queue_put(app->input_queue, event, FuriWaitForever);
        }

        int32_t mi_tool_app(void* p) {
            UNUSED(p);
            App* app = malloc(sizeof(App));
            app->input_queue = furi_message_queue_alloc(8, sizeof(InputEvent));
            app->view_port = view_port_alloc();
            view_port_draw_callback_set(app->view_port, draw_callback, app);
            view_port_input_callback_set(app->view_port, input_callback, app);
            app->gui = furi_record_open(RECORD_GUI);
            gui_add_view_port(app->gui, app->view_port, GuiLayerFullscreen);

            InputEvent event;
            bool running = true;
            while(running) {
                if(furi_message_queue_get(app->input_queue, &event, FuriWaitForever) == FuriStatusOk) {
                    if(event.type == InputTypeShort && event.key == InputKeyBack) {
                        running = false;
                    }
                }
            }

            gui_remove_view_port(app->gui, app->view_port);
            furi_record_close(RECORD_GUI);
            view_port_free(app->view_port);
            furi_message_queue_free(app->input_queue);
            free(app);
            return 0;
        }
    """.trimIndent()

    /** Identificador C válido a partir del nombre del tool. */
    fun appId(name: String): String {
        val id = name.lowercase().replace(Regex("[^a-z0-9_]"), "_").trim('_')
        return if (id.isEmpty() || id[0].isDigit()) "tool_$id" else id
    }

    fun manifest(name: String, category: String = "Tools"): String {
        val id = appId(name)
        val label = name.replace("\"", "'")
        return """
            App(
                appid="$id",
                name="$label",
                apptype=FlipperAppType.EXTERNAL,
                entry_point="${id}_app",
                stack_size=2 * 1024,
                fap_category="$category",
                fap_description="Generado con Flipper Remote",
            )
        """.trimIndent() + "\n"
    }

    /** Ficheros del proyecto, listos para subir a user_faps/<name>/. */
    fun files(name: String, cCode: String): List<Pair<String, ByteArray>> {
        val id = appId(name)
        return listOf(
            "application.fam" to manifest(name).toByteArray(),
            "$id.c" to cCode.toByteArray(),
        )
    }

    /** Asegura que el entry_point del .c coincide con <appid>_app. */
    fun ensureEntryPoint(name: String, code: String): String {
        val id = appId(name)
        // Si la IA usó otro nombre de entry_point típico, lo renombramos al que espera el manifiesto.
        return code.replace(Regex("int32_t\\s+\\w+_app\\s*\\("), "int32_t ${id}_app(")
    }
}
