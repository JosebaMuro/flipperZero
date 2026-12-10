/**
 * @file exposure_demo.c
 * @brief Exposure Demo — demostrador DEFENSIVO de exposicion de datos.
 *
 * Dos modos, ambos escriben a un informe JSON por sesion en
 * /ext/apps_data/exposure_demo/<timestamp>.json para que la IA del APK lo
 * analice y de consejos de proteccion:
 *   1) Inventario de material ya guardado en la SD (NFC/RFID125/SubGHz/IR/iButton).
 *   2) Captura EN VIVO de una llave iButton con el lector de fabrica.
 *
 * ENCUADRE: uso AUTORIZADO. Para auditar el PROPIO material/entorno del usuario
 * (o un test con permiso), no para captar datos de terceros.
 */

#include <furi.h>
#include <furi_hal_rtc.h>
#include <strings.h>
#include <gui/gui.h>
#include <gui/view_dispatcher.h>
#include <gui/modules/submenu.h>
#include <gui/modules/widget.h>
#include <gui/modules/popup.h>
#include <storage/storage.h>
#include <ibutton/ibutton_worker.h>
#include <ibutton/ibutton_key.h>
#include <ibutton/ibutton_protocols.h>
#include <lfrfid/lfrfid_worker.h>
#include <lfrfid/protocols/lfrfid_protocols.h>
#include <nfc/nfc.h>
#include <nfc/nfc_scanner.h>
#include <nfc/nfc_device.h>
#include <toolbox/protocols/protocol_dict.h>
#include <string.h>

#define TAG "ExposureDemo"
#define OUT_DIR "/ext/apps_data/exposure_demo"
#define READ_CHUNK 2048

typedef enum {
    ViewMenu,
    ViewResult,
    ViewCapture,
} ViewId;

typedef enum {
    MenuScan,
    MenuIButton,
    MenuRfid,
    MenuNfc,
    MenuAbout,
} MenuId;

typedef enum {
    EventIButtonRead = 1,
    EventRfidRead = 2,
    EventNfcRead = 3,
} CustomEvent;

#define NFC_MAX_PROTOCOLS 8

typedef struct {
    ViewDispatcher* view_dispatcher;
    Submenu* submenu;
    Widget* widget;
    Popup* popup;
    Storage* storage;

    iButtonProtocols* protocols;
    iButtonWorker* ibtn_worker;
    iButtonKey* ibtn_key;

    ProtocolDict* rfid_dict;
    LFRFIDWorker* rfid_worker;
    ProtocolId rfid_proto;

    Nfc* nfc;
    NfcScanner* nfc_scanner;
    NfcProtocol nfc_protocols[NFC_MAX_PROTOCOLS];
    size_t nfc_protocol_num;
    volatile bool nfc_signaled;

    ViewId current_view;
    char session_fname[32];
    char session_ts[32];
    FuriString* findings; // objetos JSON unidos por ",\n"
    int count;
    int max_sev; // -1 none, 0 low, 1 med, 2 high
} App;

typedef struct {
    const char* dir;
    const char* ext;
    const char* source;
} ScanDir;

static const ScanDir kScanDirs[] = {
    {"/ext/nfc", ".nfc", "nfc"},
    {"/ext/lfrfid", ".rfid", "lfrfid"},
    {"/ext/subghz", ".sub", "subghz"},
    {"/ext/infrared", ".ir", "ir"},
    {"/ext/ibutton", ".ibtn", "ibutton"},
};

/* ------------------------------ util ------------------------------ */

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

static const char* sev_name(int sev) {
    return sev == 2 ? "high" : (sev == 1 ? "med" : (sev == 0 ? "low" : "none"));
}

/* --------------------- construccion del informe --------------------- */

