/**
 * @file exposure_demo.c
 * @brief Exposure Demo — demostrador DEFENSIVO de exposicion de datos.
 *
 * Recorre el material que el usuario ya ha leido/guardado con las apps de
 * fabrica del Flipper (NFC, RFID 125k, Sub-GHz, IR, iButton) en su SD, clasifica
 * que tipo de dato expone cada uno y su severidad, y genera un informe JSON
 * estructurado en /ext/apps_data/exposure_demo/<timestamp>.json para que la IA
 * del APK lo analice y de consejos de proteccion.
 *
 * ENCUADRE: uso AUTORIZADO. Pensado para auditar el PROPIO material/entorno del
 * usuario (o un test con permiso), no para captar datos de terceros.
 */

#include <furi.h>
#include <furi_hal_rtc.h>
#include <strings.h>
#include <gui/gui.h>
#include <gui/view_dispatcher.h>
#include <gui/modules/submenu.h>
#include <gui/modules/widget.h>
#include <storage/storage.h>

#define TAG "ExposureDemo"
#define OUT_DIR "/ext/apps_data/exposure_demo"
#define READ_CHUNK 2048

typedef enum {
    ViewMenu,
    ViewResult,
} ViewId;

typedef enum {
    MenuScan,
    MenuAbout,
} MenuId;

typedef struct {
    ViewDispatcher* view_dispatcher;
    Submenu* submenu;
    Widget* widget;
    Storage* storage;
} App;

// Carpetas de fabrica donde las apps guardan material, con su canal del esquema.
typedef struct {
    const char* dir;
    const char* ext;
    const char* source; // enum del esquema
} ScanDir;

static const ScanDir kScanDirs[] = {
    {"/ext/nfc", ".nfc", "nfc"},
    {"/ext/lfrfid", ".rfid", "lfrfid"},
    {"/ext/subghz", ".sub", "subghz"},
    {"/ext/infrared", ".ir", "ir"},
    {"/ext/ibutton", ".ibtn", "ibutton"},
};

// Lee hasta READ_CHUNK bytes de un fichero en un FuriString.
static bool read_head(Storage* storage, const char* path, FuriString* out) {
    File* f = storage_file_alloc(storage);
    bool ok = false;
    furi_string_reset(out);
    if(storage_file_open(f, path, FSAM_READ, FSOM_OPEN_EXISTING)) {
        uint8_t buf[256];
        size_t total = 0;
        size_t r;
        while(total < READ_CHUNK && (r = storage_file_read(f, buf, sizeof(buf))) > 0) {
            for(size_t i = 0; i < r; i++) furi_string_push_back(out, (char)buf[i]);
            total += r;
        }
        ok = true;
    }
    storage_file_close(f);
    storage_file_free(f);
    return ok;
}

// Extrae el valor de una linea "Clave: valor" del contenido del fichero.
static void extract(const FuriString* content, const char* key, FuriString* value) {
    furi_string_reset(value);
    FuriString* needle = furi_string_alloc_printf("%s: ", key);
    size_t pos = furi_string_search_str(content, furi_string_get_cstr(needle), 0);
    if(pos != FURI_STRING_FAILURE) {
        size_t start = pos + furi_string_size(needle);
        size_t n = furi_string_size(content);
        for(size_t i = start; i < n; i++) {
            char c = furi_string_get_char(content, i);
            if(c == '\n' || c == '\r') break;
            furi_string_push_back(value, c);
        }
    }
    furi_string_free(needle);
}

// Escapa comillas/backslash para JSON.
static void json_escape(const FuriString* in, FuriString* out) {
    furi_string_reset(out);
    size_t n = furi_string_size(in);
    for(size_t i = 0; i < n; i++) {
        char c = furi_string_get_char(in, i);
        if(c == '"' || c == '\\') {
            furi_string_push_back(out, '\\');
            furi_string_push_back(out, c);
        } else if(c == '\n' || c == '\r' || c == '\t') {
            furi_string_push_back(out, ' ');
        } else {
            furi_string_push_back(out, c);
        }
    }
}

