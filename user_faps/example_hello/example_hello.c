// Plantilla minima de tool .fap para el Flipper Zero.
//
// Objetivo: servir de ejemplo a la IA de la app (estructura de una app
// externa) y de smoke test del workflow build-fap.yml. Usa SOLO APIs
// exportadas a los .fap (ver docs/API_INDEX.md): ViewPort + Gui + cola de
// eventos de entrada. Dibuja un texto y sale al pulsar Back.

#include <furi.h>
#include <gui/gui.h>
#include <input/input.h>

typedef struct {
    FuriMessageQueue* input_queue;
} ExampleHello;

static void example_hello_draw_callback(Canvas* canvas, void* ctx) {
    UNUSED(ctx);
    canvas_clear(canvas);
    canvas_set_font(canvas, FontPrimary);
    canvas_draw_str(canvas, 2, 12, "Example Hello");
    canvas_set_font(canvas, FontSecondary);
    canvas_draw_str(canvas, 2, 30, "Plantilla .fap de auditoria");
    canvas_draw_str(canvas, 2, 44, "Pulsa Back para salir");
}

static void example_hello_input_callback(InputEvent* input_event, void* ctx) {
    furi_assert(ctx);
    ExampleHello* app = ctx;
    furi_message_queue_put(app->input_queue, input_event, FuriWaitForever);
}

int32_t example_hello_app(void* p) {
    UNUSED(p);

    ExampleHello* app = malloc(sizeof(ExampleHello));
    app->input_queue = furi_message_queue_alloc(8, sizeof(InputEvent));

    ViewPort* view_port = view_port_alloc();
    view_port_draw_callback_set(view_port, example_hello_draw_callback, app);
    view_port_input_callback_set(view_port, example_hello_input_callback, app);

    Gui* gui = furi_record_open(RECORD_GUI);
    gui_add_view_port(gui, view_port, GuiLayerFullscreen);

    InputEvent event;
    bool running = true;
    while(running) {
        if(furi_message_queue_get(app->input_queue, &event, FuriWaitForever) == FuriStatusOk) {
            if(event.type == InputTypeShort && event.key == InputKeyBack) {
                running = false;
            }
        }
    }

    gui_remove_view_port(gui, view_port);
    furi_record_close(RECORD_GUI);
    view_port_free(view_port);
    furi_message_queue_free(app->input_queue);
    free(app);

    return 0;
}