// Escribe el JSON completo de la sesion (regenerado en cada guardado).
static void write_report(App* app) {
    DateTime dt;
    furi_hal_rtc_get_datetime(&dt);
    char now[32];
    snprintf(
        now,
        sizeof(now),
        "%04u-%02u-%02uT%02u:%02u:%02uZ",
        dt.year,
        dt.month,
        dt.day,
        dt.hour,
        dt.minute,
        dt.second);

    FuriString* json = furi_string_alloc();
    furi_string_printf(
        json,
        "{\n"
        "  \"version\": 1,\n"
        "  \"device\": \"Flipper Zero\",\n"
        "  \"firmware\": \"Momentum Lean Audit\",\n"
        "  \"captured_at\": \"%s\",\n"
        "  \"scope_ack\": \"self_audit_or_authorized_test\",\n"
        "  \"summary\": \"%d elementos; max severidad: %s\",\n"
        "  \"findings\": [\n%s\n  ]\n"
        "}\n",
        now,
        app->count,
        sev_name(app->max_sev),
        furi_string_get_cstr(app->findings));

    storage_common_mkdir(app->storage, "/ext/apps_data");
    storage_common_mkdir(app->storage, OUT_DIR);

    FuriString* path = furi_string_alloc_printf("%s/%s", OUT_DIR, app->session_fname);
    File* f = storage_file_alloc(app->storage);
    if(storage_file_open(f, furi_string_get_cstr(path), FSAM_WRITE, FSOM_CREATE_ALWAYS)) {
        storage_file_write(f, furi_string_get_cstr(json), furi_string_size(json));
    }
    storage_file_close(f);
    storage_file_free(f);
    furi_string_free(path);
    furi_string_free(json);
}

// Anade un objeto finding ya formateado y reescribe el informe.
static void add_finding(App* app, const FuriString* obj, int sev) {
    if(app->count > 0) furi_string_cat_str(app->findings, ",\n");
    furi_string_cat(app->findings, obj);
    app->count++;
    if(sev > app->max_sev) app->max_sev = sev;
    write_report(app);
}

/* --------------------- inventario de dumps --------------------- */