// Clasifica un fichero y escribe su objeto JSON "finding" en 'out'.
// Devuelve una severidad: 0 low, 1 med, 2 high (para el resumen).
static int classify(
    Storage* storage,
    const ScanDir* sd,
    const char* fullpath,
    FuriString* out) {
    FuriString* content = furi_string_alloc();
    read_head(storage, fullpath, content);

    FuriString* data_type = furi_string_alloc();
    FuriString* detail = furi_string_alloc();
    FuriString* reveals = furi_string_alloc();
    FuriString* categories = furi_string_alloc();
    FuriString* attacks = furi_string_alloc();
    int severity = 1; // med por defecto
    bool clonable = false;

    FuriString* v1 = furi_string_alloc();
    FuriString* v2 = furi_string_alloc();

    if(strcmp(sd->source, "nfc") == 0) {
        extract(content, "Device type", v1);
        extract(content, "UID", v2);
        furi_string_printf(data_type, "Etiqueta NFC %s", furi_string_get_cstr(v1));
        furi_string_printf(
            detail,
            "Device type: %s; UID: %s",
            furi_string_get_cstr(v1),
            furi_string_get_cstr(v2));
        furi_string_set(reveals, "Identificador unico de la tarjeta y su tecnologia; puede permitir clonado del UID.");
        furi_string_set(categories, "\"identifier\",\"access_credential\"");
        furi_string_set(attacks, "\"Clonado del UID a tarjeta magic\"");
        clonable = true;
        severity = (furi_string_search_str(content, "Mifare Classic", 0) != FURI_STRING_FAILURE ||
                    furi_string_search_str(content, "MIFARE Classic", 0) != FURI_STRING_FAILURE)
                       ? 2
                       : 1;
        if(severity == 2)
            furi_string_cat_str(attacks, ",\"Volcado de sectores con mfkey si el lector revela nonces\"");
    } else if(strcmp(sd->source, "lfrfid") == 0) {
        extract(content, "Key type", v1);
        furi_string_printf(data_type, "RFID 125kHz %s", furi_string_get_cstr(v1));
        furi_string_printf(detail, "Protocolo: %s", furi_string_get_cstr(v1));
        furi_string_set(reveals, "ID de la tarjeta de proximidad 125kHz; se clona facilmente a un T5577.");
        furi_string_set(categories, "\"identifier\",\"access_credential\"");
        furi_string_set(attacks, "\"Clonado a T5577\"");
        clonable = true;
        severity = 2;
    } else if(strcmp(sd->source, "subghz") == 0) {
        extract(content, "Protocol", v1);
        extract(content, "Frequency", v2);
        furi_string_printf(
            data_type,
            "Senal Sub-GHz %s @ %s",
            furi_string_get_cstr(v1),
            furi_string_get_cstr(v2));
        furi_string_printf(
            detail,
            "Protocol: %s; Frequency: %s",
            furi_string_get_cstr(v1),
            furi_string_get_cstr(v2));
        furi_string_set(reveals, "Mando/telemando capturado; si es de codigo fijo permite replay.");
        furi_string_set(categories, "\"identifier\",\"telemetry\"");
        furi_string_set(attacks, "\"Replay de la senal capturada\"");
        bool fixed = furi_string_search_str(content, "KeeLoq", 0) == FURI_STRING_FAILURE;
        severity = fixed ? 2 : 1;
        clonable = fixed;
    } else if(strcmp(sd->source, "ir") == 0) {
        furi_string_set(data_type, "Mando por infrarrojos");
        furi_string_set(detail, "Comandos IR aprendidos guardados.");
        furi_string_set(reveals, "Control de un aparato por IR; reproducible con el propio Flipper.");
        furi_string_set(categories, "\"telemetry\"");
        furi_string_set(attacks, "\"Reenvio de los comandos IR\"");
        severity = 0;
    } else if(strcmp(sd->source, "ibutton") == 0) {
        extract(content, "Key type", v1);
        furi_string_printf(data_type, "Llave iButton %s", furi_string_get_cstr(v1));
        furi_string_printf(detail, "Key type: %s", furi_string_get_cstr(v1));
        furi_string_set(reveals, "Llave de contacto Dallas/Cyfral/Metakom; se clona con facilidad.");
        furi_string_set(categories, "\"identifier\",\"access_credential\"");
        furi_string_set(attacks, "\"Clonado de la llave iButton\"");
        clonable = true;
        severity = 2;
    }

    const char* sev_str = severity == 2 ? "high" : (severity == 1 ? "med" : "low");

    FuriString* e_dt = furi_string_alloc();
    FuriString* e_detail = furi_string_alloc();
    json_escape(data_type, e_dt);
    json_escape(detail, e_detail);

    furi_string_cat_printf(
        out,
        "    {\n"
        "      \"source\": \"%s\",\n"
        "      \"data_type\": \"%s\",\n"
        "      \"severity\": \"%s\",\n"
        "      \"detail\": \"%s\",\n"
        "      \"raw_ref\": \"%s\",\n"
        "      \"capture\": \"saved_dump\",\n"
        "      \"reveals\": \"%s\",\n"
        "      \"data_categories\": [%s],\n"
        "      \"clonable\": %s,\n"
        "      \"attack_examples\": [%s]\n"
        "    }",
        sd->source,
        furi_string_get_cstr(e_dt),
        sev_str,
        furi_string_get_cstr(e_detail),
        fullpath,
        furi_string_get_cstr(reveals),
        furi_string_get_cstr(categories),
        clonable ? "true" : "false",
        furi_string_get_cstr(attacks));

    furi_string_free(e_dt);
    furi_string_free(e_detail);
    furi_string_free(v1);
    furi_string_free(v2);
    furi_string_free(content);
    furi_string_free(data_type);
    furi_string_free(detail);
    furi_string_free(reveals);
    furi_string_free(categories);
    furi_string_free(attacks);
    return severity;
}

