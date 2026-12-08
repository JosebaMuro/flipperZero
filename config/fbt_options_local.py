# ============================================================================
#  Momentum "Lean Audit" - configuracion de build eficiente
#  Firmware optimizado para tamano + set de herramientas de auditoria basado
#  UNICAMENTE en los perifericos de fabrica del Flipper Zero (sin hardware
#  externo: nada de ESP32/WiFi, NRF24, modulos de sensores, etc.).
#
#  Uso previsto: pentesting AUTORIZADO de sistemas automatizados.
# ============================================================================

# --- Firmware binario: optimizar para tamano, sin simbolos de debug ---------
COMPACT = 1
DEBUG = 0

# Stack BLE "light": mas pequeno, deja mas flash libre para la app principal.
COPRO_STACK_BIN = "stm32wb5x_BLE_Stack_light_fw.bin"
COPRO_STACK_TYPE = "ble_light"

# --- Apps externas (.fap en la SD) ------------------------------------------
# Partimos de CERO (no construir las ~245 apps de serie) y anadimos solo el
# set de auditoria. Asi la distribucion es ligera y enfocada.
SKIP_EXTERNAL = True

EXTRA_EXT_APPS = [
    # --- Sub-GHz (CC1101 300-928 MHz) --------------------------------------
    "subghz_bruteforcer",     # Fuerza bruta de mandos / garajes (de-bruijn)
    "protoview",              # Analisis/decodificacion de protocolos en vivo
    "sub_analyzer",           # Analizador de senales Sub-GHz
    "subghz_playlist",        # Reproducir secuencias de capturas .sub
    "subghz_remote",      # Mando universal multi-boton
    "subghz_scheduler",       # Envio programado de senales
    "spectrum_analyzer",      # Analizador de espectro (barrido de banda)
    "radio_scanner",          # Escaner de frecuencias activas
    "pocsag_pager",           # Decodificar buscapersonas POCSAG
    "fmf_to_sub",             # Convertir .fmf a .sub
    "esubghz_chat",           # Chat cifrado Sub-GHz (pruebas de enlace)

    # --- RFID 125 kHz (LF) --------------------------------------------------
    "fuzzer_rfid",            # Fuzzing de tarjetas LF (EM/HID/Indala...)
    "t5577_multiwriter",      # Clonado/escritura T5577 por lotes
    "t5577_writer",           # Escritura T5577 en crudo
    "em4100_generator",       # Generar IDs EM4100 secuenciales

    # --- NFC 13.56 MHz (HF) -------------------------------------------------
    "mfkey",                  # Recuperar claves MIFARE Classic (nested/darkside)
    "nfc_magic",              # Escritura en tarjetas "magic" (Gen1a/Gen2/Gen4)
    "mfc_editor",             # Editar volcados MIFARE Classic
    "mifare_fuzzer",          # Emular/fuzzear UID y sectores
    "picopass",               # HID iCLASS / Picopass
    "seader",                 # SAM / iCLASS SE via lector
    "nfc_apdu_runner",        # Enviar secuencias APDU a tarjetas
    "nfc_maker",              # Crear etiquetas NDEF (URL, WiFi, etc.)
    "metroflip",              # Lectura de tarjetas de transporte

    # --- Infrarrojos --------------------------------------------------------
    "flipper_xremote",        # Mando IR avanzado y aprendizaje
    "ir_scope",               # Osciloscopio / captura de tramas IR

    # --- iButton / 1-Wire ---------------------------------------------------
    "fuzzer_ibtn",            # Fuzzing de llaves iButton (Dallas/Cyfral/Metakom)
    "ibutton_converter",      # Conversion entre formatos iButton

    # --- GPIO / UART / SPI / I2C (bus hacking con pines de fabrica) ---------
    "uart_terminal",          # Terminal serie UART (consolas de debug)
    "i2ctools",               # Escaneo y sondeo de buses I2C
    "spi_mem_manager",        # Volcar/escribir memorias SPI (25xx flash)
    "signal_generator",       # Generador de senales en GPIO
    "gpio_controller",        # Control manual de pines GPIO

    # --- USB ----------------------------------------------------------------
    "mass_storage",           # Emular almacenamiento USB

    # --- Demostrador de exposicion (DEFENSIVO, en applications_user) ---------
    "exposure_demo",          # Audita que exponen tus dumps/lecturas -> JSON para la IA del APK
    # (BadUSB/BadKB, HID y U2F ya vienen integrados en el firmware base; el
    #  demostrador trae payloads BadUSB de ejemplo y scripts JS en sus resources)

    # ====================================================================
    #  AMPLIACION DEL SET DE PENTEST (auditoria AUTORIZADA sobre lo propio)
    # ====================================================================

    # --- Sub-GHz (mas herramientas) ----------------------------------------
    "proto_pirate",           # Analisis/ataque a rolling codes (estudio de mandos)
    "rolling_flaws",          # Demostrar fallos en implementaciones de rolling code
    "tpms",                   # Leer sensores de presion de neumaticos (TPMS)
    "weather_station",        # Decodificar estaciones meteo 433/868
    "meal_pager",             # Pagers de aviso de restaurantes
    "subghz_playlist_creator",# Crear playlists de capturas .sub
    "flipper_share",          # Compartir/transferir capturas Sub-GHz

    # --- NFC (mas herramientas) --------------------------------------------
    "ulc_brute",              # Fuerza bruta de claves MIFARE Ultralight-C
    "ulcfkey",                # Gestion de claves Ultralight-C
    "ulc_relay",              # Relay/estudio de Ultralight-C
    "nfc_playlist",           # Emular una lista de tarjetas NFC en secuencia
    "saflip",                 # Analisis de tarjetas SAFLOK (cerraduras de hotel)
    "weebo",                  # Lectura de etiquetas tipo amiibo/NTAG
    "iso15693_nfc_writer",    # Escritura de etiquetas ISO15693 (HF vicinity)

    # --- Infrarrojos --------------------------------------------------------
    "ir_remote",              # Mando IR configurable por botones

    # --- GPIO / bus hacking (mas herramientas) -----------------------------
    "flipper_spi_terminal",   # Terminal SPI avanzado (volcado/sniff de buses SPI)
    "swd_probe",              # Sonda SWD (depuracion/volcado de MCUs ARM)
    "avr_isp",                # Programador/lector ISP de AVR
    "can_tools",              # Herramientas de bus CAN (automocion)
    "dap_link",               # CMSIS-DAP: depuracion de targets ARM

    # ====================================================================
    #  SET OPCIONAL: modulo ESP32 (Marauder / WiFi) - REQUIERE HARDWARE
    #  EXTERNO conectado al GPIO. Las apps COMPILAN sin el modulo; solo
    #  funcionan en el Flipper cuando el ESP32 esta presente.
    # ====================================================================
    "esp32_wifi_marauder",    # Companion de Marauder (scan/deauth/beacon WiFi)
    "ghost_esp",              # UI Ghost ESP (WiFi/BLE)
    "evil_portal",            # Portal cautivo para pruebas de phishing propias
    "esp_flasher",            # Flashear firmware al modulo ESP32
    "wifi_scanner",           # Escaner de redes WiFi
    "esp8266_deauther",       # Deauth WiFi (modulo ESP8266/ESP32)
    "wardriver",              # Wardriving (mapear redes propias/autorizadas)
    "blackhat",               # Flipper Blackhat (toolkit WiFi sobre Linux ESP)
]