static int classify(App* app, const ScanDir* sd, const char* fullpath, FuriString* out) {
    Storage* storage = app->storage;
    FuriString* content = furi_string_alloc();
    read_head(storage, fullpath, content);

    FuriString* data_type = furi_string_alloc();
    FuriString* detail = furi_string_alloc();
    FuriString* reveals = furi_string_alloc();
    FuriString* categories = furi_string_alloc();
    FuriString* attacks = furi_string_alloc();
    FuriString* v1 = furi_string_alloc();
    FuriString* v2 = furi_string_alloc();
    int severity = 1;
    bool clonable = false;

    if(strcmp(sd->source, "nfc") == 0) {
        extract(content, "Device type", v1);
        extract(content, "UID", v2);
        furi_string_printf(data_type, "Etiqueta NFC %s", furi_string_get_cstr(v1));
        furi_string_printf(
            detail, "Device type: %s; UID: %s", furi_string_get_cstr(v1), furi_string_get_cstr(v2));
        furi_string_set(
            reveals, "Identificador unico de la tarjeta y su tecnologia; puede permitir clonado del UID.");
        furi_string_set(categories, "\"identifier\",\"access_credential\"");
        furi_string_set(attacks, "\"Clonado del UID a tarjeta magic\"");
        clonable = true;
        severity = (furi_string_search_str(content, "ifare Classic", 0) != FURI_STRING_FAILURE) ? 2 : 1;
    } else if(strcmp(sd->source, "lfrfid") == 0) {
        extract(content, "Key type", v1);
        furi_string_printf(data_type, "RFID 125kHz %s", furi_string_get_cstr(v1));
        furi_string_printf(detail, "Protocolo: %s", furi_string_get_cstr(v1));
        furi_string_set(reveals, "ID de tarjeta de proximidad 125kHz; se clona facilmente a un T5577.");
        furi_string_set(categories, "\"identifier\",\"access_credential\"");
        furi_string_set(attacks, "\"Clonado a T5577\"");
        clonable = true;
        severity = 2;
    } else if(strcmp(sd->source, "subghz") == 0) {
        extract(content, "Protocol", v1);
        extract(content, "Frequency", v2);
        furi_string_printf(
            data_type, "Senal Sub-GHz %s @ %s", furi_string_get_cstr(v1), furi_string_get_cstr(v2));
        furi_string_printf(
            detail, "Protocol: %s; Frequency: %s", furi_string_get_cstr(v1), furi_string_get_cstr(v2));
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

    FuriString* e_dt = furi_string_alloc();
    FuriString* e_detail = furi_string_alloc();
    json_escape(data_type, e_dt);
    json_escape(detail, e_detail);

    furi_string_printf(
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
        sev_name(severity),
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

static int run_inventory(App* app) {
    int added = 0;
    char name[128];
    FileInfo info;
    FuriString* obj = furi_string_alloc();
    for(size_t d = 0; d < COUNT_OF(kScanDirs); d++) {
        const ScanDir* sd = &kScanDirs[d];
        File* dir = storage_file_alloc(app->storage);
        if(storage_dir_open(dir, sd->dir)) {
            while(storage_dir_read(dir, &info, name, sizeof(name))) {
                if(info.flags & FSF_DIRECTORY) continue;
                size_t len = strlen(name);
                size_t elen = strlen(sd->ext);
                if(len <= elen || strcasecmp(name + len - elen, sd->ext) != 0) continue;
                FuriString* full = furi_string_alloc_printf("%s/%s", sd->dir, name);
                int sev = classify(app, sd, furi_string_get_cstr(full), obj);
                add_finding(app, obj, sev);
                added++;
                furi_string_free(full);
            }
        }
        storage_dir_close(dir);
        storage_file_free(dir);
    }
    furi_string_free(obj);
    return added;
}

/* --------------------- vistas --------------------- */

static void show_text(App* app, const char* text) {
    widget_reset(app->widget);
    widget_add_text_scroll_element(app->widget, 0, 0, 128, 64, text);
    app->current_view = ViewResult;
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewResult);
}

static void show_result_counts(App* app) {
    FuriString* txt = furi_string_alloc();
    furi_string_printf(
        txt,
        "Sesion: %d elementos\nSeveridad max: %s\n\nInforme:\n%s/%s\n\nPasalo al APK para el analisis.",
        app->count,
        app->max_sev == 2 ? "ALTA" : (app->max_sev == 1 ? "MEDIA" : (app->max_sev == 0 ? "BAJA" : "-")),
        OUT_DIR,
        app->session_fname);
    show_text(app, furi_string_get_cstr(txt));
    furi_string_free(txt);
}

/* --------------------- captura iButton en vivo --------------------- */

static void ibtn_read_cb(void* context) {
    App* app = context;
    view_dispatcher_send_custom_event(app->view_dispatcher, EventIButtonRead);
}

static void start_ibutton_capture(App* app) {
    popup_reset(app->popup);
    popup_set_header(app->popup, "Lectura iButton", 64, 10, AlignCenter, AlignTop);
    popup_set_text(
        app->popup, "Acerca TU llave\na los pines (uso\nautorizado)", 64, 30, AlignCenter, AlignTop);
    app->current_view = ViewCapture;
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewCapture);

    ibutton_key_reset(app->ibtn_key);
    ibutton_worker_read_set_callback(app->ibtn_worker, ibtn_read_cb, app);
    ibutton_worker_read_start(app->ibtn_worker, app->ibtn_key);
}

static void finish_ibutton_capture(App* app) {
    ibutton_worker_stop(app->ibtn_worker);
}

static void handle_ibutton_read(App* app) {
    finish_ibutton_capture(app);
    if(!ibutton_protocols_is_valid(app->protocols, app->ibtn_key)) {
        show_text(app, "No se pudo leer una llave valida.\n\nPulsa atras y reintenta.");
        return;
    }
    iButtonProtocolId pid = ibutton_key_get_protocol_id(app->ibtn_key);
    FuriString* brief = furi_string_alloc();
    ibutton_protocols_render_brief_data(app->protocols, app->ibtn_key, brief);

    FuriString* data_type = furi_string_alloc_printf(
        "Llave iButton %s %s",
        ibutton_protocols_get_manufacturer(app->protocols, pid),
        ibutton_protocols_get_name(app->protocols, pid));
    FuriString* detail = furi_string_alloc_printf(
        "%s %s; %s",
        ibutton_protocols_get_manufacturer(app->protocols, pid),
        ibutton_protocols_get_name(app->protocols, pid),
        furi_string_get_cstr(brief));

    FuriString* e_dt = furi_string_alloc();
    FuriString* e_detail = furi_string_alloc();
    json_escape(data_type, e_dt);
    json_escape(detail, e_detail);

    FuriString* obj = furi_string_alloc();
    furi_string_printf(
        obj,
        "    {\n"
        "      \"source\": \"ibutton\",\n"
        "      \"data_type\": \"%s\",\n"
        "      \"severity\": \"high\",\n"
        "      \"detail\": \"%s\",\n"
        "      \"raw_ref\": null,\n"
        "      \"capture\": \"live_read\",\n"
        "      \"reveals\": \"Llave de contacto leida en vivo; se clona a una llave en blanco con facilidad.\",\n"
        "      \"data_categories\": [\"identifier\",\"access_credential\"],\n"
        "      \"clonable\": true,\n"
        "      \"attack_examples\": [\"Clonado de la llave iButton a un blank\"]\n"
        "    }",
        furi_string_get_cstr(e_dt),
        furi_string_get_cstr(e_detail));
    add_finding(app, obj, 2);

    FuriString* msg = furi_string_alloc_printf(
        "Leida: %s %s\n%s\n\nAnadida al informe (severidad ALTA).\nPulsa atras.",
        ibutton_protocols_get_manufacturer(app->protocols, pid),
        ibutton_protocols_get_name(app->protocols, pid),
        furi_string_get_cstr(brief));
    show_text(app, furi_string_get_cstr(msg));

    furi_string_free(msg);
    furi_string_free(obj);
    furi_string_free(e_dt);
    furi_string_free(e_detail);
    furi_string_free(data_type);
    furi_string_free(detail);
    furi_string_free(brief);
}

/* --------------------- captura RFID 125kHz en vivo --------------------- */

static void rfid_read_cb(LFRFIDWorkerReadResult result, ProtocolId protocol, void* context) {
    App* app = context;
    if(result == LFRFIDWorkerReadDone) {
        app->rfid_proto = protocol;
        view_dispatcher_send_custom_event(app->view_dispatcher, EventRfidRead);
    }
}

static void start_rfid_capture(App* app) {
    popup_reset(app->popup);
    popup_set_header(app->popup, "Lectura RFID 125kHz", 64, 10, AlignCenter, AlignTop);
    popup_set_text(
        app->popup, "Acerca TU tarjeta\nde proximidad\n(uso autorizado)", 64, 30, AlignCenter, AlignTop);
    app->current_view = ViewCapture;
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewCapture);

    app->rfid_proto = PROTOCOL_NO;
    lfrfid_worker_read_start(app->rfid_worker, LFRFIDWorkerReadTypeAuto, rfid_read_cb, app);
}