// Recorre las carpetas, construye el JSON y lo guarda. Devuelve nº de findings.
static int run_scan(App* app, FuriString* out_path, int* max_sev) {
    Storage* storage = app->storage;
    FuriString* findings = furi_string_alloc();
    int count = 0;
    *max_sev = -1;

    char name[128];
    FileInfo info;
    for(size_t d = 0; d < COUNT_OF(kScanDirs); d++) {
        const ScanDir* sd = &kScanDirs[d];
        File* dir = storage_file_alloc(storage);
        if(storage_dir_open(dir, sd->dir)) {
            while(storage_dir_read(dir, &info, name, sizeof(name))) {
                if(info.flags & FSF_DIRECTORY) continue;
                size_t len = strlen(name);
                size_t elen = strlen(sd->ext);
                if(len <= elen || strcasecmp(name + len - elen, sd->ext) != 0) continue;

                FuriString* full = furi_string_alloc_printf("%s/%s", sd->dir, name);
                if(count > 0) furi_string_cat_str(findings, ",\n");
                int sev = classify(storage, sd, furi_string_get_cstr(full), findings);
                if(sev > *max_sev) *max_sev = sev;
                count++;
                furi_string_free(full);
            }
        }
        storage_dir_close(dir);
        storage_file_free(dir);
    }

    // Timestamp ISO-8601
    DateTime dt;
    furi_hal_rtc_get_datetime(&dt);
    char ts[32];
    snprintf(
        ts,
        sizeof(ts),
        "%04u-%02u-%02uT%02u:%02u:%02uZ",
        dt.year,
        dt.month,
        dt.day,
        dt.hour,
        dt.minute,
        dt.second);

    const char* max_sev_str =
        *max_sev == 2 ? "high" : (*max_sev == 1 ? "med" : (*max_sev == 0 ? "low" : "none"));

    FuriString* json = furi_string_alloc();
    furi_string_printf(
        json,
        "{\n"
        "  \"version\": 1,\n"
        "  \"device\": \"Flipper Zero\",\n"
        "  \"firmware\": \"Momentum Lean Audit v0.1.0\",\n"
        "  \"captured_at\": \"%s\",\n"
        "  \"scope_ack\": \"self_audit_or_authorized_test\",\n"
        "  \"summary\": \"%d elementos; max severidad: %s\",\n"
        "  \"findings\": [\n%s\n  ]\n"
        "}\n",
        ts,
        count,
        max_sev_str,
        furi_string_get_cstr(findings));

    // Asegura carpeta de salida y escribe
    storage_common_mkdir(storage, "/ext/apps_data");
    storage_common_mkdir(storage, OUT_DIR);
    char fname[64];
    snprintf(
        fname,
        sizeof(fname),
        "%04u%02u%02u_%02u%02u%02u.json",
        dt.year,
        dt.month,
        dt.day,
        dt.hour,
        dt.minute,
        dt.second);
    furi_string_printf(out_path, "%s/%s", OUT_DIR, fname);

    File* f = storage_file_alloc(storage);
    if(storage_file_open(f, furi_string_get_cstr(out_path), FSAM_WRITE, FSOM_CREATE_ALWAYS)) {
        storage_file_write(f, furi_string_get_cstr(json), furi_string_size(json));
    }
    storage_file_close(f);
    storage_file_free(f);

    furi_string_free(json);
    furi_string_free(findings);
    return count;
}