static void finish_rfid_capture(App* app) {
    lfrfid_worker_stop(app->rfid_worker);
}

static void handle_rfid_read(App* app) {
    finish_rfid_capture(app);
    if(app->rfid_proto == PROTOCOL_NO) {
        show_text(app, "No se pudo leer una tarjeta valida.\n\nPulsa atras y reintenta.");
        return;
    }
    const char* name = protocol_dict_get_name(app->rfid_dict, app->rfid_proto);
    FuriString* brief = furi_string_alloc();
    protocol_dict_render_brief_data(app->rfid_dict, brief, app->rfid_proto);

    FuriString* data_type = furi_string_alloc_printf("RFID 125kHz %s", name);
    FuriString* detail = furi_string_alloc_printf("%s; %s", name, furi_string_get_cstr(brief));
    FuriString* e_dt = furi_string_alloc();
    FuriString* e_detail = furi_string_alloc();
    json_escape(data_type, e_dt);
    json_escape(detail, e_detail);

    FuriString* obj = furi_string_alloc();
    furi_string_printf(
        obj,
        "    {\n"
        "      \"source\": \"lfrfid\",\n"
        "      \"data_type\": \"%s\",\n"
        "      \"severity\": \"high\",\n"
        "      \"detail\": \"%s\",\n"
        "      \"raw_ref\": null,\n"
        "      \"capture\": \"live_read\",\n"
        "      \"reveals\": \"Tarjeta de proximidad 125kHz leida en vivo; se clona a un T5577 con facilidad.\",\n"
        "      \"data_categories\": [\"identifier\",\"access_credential\"],\n"
        "      \"clonable\": true,\n"
        "      \"attack_examples\": [\"Clonado a T5577\"]\n"
        "    }",
        furi_string_get_cstr(e_dt),
        furi_string_get_cstr(e_detail));
    add_finding(app, obj, 2);

    FuriString* msg = furi_string_alloc_printf(
        "Leida: %s\n%s\n\nAnadida al informe (severidad ALTA).\nPulsa atras.",
        name,
        furi_string_get_cstr(brief));
    show_text(app, furi_string_get_cstr(msg));

    furi_string_free(msg);
    furi_string_free(obj);
    furi_string_free(e_dt);
    furi_string_free(e_detail);
    furi_string_free(data_type);
    furi_string_free(detail);
    furi_string_free(brief);
}