static void show_result(App* app, int count, const char* path, int max_sev) {
    widget_reset(app->widget);
    const char* sev_str =
        max_sev == 2 ? "ALTA" : (max_sev == 1 ? "MEDIA" : (max_sev == 0 ? "BAJA" : "-"));
    FuriString* txt = furi_string_alloc();
    if(count > 0) {
        furi_string_printf(
            txt,
            "%d elementos auditados\nSeveridad max: %s\n\nInforme guardado en:\n%s\n\nPasalo al APK para el analisis.",
            count,
            sev_str,
            path);
    } else {
        furi_string_set(
            txt,
            "No se encontro material guardado en /ext/nfc, /ext/lfrfid, /ext/subghz, /ext/infrared ni /ext/ibutton.\n\nLee primero tus tarjetas/llaves con las apps de fabrica y vuelve.");
    }
    widget_add_text_scroll_element(
        app->widget, 0, 0, 128, 64, furi_string_get_cstr(txt));
    furi_string_free(txt);
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewResult);
}

static void submenu_cb(void* context, uint32_t index) {
    App* app = context;
    if(index == MenuScan) {
        FuriString* path = furi_string_alloc();
        int max_sev = -1;
        int count = run_scan(app, path, &max_sev);
        show_result(app, count, furi_string_get_cstr(path), max_sev);
        furi_string_free(path);
    } else if(index == MenuAbout) {
        widget_reset(app->widget);
        widget_add_text_scroll_element(
            app->widget,
            0,
            0,
            128,
            64,
            "Exposure Demo\n\nAuditoria DEFENSIVA de tu propio material. Inventaria que exponen tus lecturas guardadas y genera un informe para la IA del APK.\n\nUso autorizado: solo material propio o con permiso.");
        view_dispatcher_switch_to_view(app->view_dispatcher, ViewResult);
    }
}

static uint32_t result_back_cb(void* context) {
    UNUSED(context);
    return ViewMenu;
}

static uint32_t menu_exit_cb(void* context) {
    UNUSED(context);
    return VIEW_NONE;
}

int32_t exposure_demo_app(void* p) {
    UNUSED(p);
    App* app = malloc(sizeof(App));

    app->storage = furi_record_open(RECORD_STORAGE);
    Gui* gui = furi_record_open(RECORD_GUI);

    app->view_dispatcher = view_dispatcher_alloc();
    app->submenu = submenu_alloc();
    app->widget = widget_alloc();

    submenu_add_item(app->submenu, "Escanear mi material", MenuScan, submenu_cb, app);
    submenu_add_item(app->submenu, "Acerca de (uso autorizado)", MenuAbout, submenu_cb, app);

    view_dispatcher_add_view(app->view_dispatcher, ViewMenu, submenu_get_view(app->submenu));
    view_dispatcher_add_view(app->view_dispatcher, ViewResult, widget_get_view(app->widget));

    view_set_previous_callback(submenu_get_view(app->submenu), menu_exit_cb);
    view_set_previous_callback(widget_get_view(app->widget), result_back_cb);

    view_dispatcher_attach_to_gui(app->view_dispatcher, gui, ViewDispatcherTypeFullscreen);
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewMenu);
    view_dispatcher_run(app->view_dispatcher);

    view_dispatcher_remove_view(app->view_dispatcher, ViewMenu);
    view_dispatcher_remove_view(app->view_dispatcher, ViewResult);
    submenu_free(app->submenu);
    widget_free(app->widget);
    view_dispatcher_free(app->view_dispatcher);
    furi_record_close(RECORD_GUI);
    furi_record_close(RECORD_STORAGE);
    free(app);
    return 0;
}