/* --------------------- captura NFC en vivo --------------------- */

// Corre en el hilo del escaner NFC: copia los protocolos detectados y avisa
// una sola vez al bucle principal (los nombres se resuelven alli).
static void nfc_scan_cb(NfcScannerEvent event, void* context) {
    App* app = context;
    if(event.type != NfcScannerEventTypeDetected) return;
    if(app->nfc_signaled) return;

    size_t n = event.data.protocol_num;
    if(n > NFC_MAX_PROTOCOLS) n = NFC_MAX_PROTOCOLS;
    for(size_t i = 0; i < n; i++) {
        app->nfc_protocols[i] = event.data.protocols[i];
    }
    app->nfc_protocol_num = n;
    app->nfc_signaled = true;
    view_dispatcher_send_custom_event(app->view_dispatcher, EventNfcRead);
}

static void start_nfc_capture(App* app) {
    popup_reset(app->popup);
    popup_set_header(app->popup, "Lectura NFC 13.56MHz", 64, 10, AlignCenter, AlignTop);
    popup_set_text(
        app->popup, "Acerca TU tarjeta\nNFC al lomo\n(uso autorizado)", 64, 30, AlignCenter, AlignTop);
    app->current_view = ViewCapture;
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewCapture);

    app->nfc_protocol_num = 0;
    app->nfc_signaled = false;
    app->nfc_scanner = nfc_scanner_alloc(app->nfc);
    nfc_scanner_start(app->nfc_scanner, nfc_scan_cb, app);
}

static void finish_nfc_capture(App* app) {
    if(app->nfc_scanner) {
        nfc_scanner_stop(app->nfc_scanner);
        nfc_scanner_free(app->nfc_scanner);
        app->nfc_scanner = NULL;
    }
}

static void handle_nfc_read(App* app) {
    finish_nfc_capture(app);
    if(app->nfc_protocol_num == 0) {
        show_text(app, "No se detecto ninguna tarjeta NFC.\n\nPulsa atras y reintenta.");
        return;
    }

    // Lista de tecnologias detectadas y severidad segun el tipo.
    FuriString* techs = furi_string_alloc();
    int severity = 1; // media por defecto
    for(size_t i = 0; i < app->nfc_protocol_num; i++) {
        const char* pname = nfc_device_get_protocol_name(app->nfc_protocols[i]);
        if(i > 0) furi_string_cat_str(techs, ", ");
        furi_string_cat_str(techs, pname ? pname : "desconocido");
        if(pname && (strstr(pname, "Classic") || strstr(pname, "EMV") || strstr(pname, "Bank"))) {
            severity = 2; // alta: clonable/con datos sensibles
        }
    }

    const char* reveals =
        (severity == 2) ?
            "Tarjeta NFC con tecnologia sensible (p.ej. acceso tipo Mifare Classic o tarjeta de pago). Expone UID y tipo; segun la tecnologia permite clonado o lectura de datos." :
            "Tarjeta NFC detectada. Expone su UID y tecnologia; segun el tipo puede permitir clonado del UID.";
    const char* categories =
        (severity == 2) ? "\"identifier\",\"access_credential\",\"payment\"" :
                          "\"identifier\",\"access_credential\"";

    FuriString* data_type = furi_string_alloc_printf("Tarjeta NFC %s", furi_string_get_cstr(techs));
    FuriString* detail =
        furi_string_alloc_printf("Tecnologias detectadas: %s", furi_string_get_cstr(techs));
    FuriString* e_dt = furi_string_alloc();
    FuriString* e_detail = furi_string_alloc();
    json_escape(data_type, e_dt);
    json_escape(detail, e_detail);

    FuriString* obj = furi_string_alloc();
    furi_string_printf(
        obj,
        "    {\n"
        "      \"source\": \"nfc\",\n"
        "      \"data_type\": \"%s\",\n"
        "      \"severity\": \"%s\",\n"
        "      \"detail\": \"%s\",\n"
        "      \"raw_ref\": null,\n"
        "      \"capture\": \"live_read\",\n"
        "      \"reveals\": \"%s\",\n"
        "      \"data_categories\": [%s],\n"
        "      \"clonable\": %s,\n"
        "      \"attack_examples\": [\"Clonado del UID a tarjeta magic\"]\n"
        "    }",
        furi_string_get_cstr(e_dt),
        sev_name(severity),
        furi_string_get_cstr(e_detail),
        reveals,
        categories,
        severity == 2 ? "true" : "false");
    add_finding(app, obj, severity);

    FuriString* msg = furi_string_alloc_printf(
        "Detectada: %s\n\nAnadida al informe (severidad %s).\nPulsa atras.",
        furi_string_get_cstr(techs),
        severity == 2 ? "ALTA" : "MEDIA");
    show_text(app, furi_string_get_cstr(msg));

    furi_string_free(msg);
    furi_string_free(obj);
    furi_string_free(e_dt);
    furi_string_free(e_detail);
    furi_string_free(data_type);
    furi_string_free(detail);
    furi_string_free(techs);
}

/* --------------------- callbacks --------------------- */

static void submenu_cb(void* context, uint32_t index) {
    App* app = context;
    if(index == MenuScan) {
        int n = run_inventory(app);
        if(n == 0 && app->count == 0) {
            show_text(
                app,
                "No hay material guardado en /ext/nfc, /ext/lfrfid, /ext/subghz, /ext/infrared ni /ext/ibutton.\n\nLee primero tus tarjetas/llaves con las apps de fabrica, o usa la lectura en vivo.");
        } else {
            show_result_counts(app);
        }
    } else if(index == MenuIButton) {
        start_ibutton_capture(app);
    } else if(index == MenuRfid) {
        start_rfid_capture(app);
    } else if(index == MenuNfc) {
        start_nfc_capture(app);
    } else if(index == MenuAbout) {
        show_text(
            app,
            "Exposure Demo\n\nAuditoria DEFENSIVA de tu propia exposicion. Inventaria lo guardado y lee en vivo (iButton, RFID 125kHz y NFC), y genera un informe para la IA del APK.\n\nUso autorizado: solo material propio o con permiso.");
    }
}

static bool custom_event_cb(void* context, uint32_t event) {
    App* app = context;
    if(event == EventIButtonRead) {
        handle_ibutton_read(app);
        return true;
    } else if(event == EventRfidRead) {
        handle_rfid_read(app);
        return true;
    } else if(event == EventNfcRead) {
        handle_nfc_read(app);
        return true;
    }
    return false;
}

static bool navigation_cb(void* context) {
    App* app = context;
    if(app->current_view == ViewMenu) {
        return false; // salir de la app
    }
    if(app->current_view == ViewCapture) {
        finish_ibutton_capture(app);
        finish_rfid_capture(app);
        finish_nfc_capture(app);
    }
    app->current_view = ViewMenu;
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewMenu);
    return true;
}

/* --------------------- entry point --------------------- */

int32_t exposure_demo_app(void* p) {
    UNUSED(p);
    App* app = malloc(sizeof(App));

    app->storage = furi_record_open(RECORD_STORAGE);
    Gui* gui = furi_record_open(RECORD_GUI);

    app->findings = furi_string_alloc();
    app->count = 0;
    app->max_sev = -1;
    app->current_view = ViewMenu;

    DateTime dt;
    furi_hal_rtc_get_datetime(&dt);
    snprintf(
        app->session_fname,
        sizeof(app->session_fname),
        "%04u%02u%02u_%02u%02u%02u.json",
        dt.year,
        dt.month,
        dt.day,
        dt.hour,
        dt.minute,
        dt.second);

    app->protocols = ibutton_protocols_alloc();
    app->ibtn_worker = ibutton_worker_alloc(app->protocols);
    app->ibtn_key = ibutton_key_alloc(ibutton_protocols_get_max_data_size(app->protocols));
    ibutton_worker_start_thread(app->ibtn_worker);

    app->rfid_dict = protocol_dict_alloc(lfrfid_protocols, LFRFIDProtocolMax);
    app->rfid_worker = lfrfid_worker_alloc(app->rfid_dict);
    app->rfid_proto = PROTOCOL_NO;
    lfrfid_worker_start_thread(app->rfid_worker);

    app->nfc = nfc_alloc();
    app->nfc_scanner = NULL;
    app->nfc_protocol_num = 0;
    app->nfc_signaled = false;

    app->view_dispatcher = view_dispatcher_alloc();
    app->submenu = submenu_alloc();
    app->widget = widget_alloc();
    app->popup = popup_alloc();

    submenu_add_item(app->submenu, "Escanear mi material", MenuScan, submenu_cb, app);
    submenu_add_item(app->submenu, "Leer llave iButton (vivo)", MenuIButton, submenu_cb, app);
    submenu_add_item(app->submenu, "Leer RFID 125kHz (vivo)", MenuRfid, submenu_cb, app);
    submenu_add_item(app->submenu, "Leer NFC 13.56MHz (vivo)", MenuNfc, submenu_cb, app);
    submenu_add_item(app->submenu, "Acerca de (uso autorizado)", MenuAbout, submenu_cb, app);

    view_dispatcher_add_view(app->view_dispatcher, ViewMenu, submenu_get_view(app->submenu));
    view_dispatcher_add_view(app->view_dispatcher, ViewResult, widget_get_view(app->widget));
    view_dispatcher_add_view(app->view_dispatcher, ViewCapture, popup_get_view(app->popup));

    view_dispatcher_set_event_callback_context(app->view_dispatcher, app);
    view_dispatcher_set_custom_event_callback(app->view_dispatcher, custom_event_cb);
    view_dispatcher_set_navigation_event_callback(app->view_dispatcher, navigation_cb);

    view_dispatcher_attach_to_gui(app->view_dispatcher, gui, ViewDispatcherTypeFullscreen);
    view_dispatcher_switch_to_view(app->view_dispatcher, ViewMenu);
    view_dispatcher_run(app->view_dispatcher);

    finish_ibutton_capture(app);
    finish_rfid_capture(app);
    finish_nfc_capture(app);
    nfc_free(app->nfc);
    ibutton_worker_stop_thread(app->ibtn_worker);
    ibutton_worker_free(app->ibtn_worker);
    ibutton_key_free(app->ibtn_key);
    ibutton_protocols_free(app->protocols);
    lfrfid_worker_stop_thread(app->rfid_worker);
    lfrfid_worker_free(app->rfid_worker);
    protocol_dict_free(app->rfid_dict);

    view_dispatcher_remove_view(app->view_dispatcher, ViewMenu);
    view_dispatcher_remove_view(app->view_dispatcher, ViewResult);
    view_dispatcher_remove_view(app->view_dispatcher, ViewCapture);
    submenu_free(app->submenu);
    widget_free(app->widget);
    popup_free(app->popup);
    view_dispatcher_free(app->view_dispatcher);

    furi_record_close(RECORD_GUI);
    furi_record_close(RECORD_STORAGE);
    furi_string_free(app->findings);
    free(app);
    return 0;
}
