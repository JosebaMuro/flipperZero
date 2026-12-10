# Índice de la API pública del firmware Flipper Zero (FAP)

- **Versión de API:** 87.1
- **Base (MOMENTUM_REF):** `d3f89dfe2ef6b01839201598e9be1590cba80322` · TARGET_HW=7 (f7)
- **Símbolos disponibles:** 2623 funciones, 567 variables, 335 cabeceras.

Este índice lista SOLO los símbolos marcados como disponibles (`+`) en `targets/f7/api_symbols.csv`: son los únicos que un `.fap` puede llamar en tiempo de ejecución. Un símbolo que no esté aquí NO está exportado a las apps externas, aunque exista en las cabeceras del firmware; usarlo hará que el `.fap` no cargue o no compile contra el SDK.

Cómo usarlo al escribir una tool en C:

1. Incluye la cabecera que declara la función (lista abajo), p. ej. `#include <furi.h>`, `#include <gui/gui.h>`.
2. Llama solo a funciones de este índice.
3. Compila el `.fap` con ufbt contra ESTE mismo SDK; así las firmas y la versión de API coinciden con el firmware.

Las firmas se muestran como `tipo_retorno nombre(params);`.

## Cabeceras disponibles

Incluye con `#include <ruta/relativa.h>` (relativa a las raíces de include del SDK). Rutas tal cual las exporta el firmware:

- `applications/drivers/subghz/cc1101_ext/cc1101_ext_interconnect.h`
- `applications/main/archive/helpers/archive_helpers_ext.h`
- `applications/services/applications.h`
- `applications/services/bt/bt_service/bt.h`
- `applications/services/bt/bt_service/bt_keys_storage.h`
- `applications/services/cli/cli.h`
- `applications/services/cli/cli_vcp.h`
- `applications/services/dialogs/dialogs.h`
- `applications/services/dolphin/dolphin.h`
- `applications/services/expansion/expansion.h`
- `applications/services/gui/elements.h`
- `applications/services/gui/gui.h`
- `applications/services/gui/icon_i.h`
- `applications/services/gui/modules/button_menu.h`
- `applications/services/gui/modules/button_panel.h`
- `applications/services/gui/modules/byte_input.h`
- `applications/services/gui/modules/date_time_input.h`
- `applications/services/gui/modules/dialog_ex.h`
- `applications/services/gui/modules/empty_screen.h`
- `applications/services/gui/modules/file_browser.h`
- `applications/services/gui/modules/file_browser_worker.h`
- `applications/services/gui/modules/loading.h`
- `applications/services/gui/modules/menu.h`
- `applications/services/gui/modules/number_input.h`
- `applications/services/gui/modules/popup.h`
- `applications/services/gui/modules/submenu.h`
- `applications/services/gui/modules/text_box.h`
- `applications/services/gui/modules/text_input.h`
- `applications/services/gui/modules/validators.h`
- `applications/services/gui/modules/variable_item_list.h`
- `applications/services/gui/modules/widget.h`
- `applications/services/gui/modules/widget_elements/widget_element.h`
- `applications/services/gui/view_dispatcher.h`
- `applications/services/gui/view_holder.h`
- `applications/services/gui/view_stack.h`
- `applications/services/input/input.h`
- `applications/services/loader/firmware_api/firmware_api.h`
- `applications/services/loader/loader.h`
- `applications/services/locale/locale.h`
- `applications/services/notification/notification.h`
- `applications/services/notification/notification_messages.h`
- `applications/services/power/power_service/power.h`
- `applications/services/rpc/rpc_app.h`
- `applications/services/storage/storage.h`
- `build/icons/assets_icons.h`
- `lib/bit_lib/bit_lib.h`
- `lib/ble_profile/extra_profiles/hid_profile.h`
- `lib/ble_profile/extra_services/hid_service.h`
- `lib/datetime/datetime.h`
- `lib/digital_signal/digital_sequence.h`
- `lib/digital_signal/digital_signal.h`
- `lib/drivers/cc1101_regs.h`
- `lib/drivers/rgb_backlight.h`
- `lib/drivers/st25r3916.h`
- `lib/drivers/st25r3916_reg.h`
- `lib/flipper_application/api_hashtable/api_hashtable.h`
- `lib/flipper_application/api_hashtable/compilesort.hpp`
- `lib/flipper_application/flipper_application.h`
- `lib/flipper_application/plugins/composite_resolver.h`
- `lib/flipper_application/plugins/plugin_manager.h`
- `lib/flipper_format/flipper_format.h`
- `lib/flipper_format/flipper_format_i.h`
- `lib/flipper_format/flipper_format_stream.h`
- `lib/ibutton/ibutton_key.h`
- `lib/ibutton/ibutton_protocols.h`
- `lib/ibutton/ibutton_worker.h`
- `lib/ieee754_parse_wrap/wrappers.h`
- `lib/infrared/encoder_decoder/infrared.h`
- `lib/infrared/signal/infrared_brute_force.h`
- `lib/infrared/signal/infrared_error_code.h`
- `lib/infrared/signal/infrared_signal.h`
- `lib/infrared/worker/infrared_transmit.h`
- `lib/infrared/worker/infrared_worker.h`
- `lib/lfrfid/lfrfid_dict_file.h`
- `lib/lfrfid/lfrfid_raw_file.h`
- `lib/lfrfid/lfrfid_raw_worker.h`
- `lib/lfrfid/lfrfid_worker.h`
- `lib/lfrfid/protocols/lfrfid_protocols.h`
- `lib/libusb_stm32/inc/hid_usage_button.h`
- `lib/libusb_stm32/inc/hid_usage_consumer.h`
- `lib/libusb_stm32/inc/hid_usage_desktop.h`
- `lib/libusb_stm32/inc/hid_usage_device.h`
- `lib/libusb_stm32/inc/hid_usage_game.h`
- `lib/libusb_stm32/inc/hid_usage_keyboard.h`
- `lib/libusb_stm32/inc/hid_usage_led.h`
- `lib/libusb_stm32/inc/hid_usage_ordinal.h`
- `lib/libusb_stm32/inc/hid_usage_power.h`
- `lib/libusb_stm32/inc/hid_usage_simulation.h`
- `lib/libusb_stm32/inc/hid_usage_sport.h`
- `lib/libusb_stm32/inc/hid_usage_telephony.h`
- `lib/libusb_stm32/inc/hid_usage_vr.h`
- `lib/libusb_stm32/inc/usb.h`
- `lib/libusb_stm32/inc/usb_ccid.h`
- `lib/libusb_stm32/inc/usb_cdc.h`
- `lib/libusb_stm32/inc/usb_cdca.h`
- `lib/libusb_stm32/inc/usb_cdce.h`
- `lib/libusb_stm32/inc/usb_cdci.h`
- `lib/libusb_stm32/inc/usb_cdcp.h`
- `lib/libusb_stm32/inc/usb_cdcw.h`
- `lib/libusb_stm32/inc/usb_dfu.h`
- `lib/libusb_stm32/inc/usb_hid.h`
- `lib/libusb_stm32/inc/usb_std.h`
- `lib/libusb_stm32/inc/usb_tmc.h`
- `lib/libusb_stm32/inc/usbd_core.h`
- `lib/mbedtls/include/mbedtls/aes.h`
- `lib/mbedtls/include/mbedtls/des.h`
- `lib/mbedtls/include/mbedtls/ecdh.h`
- `lib/mbedtls/include/mbedtls/ecdsa.h`
- `lib/mbedtls/include/mbedtls/ecp.h`
- `lib/mbedtls/include/mbedtls/md.h`
- `lib/mbedtls/include/mbedtls/md5.h`
- `lib/mbedtls/include/mbedtls/sha1.h`
- `lib/mbedtls/include/mbedtls/sha256.h`
- `lib/mjs/mjs_array_buf_public.h`
- `lib/mjs/mjs_array_public.h`
- `lib/mjs/mjs_core_public.h`
- `lib/mjs/mjs_exec_public.h`
- `lib/mjs/mjs_object_public.h`
- `lib/mjs/mjs_primitive_public.h`
- `lib/mjs/mjs_string_public.h`
- `lib/mjs/mjs_util_public.h`
- `lib/mlib/m-algo.h`
- `lib/mlib/m-array.h`
- `lib/mlib/m-bptree.h`
- `lib/mlib/m-core.h`
- `lib/mlib/m-deque.h`
- `lib/mlib/m-dict.h`
- `lib/mlib/m-list.h`
- `lib/mlib/m-rbtree.h`
- `lib/mlib/m-tuple.h`
- `lib/mlib/m-variant.h`
- `lib/momentum/momentum.h`
- `lib/music_worker/music_worker.h`
- `lib/nanopb/pb.h`
- `lib/nanopb/pb_decode.h`
- `lib/nanopb/pb_encode.h`
- `lib/nfc/helpers/crypto1.h`
- `lib/nfc/helpers/felica_crc.h`
- `lib/nfc/helpers/iso13239_crc.h`
- `lib/nfc/helpers/iso14443_crc.h`
- `lib/nfc/helpers/nfc_data_generator.h`
- `lib/nfc/helpers/nfc_util.h`
- `lib/nfc/nfc.h`
- `lib/nfc/nfc_common.h`
- `lib/nfc/nfc_device.h`
- `lib/nfc/nfc_listener.h`
- `lib/nfc/nfc_poller.h`
- `lib/nfc/nfc_scanner.h`
- `lib/nfc/protocols/emv/emv.h`
- `lib/nfc/protocols/emv/emv_poller.h`
- `lib/nfc/protocols/felica/felica.h`
- `lib/nfc/protocols/felica/felica_listener.h`
- `lib/nfc/protocols/felica/felica_poller.h`
- `lib/nfc/protocols/felica/felica_poller_sync.h`
- `lib/nfc/protocols/iso14443_3a/iso14443_3a.h`
- `lib/nfc/protocols/iso14443_3a/iso14443_3a_listener.h`
- `lib/nfc/protocols/iso14443_3a/iso14443_3a_poller.h`
- `lib/nfc/protocols/iso14443_3a/iso14443_3a_poller_sync.h`
- `lib/nfc/protocols/iso14443_3b/iso14443_3b.h`
- `lib/nfc/protocols/iso14443_3b/iso14443_3b_poller.h`
- `lib/nfc/protocols/iso14443_4a/iso14443_4a.h`
- `lib/nfc/protocols/iso14443_4a/iso14443_4a_listener.h`
- `lib/nfc/protocols/iso14443_4a/iso14443_4a_poller.h`
- `lib/nfc/protocols/iso14443_4b/iso14443_4b.h`
- `lib/nfc/protocols/iso14443_4b/iso14443_4b_poller.h`
- `lib/nfc/protocols/iso15693_3/iso15693_3.h`
- `lib/nfc/protocols/iso15693_3/iso15693_3_listener.h`
- `lib/nfc/protocols/iso15693_3/iso15693_3_poller.h`
- `lib/nfc/protocols/mf_classic/mf_classic.h`
- `lib/nfc/protocols/mf_classic/mf_classic_listener.h`
- `lib/nfc/protocols/mf_classic/mf_classic_poller.h`
- `lib/nfc/protocols/mf_classic/mf_classic_poller_sync.h`
- `lib/nfc/protocols/mf_desfire/mf_desfire.h`
- `lib/nfc/protocols/mf_desfire/mf_desfire_poller.h`
- `lib/nfc/protocols/mf_plus/mf_plus.h`
- `lib/nfc/protocols/mf_plus/mf_plus_poller.h`
- `lib/nfc/protocols/mf_ultralight/mf_ultralight.h`
- `lib/nfc/protocols/mf_ultralight/mf_ultralight_listener.h`
- `lib/nfc/protocols/mf_ultralight/mf_ultralight_poller.h`
- `lib/nfc/protocols/mf_ultralight/mf_ultralight_poller_sync.h`
- `lib/nfc/protocols/ntag4xx/ntag4xx.h`
- `lib/nfc/protocols/ntag4xx/ntag4xx_poller.h`
- `lib/nfc/protocols/slix/slix.h`
- `lib/nfc/protocols/slix/slix_listener.h`
- `lib/nfc/protocols/slix/slix_poller.h`
- `lib/nfc/protocols/st25tb/st25tb.h`
- `lib/nfc/protocols/st25tb/st25tb_poller.h`
- `lib/nfc/protocols/st25tb/st25tb_poller_sync.h`
- `lib/nfc/protocols/type_4_tag/type_4_tag.h`
- `lib/nfc/protocols/type_4_tag/type_4_tag_listener.h`
- `lib/nfc/protocols/type_4_tag/type_4_tag_poller.h`
- `lib/one_wire/maxim_crc.h`
- `lib/one_wire/one_wire_host.h`
- `lib/one_wire/one_wire_slave.h`
- `lib/print/wrappers.h`
- `lib/pulse_reader/pulse_reader.h`
- `lib/signal_reader/signal_reader.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_adc.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_bus.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_comp.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_cortex.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_crc.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_crs.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_dma.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_dmamux.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_exti.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_gpio.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_hsem.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_i2c.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_ipcc.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_iwdg.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_lptim.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_lpuart.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_pka.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_pwr.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_rcc.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_rng.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_rtc.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_spi.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_system.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_tim.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_usart.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_utils.h`
- `lib/stm32wb_hal/Inc/stm32wbxx_ll_wwdg.h`
- `lib/subghz/blocks/const.h`
- `lib/subghz/blocks/custom_btn.h`
- `lib/subghz/blocks/decoder.h`
- `lib/subghz/blocks/encoder.h`
- `lib/subghz/blocks/generic.h`
- `lib/subghz/blocks/math.h`
- `lib/subghz/devices/cc1101_configs.h`
- `lib/subghz/devices/cc1101_int/cc1101_int_interconnect.h`
- `lib/subghz/environment.h`
- `lib/subghz/protocols/public_api.h`
- `lib/subghz/protocols/raw.h`
- `lib/subghz/receiver.h`
- `lib/subghz/registry.h`
- `lib/subghz/subghz_file_encoder_worker.h`
- `lib/subghz/subghz_protocol_registry.h`
- `lib/subghz/subghz_setting.h`
- `lib/subghz/subghz_tx_rx_worker.h`
- `lib/subghz/subghz_worker.h`
- `lib/subghz/transmitter.h`
- `lib/toolbox/api_lock.h`
- `lib/toolbox/args.h`
- `lib/toolbox/bit_buffer.h`
- `lib/toolbox/cli/cli_ansi.h`
- `lib/toolbox/cli/cli_command.h`
- `lib/toolbox/cli/cli_registry.h`
- `lib/toolbox/cli/shell/cli_shell.h`
- `lib/toolbox/compress.h`
- `lib/toolbox/crc32_calc.h`
- `lib/toolbox/dir_walk.h`
- `lib/toolbox/float_tools.h`
- `lib/toolbox/hex.h`
- `lib/toolbox/keys_dict.h`
- `lib/toolbox/manchester_decoder.h`
- `lib/toolbox/manchester_encoder.h`
- `lib/toolbox/md5_calc.h`
- `lib/toolbox/name_generator.h`
- `lib/toolbox/path.h`
- `lib/toolbox/pipe.h`
- `lib/toolbox/pretty_format.h`
- `lib/toolbox/protocols/protocol_dict.h`
- `lib/toolbox/pulse_protocols/pulse_glue.h`
- `lib/toolbox/saved_struct.h`
- `lib/toolbox/simple_array.h`
- `lib/toolbox/str_buffer.h`
- `lib/toolbox/stream/buffered_file_stream.h`
- `lib/toolbox/stream/file_stream.h`
- `lib/toolbox/stream/stream.h`
- `lib/toolbox/stream/string_stream.h`
- `lib/toolbox/strint.h`
- `lib/toolbox/tar/tar_archive.h`
- `lib/toolbox/value_index.h`
- `lib/toolbox/varint.h`
- `lib/toolbox/version.h`
- `targets/f7/ble_glue/furi_ble/event_dispatcher.h`
- `targets/f7/ble_glue/furi_ble/gatt.h`
- `targets/f7/ble_glue/furi_ble/profile_interface.h`
- `targets/f7/ble_glue/profiles/serial_profile.h`
- `targets/f7/ble_glue/services/battery_service.h`
- `targets/f7/ble_glue/services/dev_info_service.h`
- `targets/f7/ble_glue/services/serial_service.h`
- `targets/f7/furi_hal/furi_hal_bus.h`
- `targets/f7/furi_hal/furi_hal_clock.h`
- `targets/f7/furi_hal/furi_hal_dma.h`
- `targets/f7/furi_hal/furi_hal_flash.h`
- `targets/f7/furi_hal/furi_hal_gpio.h`
- `targets/f7/furi_hal/furi_hal_i2c_config.h`
- `targets/f7/furi_hal/furi_hal_i2c_types.h`
- `targets/f7/furi_hal/furi_hal_ibutton.h`
- `targets/f7/furi_hal/furi_hal_idle_timer.h`
- `targets/f7/furi_hal/furi_hal_interrupt.h`
- `targets/f7/furi_hal/furi_hal_os.h`
- `targets/f7/furi_hal/furi_hal_pwm.h`
- `targets/f7/furi_hal/furi_hal_resources.h`
- `targets/f7/furi_hal/furi_hal_rfid.h`
- `targets/f7/furi_hal/furi_hal_rtc.h`
- `targets/f7/furi_hal/furi_hal_serial.h`
- `targets/f7/furi_hal/furi_hal_serial_control.h`
- `targets/f7/furi_hal/furi_hal_serial_types.h`
- `targets/f7/furi_hal/furi_hal_spi_config.h`
- `targets/f7/furi_hal/furi_hal_spi_types.h`
- `targets/f7/furi_hal/furi_hal_subghz.h`
- `targets/f7/furi_hal/furi_hal_target_hw.h`
- `targets/f7/furi_hal/furi_hal_usb_cdc.h`
- `targets/f7/platform_specific/cxx_virtual_stub.h`
- `targets/f7/platform_specific/intrinsic_export.h`
- `targets/f7/platform_specific/math_wrapper.h`
- `targets/furi_hal_include/furi_hal.h`
- `targets/furi_hal_include/furi_hal_adc.h`
- `targets/furi_hal_include/furi_hal_bt.h`
- `targets/furi_hal_include/furi_hal_cortex.h`
- `targets/furi_hal_include/furi_hal_crypto.h`
- `targets/furi_hal_include/furi_hal_debug.h`
- `targets/furi_hal_include/furi_hal_i2c.h`
- `targets/furi_hal_include/furi_hal_info.h`
- `targets/furi_hal_include/furi_hal_infrared.h`
- `targets/furi_hal_include/furi_hal_light.h`
- `targets/furi_hal_include/furi_hal_memory.h`
- `targets/furi_hal_include/furi_hal_mpu.h`
- `targets/furi_hal_include/furi_hal_nfc.h`
- `targets/furi_hal_include/furi_hal_power.h`
- `targets/furi_hal_include/furi_hal_random.h`
- `targets/furi_hal_include/furi_hal_region.h`
- `targets/furi_hal_include/furi_hal_sd.h`
- `targets/furi_hal_include/furi_hal_speaker.h`
- `targets/furi_hal_include/furi_hal_spi.h`
- `targets/furi_hal_include/furi_hal_usb.h`
- `targets/furi_hal_include/furi_hal_usb_ccid.h`
- `targets/furi_hal_include/furi_hal_usb_hid.h`
- `targets/furi_hal_include/furi_hal_usb_hid_u2f.h`
- `targets/furi_hal_include/furi_hal_version.h`
- `targets/furi_hal_include/furi_hal_vibro.h`

## Funciones por módulo

### LL (18)

```c
ErrorStatus LL_COMP_Init(COMP_TypeDef*, const LL_COMP_InitTypeDef*);
ErrorStatus LL_DMA_DeInit(DMA_TypeDef*, uint32_t);
ErrorStatus LL_DMA_Init(DMA_TypeDef*, uint32_t, LL_DMA_InitTypeDef*);
ErrorStatus LL_GPIO_Init(GPIO_TypeDef*, LL_GPIO_InitTypeDef*);
ErrorStatus LL_I2C_Init(I2C_TypeDef*, const LL_I2C_InitTypeDef*);
ErrorStatus LL_LPTIM_DeInit(LPTIM_TypeDef*);
ErrorStatus LL_LPTIM_Init(LPTIM_TypeDef*, const LL_LPTIM_InitTypeDef*);
ErrorStatus LL_LPUART_Init(USART_TypeDef*, const LL_LPUART_InitTypeDef*);
uint32_t LL_RCC_GetLPUARTClockFreq(uint32_t);
uint32_t LL_RCC_GetUSARTClockFreq(uint32_t);
ErrorStatus LL_RTC_EnterInitMode(RTC_TypeDef*);
ErrorStatus LL_RTC_Init(RTC_TypeDef*, LL_RTC_InitTypeDef*);
ErrorStatus LL_SPI_Init(SPI_TypeDef*, LL_SPI_InitTypeDef*);
void LL_SetSystemCoreClock(uint32_t);
ErrorStatus LL_TIM_DeInit(TIM_TypeDef*);
ErrorStatus LL_TIM_Init(TIM_TypeDef*, const LL_TIM_InitTypeDef*);
ErrorStatus LL_TIM_OC_Init(TIM_TypeDef*, uint32_t, const LL_TIM_OC_InitTypeDef*);
ErrorStatus LL_USART_Init(USART_TypeDef*, const LL_USART_InitTypeDef*);
```

### abort (1)

```c
void abort(void);
```

### aligned (2)

```c
void aligned_free(void*);
void* aligned_malloc(size_t, size_t);
```

### archive (1)

```c
void archive_favorites_handle_setting_pin_unpin(const char*, const char*);
```

### args (9)

```c
_Bool args_char_to_hex(char, char, uint8_t*);
size_t args_get_first_word_length(FuriString*);
size_t args_length(FuriString*);
_Bool args_read_duration(FuriString*, uint32_t*, const char*);
_Bool args_read_float_and_trim(FuriString*, float*);
_Bool args_read_hex_bytes(FuriString*, uint8_t*, size_t);
_Bool args_read_int_and_trim(FuriString*, int*);
_Bool args_read_probably_quoted_string_and_trim(FuriString*, FuriString*);
_Bool args_read_string_and_trim(FuriString*, FuriString*);
```

### asset (2)

```c
void asset_packs_free(void);
void asset_packs_init(void);
```

### atoi (1)

```c
int atoi(const char*);
```

### bit (56)

```c
BitBuffer* bit_buffer_alloc(size_t);
void bit_buffer_append(BitBuffer*, const BitBuffer*);
void bit_buffer_append_bit(BitBuffer*, _Bool);
void bit_buffer_append_byte(BitBuffer*, uint8_t);
void bit_buffer_append_bytes(BitBuffer*, const uint8_t*, size_t);
void bit_buffer_append_right(BitBuffer*, const BitBuffer*, size_t);
void bit_buffer_copy(BitBuffer*, const BitBuffer*);
void bit_buffer_copy_bits(BitBuffer*, const uint8_t*, size_t);
void bit_buffer_copy_bytes(BitBuffer*, const uint8_t*, size_t);
void bit_buffer_copy_bytes_with_parity(BitBuffer*, const uint8_t*, size_t);
void bit_buffer_copy_left(BitBuffer*, const BitBuffer*, size_t);
void bit_buffer_copy_right(BitBuffer*, const BitBuffer*, size_t);
void bit_buffer_free(BitBuffer*);
uint8_t bit_buffer_get_byte(const BitBuffer*, size_t);
uint8_t bit_buffer_get_byte_from_bit(const BitBuffer*, size_t);
size_t bit_buffer_get_capacity_bytes(const BitBuffer*);
const uint8_t* bit_buffer_get_data(const BitBuffer*);
const uint8_t* bit_buffer_get_parity(const BitBuffer*);
size_t bit_buffer_get_size(const BitBuffer*);
size_t bit_buffer_get_size_bytes(const BitBuffer*);
_Bool bit_buffer_has_partial_byte(const BitBuffer*);
void bit_buffer_reset(BitBuffer*);
void bit_buffer_set_byte(BitBuffer*, size_t, uint8_t);
void bit_buffer_set_byte_with_parity(BitBuffer*, size_t, uint8_t, _Bool);
void bit_buffer_set_size(BitBuffer*, size_t);
void bit_buffer_set_size_bytes(BitBuffer*, size_t);
_Bool bit_buffer_starts_with_byte(const BitBuffer*, uint8_t);
void bit_buffer_write_bytes(const BitBuffer*, void*, size_t);
void bit_buffer_write_bytes_mid(const BitBuffer*, void*, size_t, size_t);
void bit_buffer_write_bytes_with_parity(const BitBuffer*, void*, size_t, size_t*);
size_t bit_lib_add_parity(const uint8_t*, size_t, uint8_t*, size_t, uint8_t, uint8_t, BitLibParity);
uint64_t bit_lib_bytes_to_num_bcd(const uint8_t*, uint8_t, _Bool*);
uint64_t bit_lib_bytes_to_num_be(const uint8_t*, uint8_t);
uint64_t bit_lib_bytes_to_num_le(const uint8_t*, uint8_t);
void bit_lib_copy_bits(uint8_t*, size_t, size_t, const uint8_t*, size_t);
uint16_t bit_lib_crc16(const uint8_t*, size_t, uint16_t, uint16_t, _Bool, _Bool, uint16_t);
uint16_t bit_lib_crc8(const uint8_t*, size_t, uint8_t, uint8_t, _Bool, _Bool, uint8_t);
_Bool bit_lib_get_bit(const uint8_t*, size_t);
uint8_t bit_lib_get_bit_count(uint32_t);
uint8_t bit_lib_get_bits(const uint8_t*, size_t, uint8_t);
uint16_t bit_lib_get_bits_16(const uint8_t*, size_t, uint8_t);
uint32_t bit_lib_get_bits_32(const uint8_t*, size_t, uint8_t);
uint64_t bit_lib_get_bits_64(const uint8_t*, size_t, uint8_t);
void bit_lib_num_to_bytes_be(uint64_t, uint8_t, uint8_t*);
void bit_lib_num_to_bytes_le(uint64_t, uint8_t, uint8_t*);
void bit_lib_print_bits(const uint8_t*, size_t);
void bit_lib_print_regions(const BitLibRegion*, size_t, const uint8_t*, size_t);
void bit_lib_push_bit(uint8_t*, size_t, _Bool);
size_t bit_lib_remove_bit_every_nth(uint8_t*, size_t, uint8_t, uint8_t);
uint16_t bit_lib_reverse_16_fast(uint16_t);
uint8_t bit_lib_reverse_8_fast(uint8_t);
void bit_lib_reverse_bits(uint8_t*, size_t, uint8_t);
void bit_lib_set_bit(uint8_t*, size_t, _Bool);
void bit_lib_set_bits(uint8_t*, size_t, uint8_t, uint8_t);
_Bool bit_lib_test_parity(const uint8_t*, size_t, uint8_t, BitLibParity, uint8_t);
_Bool bit_lib_test_parity_32(uint32_t, BitLibParity);
```

### ble (32)

```c
GapSvcEventHandler* ble_event_dispatcher_register_svc_handler(BleSvcEventHandlerCb, void*);
void ble_event_dispatcher_unregister_svc_handler(GapSvcEventHandler*);
void ble_gatt_characteristic_delete(uint16_t, BleGattCharacteristicInstance*);
void ble_gatt_characteristic_init(uint16_t, const BleGattCharacteristicParams*, BleGattCharacteristicInstance*);
_Bool ble_gatt_characteristic_update(uint16_t, BleGattCharacteristicInstance*, const void*);
_Bool ble_gatt_service_add(uint8_t, const Service_UUID_t*, uint8_t, uint8_t, uint16_t*);
_Bool ble_gatt_service_delete(uint16_t);
BleGlueCommandResult ble_glue_force_c2_mode(BleGlueC2Mode);
const BleGlueC2Info* ble_glue_get_c2_info(void);
void ble_glue_init(void);
_Bool ble_glue_is_alive(void);
_Bool ble_glue_is_radio_stack_ready(void);
_Bool ble_glue_reinit_c2(void);
void ble_glue_set_key_storage_changed_callback(BleGlueKeyStorageChangedCallback, void*);
_Bool ble_glue_wait_for_c2_start(int32_t);
void ble_profile_serial_notify_buffer_is_empty(FuriHalBleProfileBase*);
void ble_profile_serial_set_event_callback(FuriHalBleProfileBase*, uint16_t, FuriHalBtSerialCallback, void*);
void ble_profile_serial_set_rpc_active(FuriHalBleProfileBase*, _Bool);
_Bool ble_profile_serial_tx(FuriHalBleProfileBase*, uint8_t*, uint16_t);
BleServiceBattery* ble_svc_battery_start(_Bool);
void ble_svc_battery_state_update(uint8_t*, _Bool*);
void ble_svc_battery_stop(BleServiceBattery*);
_Bool ble_svc_battery_update_level(BleServiceBattery*, uint8_t);
_Bool ble_svc_battery_update_power_state(BleServiceBattery*, _Bool);
BleServiceDevInfo* ble_svc_dev_info_start(void);
void ble_svc_dev_info_stop(BleServiceDevInfo*);
void ble_svc_serial_notify_buffer_is_empty(BleServiceSerial*);
void ble_svc_serial_set_callbacks(BleServiceSerial*, uint16_t, SerialServiceEventCallback, void*);
void ble_svc_serial_set_rpc_active(BleServiceSerial*, _Bool);
BleServiceSerial* ble_svc_serial_start(void);
void ble_svc_serial_stop(BleServiceSerial*);
_Bool ble_svc_serial_update_tx(BleServiceSerial*, uint8_t*, uint16_t);
```

### bt (16)

```c
void bt_disconnect(Bt*);
void bt_forget_bonded_devices(Bt*);
BtKeysStorage* bt_keys_storage_alloc(const char*);
_Bool bt_keys_storage_delete(BtKeysStorage*);
void bt_keys_storage_free(BtKeysStorage*);
const GapRootSecurityKeys* bt_keys_storage_get_root_keys(BtKeysStorage*);
_Bool bt_keys_storage_is_changed(BtKeysStorage*);
_Bool bt_keys_storage_load(BtKeysStorage*);
void bt_keys_storage_set_default_path(Bt*);
void bt_keys_storage_set_file_path(BtKeysStorage*, const char*);
void bt_keys_storage_set_ram_params(BtKeysStorage*, uint8_t*, uint16_t);
void bt_keys_storage_set_storage_path(Bt*, const char*);
_Bool bt_keys_storage_update(BtKeysStorage*, uint8_t*, uint32_t);
_Bool bt_profile_restore_default(Bt*);
FuriHalBleProfileBase* bt_profile_start(Bt*, const FuriHalBleProfileTemplate*, FuriHalBleProfileParams);
void bt_set_status_changed_callback(Bt*, BtStatusChangedCallback, void*);
```

### buffered (5)

```c
Stream* buffered_file_stream_alloc(Storage*);
_Bool buffered_file_stream_close(Stream*);
FS_Error buffered_file_stream_get_error(Stream*);
_Bool buffered_file_stream_open(Stream*, const char*, FS_AccessMode, FS_OpenMode);
_Bool buffered_file_stream_sync(Stream*);
```

### button (15)

```c
ButtonMenuItem* button_menu_add_item(ButtonMenu*, const char*, int32_t, ButtonMenuItemCallback, ButtonMenuItemType, void*);
ButtonMenu* button_menu_alloc(void);
void button_menu_free(ButtonMenu*);
View* button_menu_get_view(ButtonMenu*);
void button_menu_reset(ButtonMenu*);
void button_menu_set_header(ButtonMenu*, const char*);
void button_menu_set_selected_item(ButtonMenu*, uint32_t);
void button_panel_add_icon(ButtonPanel*, uint16_t, uint16_t, const Icon*);
void button_panel_add_item(ButtonPanel*, uint32_t, uint16_t, uint16_t, uint16_t, uint16_t, const Icon*, const Icon*, ButtonItemCallback, void*);
void button_panel_add_label(ButtonPanel*, uint16_t, uint16_t, Font, const char*);
ButtonPanel* button_panel_alloc(void);
void button_panel_free(ButtonPanel*);
View* button_panel_get_view(ButtonPanel*);
void button_panel_reserve(ButtonPanel*, size_t, size_t);
void button_panel_reset(ButtonPanel*);
```

### byte (5)

```c
ByteInput* byte_input_alloc(void);
void byte_input_free(ByteInput*);
View* byte_input_get_view(ByteInput*);
void byte_input_set_header_text(ByteInput*, const char*);
void byte_input_set_result_callback(ByteInput*, ByteInputCallback, ByteChangedCallback, void*, uint8_t*, uint8_t);
```

### calloc (1)

```c
void* calloc(size_t, size_t);
```

### canvas (38)

```c
void canvas_clear(Canvas*);
void canvas_commit(Canvas*);
size_t canvas_current_font_height(const Canvas*);
size_t canvas_current_font_width(const Canvas*);
void canvas_draw_bitmap(Canvas*, int32_t, int32_t, size_t, size_t, const uint8_t*);
void canvas_draw_box(Canvas*, int32_t, int32_t, size_t, size_t);
void canvas_draw_circle(Canvas*, int32_t, int32_t, size_t);
void canvas_draw_disc(Canvas*, int32_t, int32_t, size_t);
void canvas_draw_dot(Canvas*, int32_t, int32_t);
void canvas_draw_frame(Canvas*, int32_t, int32_t, size_t, size_t);
void canvas_draw_glyph(Canvas*, int32_t, int32_t, uint16_t);
void canvas_draw_icon(Canvas*, int32_t, int32_t, const Icon*);
void canvas_draw_icon_animation(Canvas*, int32_t, int32_t, IconAnimation*);
void canvas_draw_icon_animation_ex(Canvas*, int32_t, int32_t, int32_t, int32_t, IconAnimation*);
void canvas_draw_icon_ex(Canvas*, int32_t, int32_t, const Icon*, IconRotation);
void canvas_draw_line(Canvas*, int32_t, int32_t, int32_t, int32_t);
void canvas_draw_overlay(Canvas*);
void canvas_draw_rbox(Canvas*, int32_t, int32_t, size_t, size_t, size_t);
void canvas_draw_rframe(Canvas*, int32_t, int32_t, size_t, size_t, size_t);
void canvas_draw_str(Canvas*, int32_t, int32_t, const char*);
void canvas_draw_str_aligned(Canvas*, int32_t, int32_t, Align, Align, const char*);
void canvas_draw_triangle(Canvas*, int32_t, int32_t, size_t, size_t, CanvasDirection);
void canvas_draw_xbm(Canvas*, int32_t, int32_t, size_t, size_t, const uint8_t*);
void canvas_draw_xbm_ex(Canvas*, int32_t, int32_t, size_t, size_t, IconRotation, const uint8_t*);
uint8_t* canvas_get_buffer(Canvas*);
size_t canvas_get_buffer_size(const Canvas*);
const CanvasFontParameters* canvas_get_font_params(const Canvas*, Font);
size_t canvas_glyph_width(Canvas*, uint16_t);
size_t canvas_height(const Canvas*);
void canvas_invert_color(Canvas*);
void canvas_reset(Canvas*);
void canvas_set_bitmap_mode(Canvas*, _Bool);
void canvas_set_color(Canvas*, Color);
void canvas_set_custom_u8g2_font(Canvas*, const uint8_t*);
void canvas_set_font(Canvas*, Font);
void canvas_set_font_direction(Canvas*, CanvasDirection);
uint16_t canvas_string_width(Canvas*, const char*);
size_t canvas_width(const Canvas*);
```

### cli (21)

```c
CliAnsiParser* cli_ansi_parser_alloc(void);
CliAnsiParserResult cli_ansi_parser_feed(CliAnsiParser*, char);
CliAnsiParserResult cli_ansi_parser_feed_timeout(CliAnsiParser*);
void cli_ansi_parser_free(CliAnsiParser*);
_Bool cli_is_pipe_broken_or_is_etx_next_char(PipeSide*);
void cli_print_usage(const char*, const char*, const char*);
void cli_registry_add_command(CliRegistry*, const char*, CliCommandFlag, CliCommandExecuteCallback, void*);
void cli_registry_add_command_ex(CliRegistry*, const char*, CliCommandFlag, CliCommandExecuteCallback, void*, size_t);
CliRegistry* cli_registry_alloc(void);
void cli_registry_delete_command(CliRegistry*, const char*);
void cli_registry_free(CliRegistry*);
void cli_registry_reload_external_commands(CliRegistry*, const CliCommandExternalConfig*);
void cli_registry_remove_external_commands(CliRegistry*);
CliShell* cli_shell_alloc(CliShellMotd, void*, PipeSide*, CliRegistry*, const CliCommandExternalConfig*);
void cli_shell_free(CliShell*);
void cli_shell_join(CliShell*);
void cli_shell_set_prompt(CliShell*, const char*);
void cli_shell_start(CliShell*);
_Bool cli_sleep(PipeSide*, uint32_t);
void cli_vcp_disable(CliVcp*);
void cli_vcp_enable(CliVcp*);
```

### composite (4)

```c
void composite_api_resolver_add(CompositeApiResolver*, const ElfApiInterface*);
CompositeApiResolver* composite_api_resolver_alloc(void);
void composite_api_resolver_free(CompositeApiResolver*);
const ElfApiInterface* composite_api_resolver_get(CompositeApiResolver*);
```

### compress (14)

```c
Compress* compress_alloc(CompressType, const void*);
_Bool compress_decode(Compress*, uint8_t*, size_t, uint8_t*, size_t, size_t*);
_Bool compress_decode_streamed(Compress*, CompressIoCallback, void*, CompressIoCallback, void*);
_Bool compress_encode(Compress*, uint8_t*, size_t, uint8_t*, size_t, size_t*);
void compress_free(Compress*);
CompressIcon* compress_icon_alloc(size_t);
void compress_icon_decode(CompressIcon*, const uint8_t*, uint8_t**);
void compress_icon_free(CompressIcon*);
CompressStreamDecoder* compress_stream_decoder_alloc(CompressType, const void*, CompressIoCallback, void*);
void compress_stream_decoder_free(CompressStreamDecoder*);
_Bool compress_stream_decoder_read(CompressStreamDecoder*, uint8_t*, size_t);
_Bool compress_stream_decoder_rewind(CompressStreamDecoder*);
_Bool compress_stream_decoder_seek(CompressStreamDecoder*, size_t);
size_t compress_stream_decoder_tell(CompressStreamDecoder*);
```

### crc32 (2)

```c
uint32_t crc32_calc_buffer(uint32_t, const void*, size_t);
uint32_t crc32_calc_file(File*, const FileCrcProgressCb, void*);
```

### crypto1 (15)

```c
Crypto1* crypto1_alloc(void);
uint8_t crypto1_bit(Crypto1*, uint8_t, int);
uint8_t crypto1_byte(Crypto1*, uint8_t, int);
void crypto1_decrypt(Crypto1*, const BitBuffer*, BitBuffer*);
uint32_t crypto1_decrypt_nt_enc(uint32_t, uint32_t, MfClassicKey);
void crypto1_encrypt(Crypto1*, uint8_t*, const BitBuffer*, BitBuffer*);
void crypto1_encrypt_reader_nonce(Crypto1*, uint64_t, uint32_t, uint8_t*, uint8_t*, BitBuffer*, _Bool);
void crypto1_free(Crypto1*);
void crypto1_init(Crypto1*, uint64_t);
_Bool crypto1_is_weak_prng_nonce(uint32_t);
uint32_t crypto1_lfsr_rollback_word(Crypto1*, uint32_t, int);
_Bool crypto1_nonce_matches_encrypted_parity_bits(uint32_t, uint32_t, uint8_t);
uint32_t crypto1_prng_successor(uint32_t, uint32_t);
void crypto1_reset(Crypto1*);
uint32_t crypto1_word(Crypto1*, uint32_t, int);
```

### date (5)

```c
DateTimeInput* date_time_input_alloc(void);
void date_time_input_free(DateTimeInput*);
View* date_time_input_get_view(DateTimeInput*);
void date_time_input_set_editable_fields(DateTimeInput*, _Bool, _Bool, _Bool, _Bool, _Bool, _Bool);
void date_time_input_set_result_callback(DateTimeInput*, DateTimeChangedCallback, DateTimeDoneCallback, void*, DateTime*);
```

### datetime (6)

```c
uint32_t datetime_datetime_to_timestamp(DateTime*);
uint8_t datetime_get_days_per_month(_Bool, uint8_t);
uint16_t datetime_get_days_per_year(uint16_t);
_Bool datetime_is_leap_year(uint16_t);
void datetime_timestamp_to_datetime(uint32_t, DateTime*);
_Bool datetime_validate_datetime(DateTime*);
```

### dialog (24)

```c
DialogEx* dialog_ex_alloc(void);
void dialog_ex_disable_extended_events(DialogEx*);
void dialog_ex_enable_extended_events(DialogEx*);
void dialog_ex_free(DialogEx*);
View* dialog_ex_get_view(DialogEx*);
void dialog_ex_reset(DialogEx*);
void dialog_ex_set_center_button_text(DialogEx*, const char*);
void dialog_ex_set_context(DialogEx*, void*);
void dialog_ex_set_header(DialogEx*, const char*, uint8_t, uint8_t, Align, Align);
void dialog_ex_set_icon(DialogEx*, uint8_t, uint8_t, const Icon*);
void dialog_ex_set_left_button_text(DialogEx*, const char*);
void dialog_ex_set_result_callback(DialogEx*, DialogExResultCallback);
void dialog_ex_set_right_button_text(DialogEx*, const char*);
void dialog_ex_set_text(DialogEx*, const char*, uint8_t, uint8_t, Align, Align);
void dialog_file_browser_set_basic_options(DialogsFileBrowserOptions*, const char*, const Icon*);
_Bool dialog_file_browser_show(DialogsApp*, FuriString*, FuriString*, const DialogsFileBrowserOptions*);
DialogMessage* dialog_message_alloc(void);
void dialog_message_free(DialogMessage*);
void dialog_message_set_buttons(DialogMessage*, const char*, const char*, const char*);
void dialog_message_set_header(DialogMessage*, const char*, uint8_t, uint8_t, Align, Align);
void dialog_message_set_icon(DialogMessage*, const Icon*, uint8_t, uint8_t);
void dialog_message_set_text(DialogMessage*, const char*, uint8_t, uint8_t, Align, Align);
DialogMessageButton dialog_message_show(DialogsApp*, const DialogMessage*);
void dialog_message_show_storage_error(DialogsApp*, const char*);
```

### digital (8)

```c
void digital_sequence_add_signal(DigitalSequence*, uint8_t);
void digital_sequence_register_signal(DigitalSequence*, uint8_t, const DigitalSignal*);
void digital_sequence_transmit(DigitalSequence*);
void digital_signal_add_period(DigitalSignal*, uint32_t);
void digital_signal_add_period_with_level(DigitalSignal*, uint32_t, _Bool);
uint32_t digital_signal_get_size(const DigitalSignal*);
_Bool digital_signal_get_start_level(const DigitalSignal*);
void digital_signal_set_start_level(DigitalSignal*, _Bool);
```

### dir (9)

```c
DirWalk* dir_walk_alloc(Storage*);
void dir_walk_close(DirWalk*);
void dir_walk_free(DirWalk*);
FS_Error dir_walk_get_error(DirWalk*);
_Bool dir_walk_open(DirWalk*, const char*);
DirWalkResult dir_walk_read(DirWalk*, FuriString*, FileInfo*);
void dir_walk_set_filter_cb(DirWalk*, DirWalkFilterCb, void*);
void dir_walk_set_recurse_filter(DirWalk*, const char**, size_t);
void dir_walk_set_recursive(DirWalk*, _Bool);
```

### dolphin (11)

```c
void dolphin_deed(DolphinDeed);
DolphinApp dolphin_deed_get_app(DolphinDeed);
uint8_t dolphin_deed_get_app_limit(DolphinApp);
uint8_t dolphin_deed_get_weight(DolphinDeed);
void dolphin_flush(Dolphin*);
FuriPubSub* dolphin_get_pubsub(Dolphin*);
void dolphin_get_settings(Dolphin*, DolphinSettings*);
void dolphin_reload_state(Dolphin*);
void dolphin_set_settings(Dolphin*, DolphinSettings*);
DolphinStats dolphin_stats(Dolphin*);
void dolphin_upgrade_level(Dolphin*);
```

### elements (23)

```c
void elements_bold_rounded_frame(Canvas*, int32_t, int32_t, size_t, size_t);
void elements_bubble(Canvas*, int32_t, int32_t, size_t, size_t);
void elements_bubble_str(Canvas*, int32_t, int32_t, const char*, Align, Align);
void elements_button_center(Canvas*, const char*);
void elements_button_down(Canvas*, const char*);
void elements_button_left(Canvas*, const char*);
void elements_button_right(Canvas*, const char*);
void elements_button_up(Canvas*, const char*);
void elements_frame(Canvas*, int32_t, int32_t, size_t, size_t);
void elements_multiline_text(Canvas*, int32_t, int32_t, const char*);
void elements_multiline_text_aligned(Canvas*, int32_t, int32_t, Align, Align, const char*);
void elements_multiline_text_framed(Canvas*, int32_t, int32_t, const char*);
void elements_progress_bar(Canvas*, int32_t, int32_t, size_t, float);
void elements_progress_bar_with_text(Canvas*, int32_t, int32_t, size_t, float, const char*);
void elements_scrollable_text_line(Canvas*, int32_t, int32_t, size_t, FuriString*, size_t, _Bool);
void elements_scrollable_text_line_centered(Canvas*, int32_t, int32_t, size_t, FuriString*, size_t, _Bool, _Bool);
void elements_scrollbar(Canvas*, size_t, size_t);
void elements_scrollbar_horizontal(Canvas*, int32_t, int32_t, size_t, size_t, size_t);
void elements_scrollbar_pos(Canvas*, int32_t, int32_t, size_t, size_t, size_t);
void elements_slightly_rounded_box(Canvas*, int32_t, int32_t, size_t, size_t);
void elements_slightly_rounded_frame(Canvas*, int32_t, int32_t, size_t, size_t);
void elements_string_fit_width(Canvas*, FuriString*, size_t);
void elements_text_box(Canvas*, int32_t, int32_t, size_t, size_t, Align, Align, const char*, _Bool);
```

### elf (2)

```c
_Bool elf_resolve_from_hashtable(const ElfApiInterface*, uint32_t, Elf32_Addr*);
uint32_t elf_symbolname_hash(const char*);
```

### em4305 (1)

```c
void em4305_write(LFRFIDEM4305*);
```

### empty (3)

```c
EmptyScreen* empty_screen_alloc(void);
void empty_screen_free(EmptyScreen*);
View* empty_screen_get_view(EmptyScreen*);
```

### emv (20)

```c
EmvData* emv_alloc(void);
void emv_copy(EmvData*, const EmvData*);
void emv_free(EmvData*);
Iso14443_4aData* emv_get_base_data(const EmvData*);
const char* emv_get_device_name(const EmvData*, NfcDeviceNameType);
const uint8_t* emv_get_uid(const EmvData*, size_t*);
_Bool emv_is_equal(const EmvData*, const EmvData*);
_Bool emv_load(EmvData*, FlipperFormat*, uint32_t);
EmvError emv_poller_get_last_online_atc(EmvPoller*);
EmvError emv_poller_get_pin_try_counter(EmvPoller*);
EmvError emv_poller_get_processing_options(EmvPoller*);
EmvError emv_poller_read_afl(EmvPoller*, _Bool, uint16_t*);
EmvError emv_poller_read_log_entry(EmvPoller*);
EmvError emv_poller_read_sfi_record(EmvPoller*, uint8_t, uint8_t);
EmvError emv_poller_select_application(EmvPoller*);
EmvError emv_poller_select_ppse(EmvPoller*);
void emv_reset(EmvData*);
_Bool emv_save(const EmvData*, FlipperFormat*);
_Bool emv_set_uid(EmvData*, const uint8_t*, size_t);
_Bool emv_verify(EmvData*, const FuriString*);
```

### expansion (4)

```c
void expansion_disable(Expansion*);
void expansion_enable(Expansion*);
_Bool expansion_is_connected(Expansion*);
void expansion_set_listen_serial(Expansion*, FuriHalSerialId);
```

### faac (1)

```c
void faac_slh_reset_prog_mode(void);
```

### favorite (2)

```c
void favorite_timeout_callback(void*);
void favorite_timeout_run(ViewDispatcher*, SceneManager*);
```

### felica (26)

```c
FelicaData* felica_alloc(void);
void felica_calculate_mac_read(mbedtls_des3_context*, const uint8_t*, const uint8_t*, const uint8_t*, const uint8_t, const uint8_t*, uint8_t*);
void felica_calculate_mac_write(mbedtls_des3_context*, const uint8_t*, const uint8_t*, const uint8_t*, const uint8_t*, uint8_t*);
void felica_calculate_session_key(mbedtls_des3_context*, const uint8_t*, const uint8_t*, uint8_t*);
_Bool felica_check_mac(mbedtls_des3_context*, const uint8_t*, const uint8_t*, const uint8_t*, const uint8_t, uint8_t*);
void felica_copy(FelicaData*, const FelicaData*);
void felica_crc_append(BitBuffer*);
_Bool felica_crc_check(const BitBuffer*);
void felica_crc_trim(BitBuffer*);
void felica_free(FelicaData*);
FelicaData* felica_get_base_data(const FelicaData*);
const char* felica_get_device_name(const FelicaData*, NfcDeviceNameType);
void felica_get_ic_name(const FelicaData*, FuriString*);
const uint8_t* felica_get_uid(const FelicaData*, size_t*);
void felica_get_workflow_type(FelicaData*);
_Bool felica_is_equal(const FelicaData*, const FelicaData*);
_Bool felica_load(FelicaData*, FlipperFormat*, uint32_t);
FelicaError felica_poller_activate(FelicaPoller*, FelicaData*);
FelicaError felica_poller_read_blocks(FelicaPoller*, const uint8_t, const uint8_t* const, uint16_t, FelicaPollerReadCommandResponse** const);
FelicaError felica_poller_sync_read(Nfc*, FelicaData*, const FelicaCardKey*);
void felica_reset(FelicaData*);
_Bool felica_save(const FelicaData*, FlipperFormat*);
void felica_service_get_attribute_string(const FelicaService*, FuriString*);
_Bool felica_set_uid(FelicaData*, const uint8_t*, size_t);
_Bool felica_verify(FelicaData*, const FuriString*);
void felica_write_directory_tree(const FelicaSystem*, FuriString*);
```

### file (27)

```c
FileBrowser* file_browser_alloc(FuriString*);
void file_browser_configure(FileBrowser*, const char*, const char*, _Bool, _Bool, const Icon*, _Bool);
void file_browser_free(FileBrowser*);
View* file_browser_get_view(FileBrowser*);
void file_browser_set_callback(FileBrowser*, FileBrowserCallback, void*);
void file_browser_set_item_callback(FileBrowser*, FileBrowserLoadItemCallback, void*);
void file_browser_set_select_right(FileBrowser*, _Bool);
void file_browser_start(FileBrowser*, FuriString*);
void file_browser_stop(FileBrowser*);
BrowserWorker* file_browser_worker_alloc(FuriString*, const char*, const char*, _Bool, _Bool);
void file_browser_worker_folder_enter(BrowserWorker*, FuriString*, int32_t);
void file_browser_worker_folder_exit(BrowserWorker*);
void file_browser_worker_folder_refresh(BrowserWorker*, int32_t);
void file_browser_worker_free(BrowserWorker*);
_Bool file_browser_worker_is_in_start_folder(BrowserWorker*);
void file_browser_worker_load(BrowserWorker*, uint32_t, uint32_t);
void file_browser_worker_set_callback_context(BrowserWorker*, void*);
void file_browser_worker_set_config(BrowserWorker*, FuriString*, const char*, _Bool, _Bool);
void file_browser_worker_set_folder_callback(BrowserWorker*, BrowserWorkerFolderOpenCallback);
void file_browser_worker_set_item_callback(BrowserWorker*, BrowserWorkerListItemCallback);
void file_browser_worker_set_list_callback(BrowserWorker*, BrowserWorkerListLoadCallback);
void file_browser_worker_set_long_load_callback(BrowserWorker*, BrowserWorkerLongLoadCallback);
_Bool file_info_is_dir(const FileInfo*);
Stream* file_stream_alloc(Storage*);
_Bool file_stream_close(Stream*);
FS_Error file_stream_get_error(Stream*);
_Bool file_stream_open(Stream*, const char*, FS_AccessMode, FS_OpenMode);
```

### filesystem (1)

```c
const char* filesystem_api_error_get_desc(FS_Error);
```

### flipper (77)

```c
FlipperApplication* flipper_application_alloc(Storage*, const ElfApiInterface*);
FuriThread* flipper_application_alloc_thread(FlipperApplication*, const char*);
void flipper_application_free(FlipperApplication*);
const FlipperApplicationManifest* flipper_application_get_manifest(FlipperApplication*);
_Bool flipper_application_is_plugin(FlipperApplication*);
_Bool flipper_application_load_name_and_icon(FuriString*, Storage*, uint8_t**, FuriString*);
const char* flipper_application_load_status_to_string(FlipperApplicationLoadStatus);
_Bool flipper_application_manifest_is_target_compatible(const FlipperApplicationManifest*);
_Bool flipper_application_manifest_is_too_new(const FlipperApplicationManifest*, const ElfApiInterface*);
_Bool flipper_application_manifest_is_too_old(const FlipperApplicationManifest*, const ElfApiInterface*);
_Bool flipper_application_manifest_is_valid(const FlipperApplicationManifest*);
FlipperApplicationLoadStatus flipper_application_map_to_memory(FlipperApplication*);
const FlipperAppPluginDescriptor* flipper_application_plugin_get_descriptor(FlipperApplication*);
FlipperApplicationPreloadStatus flipper_application_preload(FlipperApplication*, const char*);
FlipperApplicationPreloadStatus flipper_application_preload_manifest(FlipperApplication*, const char*);
const char* flipper_application_preload_status_to_string(FlipperApplicationPreloadStatus);
FlipperFormat* flipper_format_buffered_file_alloc(Storage*);
_Bool flipper_format_buffered_file_close(FlipperFormat*);
_Bool flipper_format_buffered_file_open_always(FlipperFormat*, const char*);
_Bool flipper_format_buffered_file_open_existing(FlipperFormat*, const char*);
_Bool flipper_format_delete_key(FlipperFormat*, const char*);
FlipperFormat* flipper_format_file_alloc(Storage*);
_Bool flipper_format_file_close(FlipperFormat*);
_Bool flipper_format_file_open_always(FlipperFormat*, const char*);
_Bool flipper_format_file_open_append(FlipperFormat*, const char*);
_Bool flipper_format_file_open_existing(FlipperFormat*, const char*);
_Bool flipper_format_file_open_new(FlipperFormat*, const char*);
void flipper_format_free(FlipperFormat*);
Stream* flipper_format_get_raw_stream(FlipperFormat*);
_Bool flipper_format_get_value_count(FlipperFormat*, const char*, uint32_t*);
_Bool flipper_format_insert_or_update_bool(FlipperFormat*, const char*, const _Bool*, const uint16_t);
_Bool flipper_format_insert_or_update_float(FlipperFormat*, const char*, const float*, const uint16_t);
_Bool flipper_format_insert_or_update_hex(FlipperFormat*, const char*, const uint8_t*, const uint16_t);
_Bool flipper_format_insert_or_update_int32(FlipperFormat*, const char*, const int32_t*, const uint16_t);
_Bool flipper_format_insert_or_update_string(FlipperFormat*, const char*, FuriString*);
_Bool flipper_format_insert_or_update_string_cstr(FlipperFormat*, const char*, const char*);
_Bool flipper_format_insert_or_update_uint32(FlipperFormat*, const char*, const uint32_t*, const uint16_t);
_Bool flipper_format_key_exist(FlipperFormat*, const char*);
_Bool flipper_format_read_bool(FlipperFormat*, const char*, _Bool*, const uint16_t);
_Bool flipper_format_read_float(FlipperFormat*, const char*, float*, const uint16_t);
_Bool flipper_format_read_header(FlipperFormat*, FuriString*, uint32_t*);
_Bool flipper_format_read_hex(FlipperFormat*, const char*, uint8_t*, const uint16_t);
_Bool flipper_format_read_hex_uint64(FlipperFormat*, const char*, uint64_t*, const uint16_t);
_Bool flipper_format_read_int32(FlipperFormat*, const char*, int32_t*, const uint16_t);
_Bool flipper_format_read_string(FlipperFormat*, const char*, FuriString*);
_Bool flipper_format_read_uint32(FlipperFormat*, const char*, uint32_t*, const uint16_t);
_Bool flipper_format_rewind(FlipperFormat*);
_Bool flipper_format_seek(FlipperFormat*, int32_t, FlipperFormatOffset);
_Bool flipper_format_seek_to_end(FlipperFormat*);
void flipper_format_set_strict_mode(FlipperFormat*, _Bool);
_Bool flipper_format_stream_delete_key_and_write(Stream*, FlipperStreamWriteData*, _Bool);
_Bool flipper_format_stream_get_value_count(Stream*, const char*, uint32_t*, _Bool);
_Bool flipper_format_stream_read_value_line(Stream*, const char*, FlipperStreamValue, void*, size_t, _Bool);
_Bool flipper_format_stream_write_comment_cstr(Stream*, const char*);
_Bool flipper_format_stream_write_value_line(Stream*, FlipperStreamWriteData*);
FlipperFormat* flipper_format_string_alloc(void);
size_t flipper_format_tell(FlipperFormat*);
_Bool flipper_format_update_bool(FlipperFormat*, const char*, const _Bool*, const uint16_t);
_Bool flipper_format_update_float(FlipperFormat*, const char*, const float*, const uint16_t);
_Bool flipper_format_update_hex(FlipperFormat*, const char*, const uint8_t*, const uint16_t);
_Bool flipper_format_update_int32(FlipperFormat*, const char*, const int32_t*, const uint16_t);
_Bool flipper_format_update_string(FlipperFormat*, const char*, FuriString*);
_Bool flipper_format_update_string_cstr(FlipperFormat*, const char*, const char*);
_Bool flipper_format_update_uint32(FlipperFormat*, const char*, const uint32_t*, const uint16_t);
_Bool flipper_format_write_bool(FlipperFormat*, const char*, const _Bool*, const uint16_t);
_Bool flipper_format_write_comment(FlipperFormat*, FuriString*);
_Bool flipper_format_write_comment_cstr(FlipperFormat*, const char*);
_Bool flipper_format_write_empty_line(FlipperFormat*);
_Bool flipper_format_write_float(FlipperFormat*, const char*, const float*, const uint16_t);
_Bool flipper_format_write_header(FlipperFormat*, FuriString*, const uint32_t);
_Bool flipper_format_write_header_cstr(FlipperFormat*, const char*, const uint32_t);
_Bool flipper_format_write_hex(FlipperFormat*, const char*, const uint8_t*, const uint16_t);
_Bool flipper_format_write_hex_uint64(FlipperFormat*, const char*, const uint64_t*, const uint16_t);
_Bool flipper_format_write_int32(FlipperFormat*, const char*, const int32_t*, const uint16_t);
_Bool flipper_format_write_string(FlipperFormat*, const char*, FuriString*);
_Bool flipper_format_write_string_cstr(FlipperFormat*, const char*, const char*);
_Bool flipper_format_write_uint32(FlipperFormat*, const char*, const uint32_t*, const uint16_t);
```

### float (1)

```c
_Bool float_is_equal(float, float);
```

### free (1)

```c
void free(void*);
```

### furi (103)

```c
void furi_delay_ms(uint32_t);
void furi_delay_tick(uint32_t);
FuriStatus furi_delay_until_tick(uint32_t);
void furi_delay_us(uint32_t);
FuriEventFlag* furi_event_flag_alloc(void);
uint32_t furi_event_flag_clear(FuriEventFlag*, uint32_t);
void furi_event_flag_free(FuriEventFlag*);
uint32_t furi_event_flag_get(FuriEventFlag*);
uint32_t furi_event_flag_set(FuriEventFlag*, uint32_t);
uint32_t furi_event_flag_wait(FuriEventFlag*, uint32_t, uint32_t, uint32_t);
FuriEventLoop* furi_event_loop_alloc(void);
void furi_event_loop_free(FuriEventLoop*);
_Bool furi_event_loop_is_subscribed(FuriEventLoop*, FuriEventLoopObject*);
void furi_event_loop_pend_callback(FuriEventLoop*, FuriEventLoopPendingCallback, void*);
void furi_event_loop_run(FuriEventLoop*);
void furi_event_loop_stop(FuriEventLoop*);
void furi_event_loop_subscribe_event_flag(FuriEventLoop*, FuriEventFlag*, FuriEventLoopEvent, FuriEventLoopEventCallback, void*);
void furi_event_loop_subscribe_message_queue(FuriEventLoop*, FuriMessageQueue*, FuriEventLoopEvent, FuriEventLoopEventCallback, void*);
void furi_event_loop_subscribe_mutex(FuriEventLoop*, FuriMutex*, FuriEventLoopEvent, FuriEventLoopEventCallback, void*);
void furi_event_loop_subscribe_semaphore(FuriEventLoop*, FuriSemaphore*, FuriEventLoopEvent, FuriEventLoopEventCallback, void*);
void furi_event_loop_subscribe_stream_buffer(FuriEventLoop*, FuriStreamBuffer*, FuriEventLoopEvent, FuriEventLoopEventCallback, void*);
void furi_event_loop_subscribe_thread_flags(FuriEventLoop*, FuriEventLoopThreadFlagsCallback, void*);
void furi_event_loop_tick_set(FuriEventLoop*, uint32_t, FuriEventLoopTickCallback, void*);
FuriEventLoopTimer* furi_event_loop_timer_alloc(FuriEventLoop*, FuriEventLoopTimerCallback, FuriEventLoopTimerType, void*);
void furi_event_loop_timer_free(FuriEventLoopTimer*);
uint32_t furi_event_loop_timer_get_interval(const FuriEventLoopTimer*);
uint32_t furi_event_loop_timer_get_remaining_time(const FuriEventLoopTimer*);
_Bool furi_event_loop_timer_is_running(const FuriEventLoopTimer*);
void furi_event_loop_timer_restart(FuriEventLoopTimer*);
void furi_event_loop_timer_start(FuriEventLoopTimer*, uint32_t);
void furi_event_loop_timer_stop(FuriEventLoopTimer*);
void furi_event_loop_unsubscribe(FuriEventLoop*, FuriEventLoopObject*);
void furi_event_loop_unsubscribe_thread_flags(FuriEventLoop*);
uint32_t furi_get_tick(void);
uint32_t furi_kernel_get_tick_frequency(void);
_Bool furi_kernel_is_irq_or_masked(void);
_Bool furi_kernel_is_running(void);
int32_t furi_kernel_lock(void);
int32_t furi_kernel_restore_lock(int32_t);
int32_t furi_kernel_unlock(void);
_Bool furi_log_add_handler(FuriLogHandler);
FuriLogLevel furi_log_get_level(void);
_Bool furi_log_level_from_string(const char*, FuriLogLevel*);
_Bool furi_log_level_to_string(FuriLogLevel, const char**);
void furi_log_print_format(FuriLogLevel, const char*, const char*, ...);
void furi_log_print_raw_format(FuriLogLevel, const char*, ...);
void furi_log_puts(const char*);
_Bool furi_log_remove_handler(FuriLogHandler);
void furi_log_set_level(FuriLogLevel);
void furi_log_tx(const uint8_t*, size_t);
FuriMessageQueue* furi_message_queue_alloc(uint32_t, uint32_t);
void furi_message_queue_free(FuriMessageQueue*);
FuriStatus furi_message_queue_get(FuriMessageQueue*, void*, uint32_t);
uint32_t furi_message_queue_get_capacity(FuriMessageQueue*);
uint32_t furi_message_queue_get_count(FuriMessageQueue*);
uint32_t furi_message_queue_get_message_size(FuriMessageQueue*);
uint32_t furi_message_queue_get_space(FuriMessageQueue*);
FuriStatus furi_message_queue_put(FuriMessageQueue*, const void*, uint32_t);
FuriStatus furi_message_queue_reset(FuriMessageQueue*);
uint32_t furi_ms_to_ticks(uint32_t);
FuriStatus furi_mutex_acquire(FuriMutex*, uint32_t);
FuriMutex* furi_mutex_alloc(FuriMutexType);
void furi_mutex_free(FuriMutex*);
FuriThreadId furi_mutex_get_owner(FuriMutex*);
FuriStatus furi_mutex_release(FuriMutex*);
FuriPubSub* furi_pubsub_alloc(void);
void furi_pubsub_free(FuriPubSub*);
void furi_pubsub_publish(FuriPubSub*, void*);
FuriPubSubSubscription* furi_pubsub_subscribe(FuriPubSub*, FuriPubSubCallback, void*);
void furi_pubsub_unsubscribe(FuriPubSub*, FuriPubSubSubscription*);
void furi_record_close(const char*);
void furi_record_create(const char*, void*);
_Bool furi_record_destroy(const char*);
_Bool furi_record_exists(const char*);
void* furi_record_open(const char*);
void furi_run(void);
FuriStatus furi_semaphore_acquire(FuriSemaphore*, uint32_t);
FuriSemaphore* furi_semaphore_alloc(uint32_t, uint32_t);
void furi_semaphore_free(FuriSemaphore*);
uint32_t furi_semaphore_get_count(FuriSemaphore*);
uint32_t furi_semaphore_get_space(FuriSemaphore*);
FuriStatus furi_semaphore_release(FuriSemaphore*);
FuriStreamBuffer* furi_stream_buffer_alloc(size_t, size_t);
size_t furi_stream_buffer_bytes_available(FuriStreamBuffer*);
void furi_stream_buffer_free(FuriStreamBuffer*);
_Bool furi_stream_buffer_is_empty(FuriStreamBuffer*);
_Bool furi_stream_buffer_is_full(FuriStreamBuffer*);
size_t furi_stream_buffer_receive(FuriStreamBuffer*, void*, size_t, uint32_t);
FuriStatus furi_stream_buffer_reset(FuriStreamBuffer*);
size_t furi_stream_buffer_send(FuriStreamBuffer*, const void*, size_t, uint32_t);
size_t furi_stream_buffer_spaces_available(FuriStreamBuffer*);
size_t furi_stream_get_trigger_level(FuriStreamBuffer*);
_Bool furi_stream_set_trigger_level(FuriStreamBuffer*, size_t);
FuriTimer* furi_timer_alloc(FuriTimerCallback, FuriTimerType, void*);
void furi_timer_flush(void);
void furi_timer_free(FuriTimer*);
uint32_t furi_timer_get_expire_time(FuriTimer*);
uint32_t furi_timer_is_running(FuriTimer*);
void furi_timer_pending_callback(FuriTimerPendigCallback, void*, uint32_t);
FuriStatus furi_timer_restart(FuriTimer*, uint32_t);
void furi_timer_set_thread_priority(FuriTimerThreadPriority);
FuriStatus furi_timer_start(FuriTimer*, uint32_t);
FuriStatus furi_timer_stop(FuriTimer*);
```

### furi_hal (431)

```c
FuriHalAdcHandle* furi_hal_adc_acquire(void);
void furi_hal_adc_configure(FuriHalAdcHandle*);
void furi_hal_adc_configure_ex(FuriHalAdcHandle*, FuriHalAdcScale, FuriHalAdcClock, FuriHalAdcOversample, FuriHalAdcSamplingTime);
float furi_hal_adc_convert_temp(FuriHalAdcHandle*, uint16_t);
float furi_hal_adc_convert_to_voltage(FuriHalAdcHandle*, uint16_t);
float furi_hal_adc_convert_vbat(FuriHalAdcHandle*, uint16_t);
float furi_hal_adc_convert_vref(FuriHalAdcHandle*, uint16_t);
void furi_hal_adc_init(void);
uint16_t furi_hal_adc_read(FuriHalAdcHandle*, FuriHalAdcChannel);
void furi_hal_adc_release(FuriHalAdcHandle*);
FuriHalBleProfileBase* furi_hal_bt_change_app(const FuriHalBleProfileTemplate*, FuriHalBleProfileParams, const GapRootSecurityKeys*, GapEventCallback, void*);
_Bool furi_hal_bt_check_profile_type(FuriHalBleProfileBase*, const FuriHalBleProfileTemplate*);
_Bool furi_hal_bt_clear_white_list(void);
void furi_hal_bt_dump_state(FuriString*);
_Bool furi_hal_bt_ensure_c2_mode(BleGlueC2Mode);
const GapExtraBeaconConfig* furi_hal_bt_extra_beacon_get_config(void);
uint8_t furi_hal_bt_extra_beacon_get_data(uint8_t*);
_Bool furi_hal_bt_extra_beacon_is_active(void);
_Bool furi_hal_bt_extra_beacon_set_config(const GapExtraBeaconConfig*);
_Bool furi_hal_bt_extra_beacon_set_data(const uint8_t*, uint8_t);
_Bool furi_hal_bt_extra_beacon_start(void);
_Bool furi_hal_bt_extra_beacon_stop(void);
void furi_hal_bt_get_key_storage_buff(uint8_t**, uint16_t*);
FuriHalBtStack furi_hal_bt_get_radio_stack(void);
float furi_hal_bt_get_rssi(void);
uint32_t furi_hal_bt_get_transmitted_packets(void);
_Bool furi_hal_bt_is_active(void);
_Bool furi_hal_bt_is_alive(void);
_Bool furi_hal_bt_is_gatt_gap_supported(void);
_Bool furi_hal_bt_is_testing_supported(void);
void furi_hal_bt_lock_core2(void);
void furi_hal_bt_nvm_sram_sem_acquire(void);
void furi_hal_bt_nvm_sram_sem_release(void);
void furi_hal_bt_reinit(void);
void furi_hal_bt_set_key_storage_change_callback(BleGlueKeyStorageChangedCallback, void*);
void furi_hal_bt_start_advertising(void);
FuriHalBleProfileBase* furi_hal_bt_start_app(const FuriHalBleProfileTemplate*, FuriHalBleProfileParams, const GapRootSecurityKeys*, GapEventCallback, void*);
void furi_hal_bt_start_packet_rx(uint8_t, uint8_t);
void furi_hal_bt_start_packet_tx(uint8_t, uint8_t, uint8_t);
_Bool furi_hal_bt_start_radio_stack(void);
void furi_hal_bt_start_rx(uint8_t);
void furi_hal_bt_start_tone_tx(uint8_t, uint8_t);
void furi_hal_bt_stop_advertising(void);
uint16_t furi_hal_bt_stop_packet_test(void);
void furi_hal_bt_stop_rx(void);
void furi_hal_bt_stop_tone_tx(void);
void furi_hal_bt_unlock_core2(void);
void furi_hal_bt_update_battery_level(uint8_t);
void furi_hal_bt_update_power_state(_Bool);
void furi_hal_bus_deinit_early(void);
void furi_hal_bus_disable(FuriHalBus);
void furi_hal_bus_enable(FuriHalBus);
void furi_hal_bus_init_early(void);
_Bool furi_hal_bus_is_enabled(FuriHalBus);
void furi_hal_bus_reset(FuriHalBus);
uint8_t furi_hal_cdc_get_ctrl_line_state(uint8_t);
usb_cdc_line_coding* furi_hal_cdc_get_port_settings(uint8_t);
int32_t furi_hal_cdc_receive(uint8_t, uint8_t*, uint16_t);
void furi_hal_cdc_send(uint8_t, uint8_t*, uint16_t);
void furi_hal_cdc_set_callbacks(uint8_t, CdcCallbacks*, void*);
void furi_hal_clock_mco_disable(void);
void furi_hal_clock_mco_enable(FuriHalClockMcoSourceId, FuriHalClockMcoDivisorId);
void furi_hal_cortex_comp_enable(FuriHalCortexComp, FuriHalCortexCompFunction, uint32_t, uint32_t, FuriHalCortexCompSize);
void furi_hal_cortex_comp_reset(FuriHalCortexComp);
void furi_hal_cortex_delay_us(uint32_t);
uint32_t furi_hal_cortex_instructions_per_microsecond(void);
FuriHalCortexTimer furi_hal_cortex_timer_get(uint32_t);
_Bool furi_hal_cortex_timer_is_expired(FuriHalCortexTimer);
void furi_hal_cortex_timer_wait(FuriHalCortexTimer);
_Bool furi_hal_crypto_ctr(const uint8_t*, const uint8_t*, const uint8_t*, uint8_t*, size_t);
_Bool furi_hal_crypto_decrypt(const uint8_t*, uint8_t*, size_t);
_Bool furi_hal_crypto_enclave_ensure_key(uint8_t);
_Bool furi_hal_crypto_enclave_load_key(uint8_t, const uint8_t*);
_Bool furi_hal_crypto_enclave_store_key(FuriHalCryptoKey*, uint8_t*);
_Bool furi_hal_crypto_enclave_unload_key(uint8_t);
_Bool furi_hal_crypto_enclave_verify(uint8_t*, uint8_t*);
_Bool furi_hal_crypto_encrypt(const uint8_t*, uint8_t*, size_t);
_Bool furi_hal_crypto_gcm(const uint8_t*, const uint8_t*, const uint8_t*, size_t, const uint8_t*, uint8_t*, size_t, uint8_t*, _Bool);
FuriHalCryptoGCMState furi_hal_crypto_gcm_decrypt_and_verify(const uint8_t*, const uint8_t*, const uint8_t*, size_t, const uint8_t*, uint8_t*, size_t, const uint8_t*);
FuriHalCryptoGCMState furi_hal_crypto_gcm_encrypt_and_tag(const uint8_t*, const uint8_t*, const uint8_t*, size_t, const uint8_t*, uint8_t*, size_t, uint8_t*);
_Bool furi_hal_crypto_load_key(const uint8_t*, const uint8_t*);
_Bool furi_hal_crypto_unload_key(void);
void furi_hal_debug_disable(void);
void furi_hal_debug_enable(void);
_Bool furi_hal_debug_is_gdb_session_active(void);
void furi_hal_dma_deinit_early(void);
void furi_hal_dma_init_early(void);
const void* furi_hal_flash_get_free_end_address(void);
const void* furi_hal_flash_get_free_start_address(void);
size_t furi_hal_flash_get_page_size(void);
void furi_hal_gpio_add_int_callback(const GpioPin*, GpioExtiCallback, void*);
void furi_hal_gpio_disable_int_callback(const GpioPin*);
void furi_hal_gpio_enable_int_callback(const GpioPin*);
void furi_hal_gpio_init(const GpioPin*, const GpioMode, const GpioPull, const GpioSpeed);
void furi_hal_gpio_init_ex(const GpioPin*, const GpioMode, const GpioPull, const GpioSpeed, const GpioAltFn);
void furi_hal_gpio_init_simple(const GpioPin*, const GpioMode);
void furi_hal_gpio_remove_int_callback(const GpioPin*);
_Bool furi_hal_hid_consumer_key_press(uint16_t);
_Bool furi_hal_hid_consumer_key_release(uint16_t);
_Bool furi_hal_hid_consumer_key_release_all(void);
uint8_t furi_hal_hid_get_led_state(void);
_Bool furi_hal_hid_is_connected(void);
_Bool furi_hal_hid_kb_press(uint16_t);
_Bool furi_hal_hid_kb_release(uint16_t);
_Bool furi_hal_hid_kb_release_all(void);
_Bool furi_hal_hid_mouse_move(int8_t, int8_t);
_Bool furi_hal_hid_mouse_press(uint8_t);
_Bool furi_hal_hid_mouse_release(uint8_t);
_Bool furi_hal_hid_mouse_scroll(int8_t);
void furi_hal_hid_set_state_callback(HidStateCallback, void*);
uint32_t furi_hal_hid_u2f_get_request(uint8_t*);
_Bool furi_hal_hid_u2f_is_connected(void);
void furi_hal_hid_u2f_send_response(uint8_t*, uint8_t);
void furi_hal_hid_u2f_set_callback(HidU2fCallback, void*);
void furi_hal_i2c_acquire(const FuriHalI2cBusHandle*);
_Bool furi_hal_i2c_is_device_ready(const FuriHalI2cBusHandle*, uint8_t, uint32_t);
_Bool furi_hal_i2c_read_mem(const FuriHalI2cBusHandle*, uint8_t, uint8_t, uint8_t*, size_t, uint32_t);
_Bool furi_hal_i2c_read_reg_16(const FuriHalI2cBusHandle*, uint8_t, uint8_t, uint16_t*, uint32_t);
_Bool furi_hal_i2c_read_reg_8(const FuriHalI2cBusHandle*, uint8_t, uint8_t, uint8_t*, uint32_t);
void furi_hal_i2c_release(const FuriHalI2cBusHandle*);
_Bool furi_hal_i2c_rx(const FuriHalI2cBusHandle*, uint8_t, uint8_t*, size_t, uint32_t);
_Bool furi_hal_i2c_rx_ext(const FuriHalI2cBusHandle*, uint16_t, _Bool, uint8_t*, size_t, FuriHalI2cBegin, FuriHalI2cEnd, uint32_t);
_Bool furi_hal_i2c_trx(const FuriHalI2cBusHandle*, uint8_t, const uint8_t*, size_t, uint8_t*, size_t, uint32_t);
_Bool furi_hal_i2c_tx(const FuriHalI2cBusHandle*, uint8_t, const uint8_t*, size_t, uint32_t);
_Bool furi_hal_i2c_tx_ext(const FuriHalI2cBusHandle*, uint16_t, _Bool, const uint8_t*, size_t, FuriHalI2cBegin, FuriHalI2cEnd, uint32_t);
_Bool furi_hal_i2c_write_mem(const FuriHalI2cBusHandle*, uint8_t, uint8_t, const uint8_t*, size_t, uint32_t);
_Bool furi_hal_i2c_write_reg_16(const FuriHalI2cBusHandle*, uint8_t, uint8_t, uint16_t, uint32_t);
_Bool furi_hal_i2c_write_reg_8(const FuriHalI2cBusHandle*, uint8_t, uint8_t, uint8_t, uint32_t);
void furi_hal_ibutton_emulate_set_next(uint32_t);
void furi_hal_ibutton_emulate_start(uint32_t, FuriHalIbuttonEmulateCallback, void*);
void furi_hal_ibutton_emulate_stop(void);
void furi_hal_ibutton_pin_configure(void);
void furi_hal_ibutton_pin_reset(void);
void furi_hal_ibutton_pin_write(const _Bool);
void furi_hal_info_get(PropertyValueCallback, char, void*);
void furi_hal_info_get_api_version(uint16_t*, uint16_t*);
void furi_hal_infrared_async_rx_set_capture_isr_callback(FuriHalInfraredRxCaptureCallback, void*);
void furi_hal_infrared_async_rx_set_timeout(uint32_t);
void furi_hal_infrared_async_rx_set_timeout_isr_callback(FuriHalInfraredRxTimeoutCallback, void*);
void furi_hal_infrared_async_rx_start(void);
void furi_hal_infrared_async_rx_stop(void);
void furi_hal_infrared_async_tx_set_data_isr_callback(FuriHalInfraredTxGetDataISRCallback, void*);
void furi_hal_infrared_async_tx_set_signal_sent_isr_callback(FuriHalInfraredTxSignalSentISRCallback, void*);
void furi_hal_infrared_async_tx_start(uint32_t, float);
void furi_hal_infrared_async_tx_stop(void);
void furi_hal_infrared_async_tx_wait_termination(void);
FuriHalInfraredTxPin furi_hal_infrared_detect_tx_output(void);
_Bool furi_hal_infrared_is_busy(void);
void furi_hal_infrared_set_tx_output(FuriHalInfraredTxPin);
const char* furi_hal_interrupt_get_name(uint8_t);
uint32_t furi_hal_interrupt_get_time_in_isr_total(void);
void furi_hal_interrupt_set_isr(FuriHalInterruptId, FuriHalInterruptISR, void*);
void furi_hal_interrupt_set_isr_ex(FuriHalInterruptId, FuriHalInterruptPriority, FuriHalInterruptISR, void*);
void furi_hal_light_blink_set_color(Light);
void furi_hal_light_blink_start(Light, uint8_t, uint16_t, uint16_t);
void furi_hal_light_blink_stop(void);
void furi_hal_light_sequence(const char*);
void furi_hal_light_set(Light, uint8_t);
void* furi_hal_memory_alloc(size_t);
size_t furi_hal_memory_get_free(void);
void furi_hal_memory_init(void);
size_t furi_hal_memory_max_pool_block(void);
void furi_hal_mpu_disable(void);
void furi_hal_mpu_enable(void);
void furi_hal_mpu_protect_disable(FuriHalMpuRegion);
void furi_hal_mpu_protect_no_access(FuriHalMpuRegion, uint32_t, FuriHalMPURegionSize);
void furi_hal_mpu_protect_read_only(FuriHalMpuRegion, uint32_t, FuriHalMPURegionSize);
FuriHalNfcError furi_hal_nfc_abort(void);
FuriHalNfcError furi_hal_nfc_acquire(void);
FuriHalNfcError furi_hal_nfc_event_start(void);
FuriHalNfcError furi_hal_nfc_event_stop(void);
FuriHalNfcError furi_hal_nfc_felica_listener_set_sensf_res_data(const uint8_t*, const uint8_t, const uint8_t*, const uint8_t, const uint16_t);
FuriHalNfcError furi_hal_nfc_field_detect_start(void);
FuriHalNfcError furi_hal_nfc_field_detect_stop(void);
_Bool furi_hal_nfc_field_is_present(void);
FuriHalNfcError furi_hal_nfc_init(void);
FuriHalNfcError furi_hal_nfc_is_hal_ready(void);
FuriHalNfcError furi_hal_nfc_iso14443a_listener_set_col_res_data(uint8_t*, uint8_t, uint8_t*, uint8_t);
FuriHalNfcError furi_hal_nfc_iso14443a_listener_tx_custom_parity(const uint8_t*, const uint8_t*, size_t);
FuriHalNfcError furi_hal_nfc_iso14443a_poller_trx_short_frame(FuriHalNfcaShortFrame);
FuriHalNfcError furi_hal_nfc_iso14443a_poller_tx_custom_parity(const uint8_t*, size_t);
FuriHalNfcError furi_hal_nfc_iso14443a_rx_sdd_frame(uint8_t*, size_t, size_t*);
FuriHalNfcError furi_hal_nfc_iso14443a_tx_sdd_frame(const uint8_t*, size_t);
FuriHalNfcError furi_hal_nfc_iso15693_listener_tx_sof(void);
FuriHalNfcError furi_hal_nfc_listener_enable_rx(void);
FuriHalNfcError furi_hal_nfc_listener_idle(void);
FuriHalNfcError furi_hal_nfc_listener_rx(uint8_t*, size_t, size_t*);
FuriHalNfcError furi_hal_nfc_listener_sleep(void);
FuriHalNfcError furi_hal_nfc_listener_tx(const uint8_t*, size_t);
FuriHalNfcEvent furi_hal_nfc_listener_wait_event(uint32_t);
FuriHalNfcError furi_hal_nfc_low_power_mode_start(void);
FuriHalNfcError furi_hal_nfc_low_power_mode_stop(void);
FuriHalNfcError furi_hal_nfc_poller_field_on(void);
FuriHalNfcError furi_hal_nfc_poller_rx(uint8_t*, size_t, size_t*);
FuriHalNfcError furi_hal_nfc_poller_tx(const uint8_t*, size_t);
FuriHalNfcEvent furi_hal_nfc_poller_wait_event(uint32_t);
FuriHalNfcError furi_hal_nfc_release(void);
FuriHalNfcError furi_hal_nfc_reset_mode(void);
FuriHalNfcError furi_hal_nfc_set_mode(FuriHalNfcMode, FuriHalNfcTech);
_Bool furi_hal_nfc_timer_block_tx_is_running(void);
void furi_hal_nfc_timer_block_tx_start(uint32_t);
void furi_hal_nfc_timer_block_tx_start_us(uint32_t);
void furi_hal_nfc_timer_block_tx_stop(void);
void furi_hal_nfc_timer_fwt_start(uint32_t);
void furi_hal_nfc_timer_fwt_stop(void);
FuriHalNfcError furi_hal_nfc_trx_reset(void);
void furi_hal_os_tick(void);
_Bool furi_hal_power_check_otg_fault(void);
void furi_hal_power_check_otg_status(void);
void furi_hal_power_debug_get(PropertyValueCallback, void*);
void furi_hal_power_disable_external_3_3v(void);
void furi_hal_power_disable_otg(void);
void furi_hal_power_enable_external_3_3v(void);
_Bool furi_hal_power_enable_otg(void);
_Bool furi_hal_power_gauge_is_ok(void);
uint8_t furi_hal_power_get_bat_health_pct(void);
float furi_hal_power_get_battery_charge_voltage_limit(void);
float furi_hal_power_get_battery_current(FuriHalPowerIC);
uint32_t furi_hal_power_get_battery_design_capacity(void);
uint32_t furi_hal_power_get_battery_full_capacity(void);
uint32_t furi_hal_power_get_battery_remaining_capacity(void);
float furi_hal_power_get_battery_temperature(FuriHalPowerIC);
float furi_hal_power_get_battery_voltage(FuriHalPowerIC);
uint8_t furi_hal_power_get_pct(void);
float furi_hal_power_get_usb_voltage(void);
void furi_hal_power_info_get(PropertyValueCallback, char, void*);
void furi_hal_power_insomnia_enter(void);
void furi_hal_power_insomnia_exit(void);
_Bool furi_hal_power_is_charging(void);
_Bool furi_hal_power_is_charging_done(void);
_Bool furi_hal_power_is_otg_enabled(void);
_Bool furi_hal_power_is_shutdown_requested(void);
void furi_hal_power_off(void);
void furi_hal_power_reset(void);
void furi_hal_power_set_battery_charge_voltage_limit(float);
void furi_hal_power_shutdown(void);
void furi_hal_power_sleep(void);
_Bool furi_hal_power_sleep_available(void);
void furi_hal_power_suppress_charge_enter(void);
void furi_hal_power_suppress_charge_exit(void);
_Bool furi_hal_pwm_is_running(FuriHalPwmOutputId);
void furi_hal_pwm_set_params(FuriHalPwmOutputId, uint32_t, uint8_t);
void furi_hal_pwm_start(FuriHalPwmOutputId, uint32_t, uint8_t);
void furi_hal_pwm_stop(FuriHalPwmOutputId);
void furi_hal_random_fill_buf(uint8_t*, uint32_t);
uint32_t furi_hal_random_get(void);
void furi_hal_random_init(void);
const FuriHalRegion* furi_hal_region_get(void);
const FuriHalRegionBand* furi_hal_region_get_band(uint32_t);
const char* furi_hal_region_get_name(void);
_Bool furi_hal_region_is_frequency_allowed(uint32_t);
_Bool furi_hal_region_is_provisioned(void);
void furi_hal_region_set(FuriHalRegion*);
int32_t furi_hal_resources_get_ext_pin_number(const GpioPin*);
const GpioPinRecord* furi_hal_resources_pin_by_name(const char*);
const GpioPinRecord* furi_hal_resources_pin_by_number(uint8_t);
void furi_hal_rfid_comp_set_callback(FuriHalRfidCompCallback, void*);
void furi_hal_rfid_comp_start(void);
void furi_hal_rfid_comp_stop(void);
void furi_hal_rfid_field_detect_start(void);
void furi_hal_rfid_field_detect_stop(void);
_Bool furi_hal_rfid_field_is_present(uint32_t*);
void furi_hal_rfid_pin_pull_pulldown(void);
void furi_hal_rfid_pin_pull_release(void);
void furi_hal_rfid_pins_reset(void);
void furi_hal_rfid_set_read_period(uint32_t);
void furi_hal_rfid_set_read_pulse(uint32_t);
void furi_hal_rfid_tim_emulate_dma_start(uint32_t*, uint32_t*, size_t, FuriHalRfidDMACallback, void*);
void furi_hal_rfid_tim_emulate_dma_stop(void);
void furi_hal_rfid_tim_read_capture_start(FuriHalRfidReadCaptureCallback, void*);
void furi_hal_rfid_tim_read_capture_stop(void);
void furi_hal_rfid_tim_read_continue(void);
void furi_hal_rfid_tim_read_pause(void);
void furi_hal_rfid_tim_read_start(float, float);
void furi_hal_rfid_tim_read_stop(void);
_Bool furi_hal_rtc_get_alarm(DateTime*);
FuriHalRtcBootMode furi_hal_rtc_get_boot_mode(void);
void furi_hal_rtc_get_datetime(DateTime*);
uint32_t furi_hal_rtc_get_fault_data(void);
FuriHalRtcHeapTrackMode furi_hal_rtc_get_heap_track_mode(void);
FuriHalRtcLocaleDateFormat furi_hal_rtc_get_locale_dateformat(void);
FuriHalRtcLocaleTimeFormat furi_hal_rtc_get_locale_timeformat(void);
FuriHalRtcLocaleUnits furi_hal_rtc_get_locale_units(void);
FuriHalRtcLogBaudRate furi_hal_rtc_get_log_baud_rate(void);
FuriHalRtcLogDevice furi_hal_rtc_get_log_device(void);
uint8_t furi_hal_rtc_get_log_level(void);
uint32_t furi_hal_rtc_get_pin_fails(void);
uint32_t furi_hal_rtc_get_register(FuriHalRtcRegister);
uint32_t furi_hal_rtc_get_timestamp(void);
_Bool furi_hal_rtc_is_flag_set(FuriHalRtcFlag);
void furi_hal_rtc_reset_flag(FuriHalRtcFlag);
void furi_hal_rtc_reset_registers(void);
void furi_hal_rtc_set_alarm(const DateTime*, _Bool);
void furi_hal_rtc_set_boot_mode(FuriHalRtcBootMode);
void furi_hal_rtc_set_datetime(DateTime*);
void furi_hal_rtc_set_fault_data(uint32_t);
void furi_hal_rtc_set_flag(FuriHalRtcFlag);
void furi_hal_rtc_set_heap_track_mode(FuriHalRtcHeapTrackMode);
void furi_hal_rtc_set_locale_dateformat(FuriHalRtcLocaleDateFormat);
void furi_hal_rtc_set_locale_timeformat(FuriHalRtcLocaleTimeFormat);
void furi_hal_rtc_set_locale_units(FuriHalRtcLocaleUnits);
void furi_hal_rtc_set_log_baud_rate(FuriHalRtcLogBaudRate);
void furi_hal_rtc_set_log_device(FuriHalRtcLogDevice);
void furi_hal_rtc_set_log_level(uint8_t);
void furi_hal_rtc_set_pin_fails(uint32_t);
void furi_hal_rtc_set_register(FuriHalRtcRegister, uint32_t);
void furi_hal_rtc_sync_shadow(void);
FuriStatus furi_hal_sd_get_card_state(void);
FuriStatus furi_hal_sd_info(FuriHalSdInfo*);
FuriStatus furi_hal_sd_init(_Bool);
_Bool furi_hal_sd_is_present(void);
uint8_t furi_hal_sd_max_mount_retry_count(void);
void furi_hal_sd_presence_init(void);
FuriStatus furi_hal_sd_read_blocks(uint32_t*, uint32_t, uint32_t);
FuriStatus furi_hal_sd_write_blocks(const uint32_t*, uint32_t, uint32_t);
uint8_t furi_hal_serial_async_rx(FuriHalSerialHandle*);
_Bool furi_hal_serial_async_rx_available(FuriHalSerialHandle*);
void furi_hal_serial_async_rx_start(FuriHalSerialHandle*, FuriHalSerialAsyncRxCallback, void*, _Bool);
void furi_hal_serial_async_rx_stop(FuriHalSerialHandle*);
void furi_hal_serial_configure_framing(FuriHalSerialHandle*, FuriHalSerialDataBits, FuriHalSerialParity, FuriHalSerialStopBits);
FuriHalSerialHandle* furi_hal_serial_control_acquire(FuriHalSerialId);
void furi_hal_serial_control_deinit(void);
void furi_hal_serial_control_init(void);
_Bool furi_hal_serial_control_is_busy(FuriHalSerialId);
void furi_hal_serial_control_release(FuriHalSerialHandle*);
void furi_hal_serial_control_set_expansion_callback(FuriHalSerialId, FuriHalSerialControlExpansionCallback, void*);
void furi_hal_serial_control_set_logging_config(FuriHalSerialId, uint32_t);
void furi_hal_serial_deinit(FuriHalSerialHandle*);
void furi_hal_serial_disable_direction(FuriHalSerialHandle*, FuriHalSerialDirection);
size_t furi_hal_serial_dma_rx(FuriHalSerialHandle*, uint8_t*, size_t);
void furi_hal_serial_dma_rx_start(FuriHalSerialHandle*, FuriHalSerialDmaRxCallback, void*, _Bool);
void furi_hal_serial_dma_rx_stop(FuriHalSerialHandle*);
void furi_hal_serial_enable_direction(FuriHalSerialHandle*, FuriHalSerialDirection);
const GpioPin* furi_hal_serial_get_gpio_pin(FuriHalSerialHandle*, FuriHalSerialDirection);
void furi_hal_serial_init(FuriHalSerialHandle*, uint32_t);
_Bool furi_hal_serial_is_baud_rate_supported(FuriHalSerialHandle*, uint32_t);
void furi_hal_serial_resume(FuriHalSerialHandle*);
void furi_hal_serial_set_br(FuriHalSerialHandle*, uint32_t);
void furi_hal_serial_suspend(FuriHalSerialHandle*);
void furi_hal_serial_tx(FuriHalSerialHandle*, const uint8_t*, size_t);
void furi_hal_serial_tx_wait_complete(FuriHalSerialHandle*);
_Bool furi_hal_speaker_acquire(uint32_t);
_Bool furi_hal_speaker_is_mine(void);
void furi_hal_speaker_release(void);
void furi_hal_speaker_set_volume(float);
void furi_hal_speaker_start(float, float);
void furi_hal_speaker_stop(void);
void furi_hal_spi_acquire(const FuriHalSpiBusHandle*);
void furi_hal_spi_bus_deinit(FuriHalSpiBus*);
void furi_hal_spi_bus_handle_deinit(const FuriHalSpiBusHandle*);
void furi_hal_spi_bus_handle_init(const FuriHalSpiBusHandle*);
void furi_hal_spi_bus_init(FuriHalSpiBus*);
_Bool furi_hal_spi_bus_rx(const FuriHalSpiBusHandle*, uint8_t*, size_t, uint32_t);
_Bool furi_hal_spi_bus_trx(const FuriHalSpiBusHandle*, const uint8_t*, uint8_t*, size_t, uint32_t);
_Bool furi_hal_spi_bus_trx_dma(const FuriHalSpiBusHandle*, uint8_t*, uint8_t*, size_t, uint32_t);
_Bool furi_hal_spi_bus_tx(const FuriHalSpiBusHandle*, const uint8_t*, size_t, uint32_t);
void furi_hal_spi_release(const FuriHalSpiBusHandle*);
SubGhzTx furi_hal_subghz_check_tx(uint32_t);
void furi_hal_subghz_flush_rx(void);
void furi_hal_subghz_flush_tx(void);
const GpioPin* furi_hal_subghz_get_data_gpio(void);
uint8_t furi_hal_subghz_get_lqi(void);
int32_t furi_hal_subghz_get_rolling_counter_mult(void);
float furi_hal_subghz_get_rssi(void);
void furi_hal_subghz_idle(void);
_Bool furi_hal_subghz_is_async_tx_complete(void);
_Bool furi_hal_subghz_is_frequency_valid(uint32_t);
_Bool furi_hal_subghz_is_rx_data_crc_valid(void);
_Bool furi_hal_subghz_is_tx_allowed(uint32_t);
void furi_hal_subghz_load_custom_preset(const uint8_t*);
void furi_hal_subghz_load_patable(const uint8_t[8]);
void furi_hal_subghz_load_registers(const uint8_t*);
void furi_hal_subghz_read_packet(uint8_t*, uint8_t*);
void furi_hal_subghz_reset(void);
void furi_hal_subghz_rx(void);
_Bool furi_hal_subghz_rx_pipe_not_empty(void);
void furi_hal_subghz_set_async_mirror_pin(const GpioPin*);
uint32_t furi_hal_subghz_set_frequency(uint32_t);
uint32_t furi_hal_subghz_set_frequency_and_path(uint32_t);
void furi_hal_subghz_set_path(FuriHalSubGhzPath);
void furi_hal_subghz_set_rolling_counter_mult(int32_t);
void furi_hal_subghz_shutdown(void);
void furi_hal_subghz_sleep(void);
void furi_hal_subghz_start_async_rx(FuriHalSubGhzCaptureCallback, void*);
_Bool furi_hal_subghz_start_async_tx(FuriHalSubGhzAsyncTxCallback, void*);
void furi_hal_subghz_stop_async_rx(void);
void furi_hal_subghz_stop_async_tx(void);
_Bool furi_hal_subghz_tx(void);
void furi_hal_subghz_write_packet(const uint8_t*, uint8_t);
void furi_hal_switch(void*);
void furi_hal_usb_ccid_insert_smartcard(void);
void furi_hal_usb_ccid_remove_smartcard(void);
void furi_hal_usb_ccid_set_callbacks(CcidCallbacks*, void*);
void furi_hal_usb_disable(void);
void furi_hal_usb_enable(void);
FuriHalUsbInterface* furi_hal_usb_get_config(void);
_Bool furi_hal_usb_is_locked(void);
void furi_hal_usb_lock(void);
void furi_hal_usb_reinit(void);
_Bool furi_hal_usb_set_config(FuriHalUsbInterface*, void*);
void furi_hal_usb_set_state_callback(FuriHalUsbStateCallback, void*);
void furi_hal_usb_unlock(void);
_Bool furi_hal_version_do_i_belong_here(void);
const char* furi_hal_version_get_ble_local_device_name_ptr(void);
const uint8_t* furi_hal_version_get_ble_mac(void);
const char* furi_hal_version_get_device_name_ptr(void);
const char* furi_hal_version_get_fcc_id(void);
const Version* furi_hal_version_get_firmware_version(void);
uint8_t furi_hal_version_get_hw_body(void);
FuriHalVersionColor furi_hal_version_get_hw_color(void);
uint8_t furi_hal_version_get_hw_connect(void);
FuriHalVersionDisplay furi_hal_version_get_hw_display(void);
FuriHalVersionRegion furi_hal_version_get_hw_region(void);
const char* furi_hal_version_get_hw_region_name(void);
const char* furi_hal_version_get_hw_region_name_otp(void);
FuriHalVersionRegion furi_hal_version_get_hw_region_otp(void);
uint8_t furi_hal_version_get_hw_target(void);
uint32_t furi_hal_version_get_hw_timestamp(void);
uint8_t furi_hal_version_get_hw_version(void);
const char* furi_hal_version_get_ic_id(void);
const char* furi_hal_version_get_mic_id(void);
const char* furi_hal_version_get_model_code(void);
const char* furi_hal_version_get_model_name(void);
const char* furi_hal_version_get_name_ptr(void);
const char* furi_hal_version_get_ncc_id(void);
FuriHalVersionOtpVersion furi_hal_version_get_otp_version(void);
const char* furi_hal_version_get_srrc_id(void);
const uint8_t* furi_hal_version_uid(void);
const uint8_t* furi_hal_version_uid_default(void);
size_t furi_hal_version_uid_size(void);
void furi_hal_vibro_on(_Bool);
```

### furi_string (56)

```c
FuriString* furi_string_alloc(void);
FuriString* furi_string_alloc_move(FuriString*);
FuriString* furi_string_alloc_printf(const char[], ...);
FuriString* furi_string_alloc_set(const FuriString*);
FuriString* furi_string_alloc_set_str(const char[]);
FuriString* furi_string_alloc_vprintf(const char[], va_list);
void furi_string_cat(FuriString*, const FuriString*);
int furi_string_cat_printf(FuriString*, const char[], ...);
void furi_string_cat_str(FuriString*, const char[]);
int furi_string_cat_vprintf(FuriString*, const char[], va_list);
int furi_string_cmp(const FuriString*, const FuriString*);
int furi_string_cmp_str(const FuriString*, const char[]);
int furi_string_cmpi(const FuriString*, const FuriString*);
int furi_string_cmpi_str(const FuriString*, const char[]);
_Bool furi_string_empty(const FuriString*);
_Bool furi_string_end_with(const FuriString*, const FuriString*);
_Bool furi_string_end_with_str(const FuriString*, const char[]);
_Bool furi_string_end_withi(const FuriString*, const FuriString*);
_Bool furi_string_end_withi_str(const FuriString*, const char[]);
_Bool furi_string_equal(const FuriString*, const FuriString*);
_Bool furi_string_equal_str(const FuriString*, const char[]);
void furi_string_free(FuriString*);
char furi_string_get_char(const FuriString*, size_t);
const char* furi_string_get_cstr(const FuriString*);
size_t furi_string_hash(const FuriString*);
void furi_string_left(FuriString*, size_t);
void furi_string_mid(FuriString*, size_t, size_t);
void furi_string_move(FuriString*, FuriString*);
int furi_string_printf(FuriString*, const char[], ...);
void furi_string_push_back(FuriString*, char);
size_t furi_string_replace(FuriString*, FuriString*, FuriString*, size_t);
void furi_string_replace_all(FuriString*, const FuriString*, const FuriString*);
void furi_string_replace_all_str(FuriString*, const char[], const char[]);
void furi_string_replace_at(FuriString*, size_t, size_t, const char[]);
size_t furi_string_replace_str(FuriString*, const char[], const char[], size_t);
void furi_string_reserve(FuriString*, size_t);
void furi_string_reset(FuriString*);
void furi_string_right(FuriString*, size_t);
size_t furi_string_search(const FuriString*, const FuriString*, size_t);
size_t furi_string_search_char(const FuriString*, char, size_t);
size_t furi_string_search_rchar(const FuriString*, char, size_t);
size_t furi_string_search_str(const FuriString*, const char[], size_t);
void furi_string_set(FuriString*, FuriString*);
void furi_string_set_char(FuriString*, size_t, const char);
void furi_string_set_n(FuriString*, const FuriString*, size_t, size_t);
void furi_string_set_str(FuriString*, const char[]);
void furi_string_set_strn(FuriString*, const char[], size_t);
size_t furi_string_size(const FuriString*);
_Bool furi_string_start_with(const FuriString*, const FuriString*);
_Bool furi_string_start_with_str(const FuriString*, const char[]);
void furi_string_swap(FuriString*, FuriString*);
void furi_string_trim(FuriString*, const char[]);
void furi_string_utf8_decode(char, FuriStringUTF8State*, FuriStringUnicodeValue*);
size_t furi_string_utf8_length(FuriString*);
void furi_string_utf8_push(FuriString*, FuriStringUnicodeValue);
int furi_string_vprintf(FuriString*, const char[], va_list);
```

### furi_thread (52)

```c
FuriThread* furi_thread_alloc(void);
FuriThread* furi_thread_alloc_ex(const char*, uint32_t, FuriThreadCallback, void*);
void furi_thread_enable_heap_trace(FuriThread*);
_Bool furi_thread_enumerate(FuriThreadList*);
uint32_t furi_thread_flags_clear(uint32_t);
uint32_t furi_thread_flags_get(void);
uint32_t furi_thread_flags_set(FuriThreadId, uint32_t);
uint32_t furi_thread_flags_wait(uint32_t, uint32_t, uint32_t);
void furi_thread_free(FuriThread*);
const char* furi_thread_get_appid(FuriThreadId);
FuriThread* furi_thread_get_current(void);
FuriThreadId furi_thread_get_current_id(void);
FuriThreadPriority furi_thread_get_current_priority(void);
size_t furi_thread_get_heap_size(FuriThread*);
FuriThreadId furi_thread_get_id(FuriThread*);
const char* furi_thread_get_name(FuriThreadId);
FuriThreadPriority furi_thread_get_priority(FuriThread*);
int32_t furi_thread_get_return_code(FuriThread*);
FuriThreadSignalCallback furi_thread_get_signal_callback(const FuriThread*);
uint32_t furi_thread_get_stack_space(FuriThreadId);
FuriThreadState furi_thread_get_state(FuriThread*);
void furi_thread_get_stdin_callback(FuriThreadStdinReadCallback*, void**);
void furi_thread_get_stdout_callback(FuriThreadStdoutWriteCallback*, void**);
_Bool furi_thread_is_suspended(FuriThreadId);
_Bool furi_thread_join(FuriThread*);
FuriThreadList* furi_thread_list_alloc(void);
void furi_thread_list_free(FuriThreadList*);
FuriThreadListItem* furi_thread_list_get_at(FuriThreadList*, size_t);
float furi_thread_list_get_isr_time(FuriThreadList*);
FuriThreadListItem* furi_thread_list_get_or_insert(FuriThreadList*, FuriThread*);
size_t furi_thread_list_size(FuriThreadList*);
void furi_thread_resume(FuriThreadId);
void furi_thread_set_appid(FuriThread*, const char*);
void furi_thread_set_callback(FuriThread*, FuriThreadCallback);
void furi_thread_set_context(FuriThread*, void*);
void furi_thread_set_current_priority(FuriThreadPriority);
void furi_thread_set_name(FuriThread*, const char*);
void furi_thread_set_priority(FuriThread*, FuriThreadPriority);
void furi_thread_set_signal_callback(FuriThread*, FuriThreadSignalCallback, void*);
void furi_thread_set_stack_size(FuriThread*, size_t);
void furi_thread_set_state_callback(FuriThread*, FuriThreadStateCallback);
void furi_thread_set_state_context(FuriThread*, void*);
void furi_thread_set_stdin_callback(FuriThreadStdinReadCallback, void*);
void furi_thread_set_stdout_callback(FuriThreadStdoutWriteCallback, void*);
_Bool furi_thread_signal(const FuriThread*, uint32_t, void*);
void furi_thread_start(FuriThread*);
size_t furi_thread_stdin_read(char*, size_t, FuriWait);
void furi_thread_stdin_unread(char*, size_t);
int32_t furi_thread_stdout_flush(void);
size_t furi_thread_stdout_write(const char*, size_t);
void furi_thread_suspend(FuriThreadId);
void furi_thread_yield(void);
```

### gui (13)

```c
void gui_add_framebuffer_callback(Gui*, GuiCanvasCommitCallback, void*);
void gui_add_view_port(Gui*, ViewPort*, GuiLayer);
Canvas* gui_direct_draw_acquire(Gui*);
void gui_direct_draw_release(Gui*);
size_t gui_get_framebuffer_size(const Gui*);
_Bool gui_is_lockdown(const Gui*);
void gui_remove_framebuffer_callback(Gui*, GuiCanvasCommitCallback, void*);
void gui_remove_view_port(Gui*, ViewPort*);
void gui_set_hide_statusbar(Gui*, _Bool);
void gui_set_lockdown(Gui*, _Bool);
void gui_set_lockdown_inhibit(Gui*, _Bool);
void gui_view_port_send_to_back(Gui*, ViewPort*);
void gui_view_port_send_to_front(Gui*, ViewPort*);
```

### hex (4)

```c
_Bool hex_char_to_hex_nibble(char, uint8_t*);
_Bool hex_char_to_uint8(char, char, uint8_t*);
_Bool hex_chars_to_uint64(const char*, uint64_t*);
_Bool hex_chars_to_uint8(const char*, uint8_t*);
```

### hsv2rgb (1)

```c
void hsv2rgb(const HsvColor*, RgbColor*);
```

### hsvcmp (1)

```c
int hsvcmp(const HsvColor*, const HsvColor*);
```

### ibutton (39)

```c
iButtonKey* ibutton_key_alloc(size_t);
void ibutton_key_free(iButtonKey*);
iButtonProtocolId ibutton_key_get_protocol_id(const iButtonKey*);
void ibutton_key_reset(iButtonKey*);
void ibutton_key_set_protocol_id(iButtonKey*, iButtonProtocolId);
iButtonProtocols* ibutton_protocols_alloc(void);
void ibutton_protocols_apply_edits(iButtonProtocols*, const iButtonKey*);
void ibutton_protocols_emulate_start(iButtonProtocols*, iButtonKey*);
void ibutton_protocols_emulate_stop(iButtonProtocols*, iButtonKey*);
void ibutton_protocols_free(iButtonProtocols*);
void ibutton_protocols_get_editable_data(iButtonProtocols*, const iButtonKey*, iButtonEditableData*);
uint32_t ibutton_protocols_get_features(iButtonProtocols*, iButtonProtocolId);
iButtonProtocolId ibutton_protocols_get_id_by_name(iButtonProtocols*, const char*);
const char* ibutton_protocols_get_manufacturer(iButtonProtocols*, iButtonProtocolId);
size_t ibutton_protocols_get_max_data_size(iButtonProtocols*);
const char* ibutton_protocols_get_name(iButtonProtocols*, iButtonProtocolId);
uint32_t ibutton_protocols_get_protocol_count(void);
_Bool ibutton_protocols_is_valid(iButtonProtocols*, const iButtonKey*);
_Bool ibutton_protocols_load(iButtonProtocols*, iButtonKey*, const char*);
_Bool ibutton_protocols_read(iButtonProtocols*, iButtonKey*);
void ibutton_protocols_render_brief_data(iButtonProtocols*, const iButtonKey*, FuriString*);
void ibutton_protocols_render_data(iButtonProtocols*, const iButtonKey*, FuriString*);
void ibutton_protocols_render_error(iButtonProtocols*, const iButtonKey*, FuriString*);
void ibutton_protocols_render_uid(iButtonProtocols*, const iButtonKey*, FuriString*);
_Bool ibutton_protocols_save(iButtonProtocols*, const iButtonKey*, const char*);
_Bool ibutton_protocols_write_copy(iButtonProtocols*, iButtonKey*);
_Bool ibutton_protocols_write_id(iButtonProtocols*, iButtonKey*);
iButtonWorker* ibutton_worker_alloc(iButtonProtocols*);
void ibutton_worker_emulate_set_callback(iButtonWorker*, iButtonWorkerEmulateCallback, void*);
void ibutton_worker_emulate_start(iButtonWorker*, iButtonKey*);
void ibutton_worker_free(iButtonWorker*);
void ibutton_worker_read_set_callback(iButtonWorker*, iButtonWorkerReadCallback, void*);
void ibutton_worker_read_start(iButtonWorker*, iButtonKey*);
void ibutton_worker_start_thread(iButtonWorker*);
void ibutton_worker_stop(iButtonWorker*);
void ibutton_worker_stop_thread(iButtonWorker*);
void ibutton_worker_write_copy_start(iButtonWorker*, iButtonKey*);
void ibutton_worker_write_id_start(iButtonWorker*, iButtonKey*);
void ibutton_worker_write_set_callback(iButtonWorker*, iButtonWorkerWriteCallback, void*);
```

### icon (13)

```c
IconAnimation* icon_animation_alloc(const Icon*);
void icon_animation_free(IconAnimation*);
uint8_t icon_animation_get_height(const IconAnimation*);
uint8_t icon_animation_get_width(const IconAnimation*);
_Bool icon_animation_is_last_frame(const IconAnimation*);
void icon_animation_set_update_callback(IconAnimation*, IconAnimationCallback, void*);
void icon_animation_start(IconAnimation*);
void icon_animation_stop(IconAnimation*);
const uint8_t* icon_get_data(const Icon*);
uint32_t icon_get_frame_count(const Icon*);
const uint8_t* icon_get_frame_data(const Icon*, uint32_t);
uint16_t icon_get_height(const Icon*);
uint16_t icon_get_width(const Icon*);
```

### infrared (38)

```c
InfraredDecoderHandler* infrared_alloc_decoder(void);
InfraredEncoderHandler* infrared_alloc_encoder(void);
const InfraredMessage* infrared_check_decoder_ready(InfraredDecoderHandler*);
const InfraredMessage* infrared_decode(InfraredDecoderHandler*, _Bool, uint32_t);
InfraredStatus infrared_encode(InfraredEncoderHandler*, uint32_t*, _Bool*);
void infrared_free_decoder(InfraredDecoderHandler*);
void infrared_free_encoder(InfraredEncoderHandler*);
uint8_t infrared_get_protocol_address_length(InfraredProtocol);
InfraredProtocol infrared_get_protocol_by_name(const char*);
uint8_t infrared_get_protocol_command_length(InfraredProtocol);
float infrared_get_protocol_duty_cycle(InfraredProtocol);
uint32_t infrared_get_protocol_frequency(InfraredProtocol);
size_t infrared_get_protocol_min_repeat_count(InfraredProtocol);
const char* infrared_get_protocol_name(InfraredProtocol);
_Bool infrared_is_protocol_valid(InfraredProtocol);
void infrared_reset_decoder(InfraredDecoderHandler*);
void infrared_reset_encoder(InfraredEncoderHandler*, const InfraredMessage*);
void infrared_send(const InfraredMessage*, int);
void infrared_send_raw(const uint32_t[], uint32_t, _Bool);
void infrared_send_raw_ext(const uint32_t[], uint32_t, _Bool, uint32_t, float);
InfraredWorker* infrared_worker_alloc(void);
void infrared_worker_free(InfraredWorker*);
const InfraredMessage* infrared_worker_get_decoded_signal(const InfraredWorkerSignal*);
void infrared_worker_get_raw_signal(const InfraredWorkerSignal*, const uint32_t**, size_t*);
void infrared_worker_rx_enable_blink_on_receiving(InfraredWorker*, _Bool);
void infrared_worker_rx_enable_signal_decoding(InfraredWorker*, _Bool);
void infrared_worker_rx_force_signal_decoding(InfraredWorker*, _Bool);
void infrared_worker_rx_set_received_signal_callback(InfraredWorker*, InfraredWorkerReceivedSignalCallback, void*);
void infrared_worker_rx_start(InfraredWorker*);
void infrared_worker_rx_stop(InfraredWorker*);
void infrared_worker_set_decoded_signal(InfraredWorker*, const InfraredMessage*);
void infrared_worker_set_raw_signal(InfraredWorker*, const uint32_t*, size_t, uint32_t, float);
_Bool infrared_worker_signal_is_decoded(const InfraredWorkerSignal*);
InfraredWorkerGetSignalResponse infrared_worker_tx_get_signal_steady_callback(void*, InfraredWorker*);
void infrared_worker_tx_set_get_signal_callback(InfraredWorker*, InfraredWorkerGetSignalCallback, void*);
void infrared_worker_tx_set_signal_sent_callback(InfraredWorker*, InfraredWorkerMessageSentCallback, void*);
void infrared_worker_tx_start(InfraredWorker*);
void infrared_worker_tx_stop(InfraredWorker*);
```

### input (2)

```c
const char* input_get_key_name(InputKey);
const char* input_get_type_name(InputType);
```

### iso13239 (3)

```c
void iso13239_crc_append(Iso13239CrcType, BitBuffer*);
_Bool iso13239_crc_check(Iso13239CrcType, const BitBuffer*);
void iso13239_crc_trim(BitBuffer*);
```

### iso14443 (91)

```c
Iso14443_3aData* iso14443_3a_alloc(void);
void iso14443_3a_copy(Iso14443_3aData*, const Iso14443_3aData*);
void iso14443_3a_free(Iso14443_3aData*);
void iso14443_3a_get_atqa(const Iso14443_3aData*, uint8_t[2]);
Iso14443_3aData* iso14443_3a_get_base_data(const Iso14443_3aData*);
uint32_t iso14443_3a_get_cuid(const Iso14443_3aData*);
const char* iso14443_3a_get_device_name(const Iso14443_3aData*, NfcDeviceNameType);
uint8_t iso14443_3a_get_sak(const Iso14443_3aData*);
const uint8_t* iso14443_3a_get_uid(const Iso14443_3aData*, size_t*);
_Bool iso14443_3a_is_equal(const Iso14443_3aData*, const Iso14443_3aData*);
Iso14443_3aError iso14443_3a_listener_send_standard_frame(Iso14443_3aListener*, const BitBuffer*);
Iso14443_3aError iso14443_3a_listener_tx(Iso14443_3aListener*, const BitBuffer*);
Iso14443_3aError iso14443_3a_listener_tx_with_custom_parity(Iso14443_3aListener*, const BitBuffer*);
_Bool iso14443_3a_load(Iso14443_3aData*, FlipperFormat*, uint32_t);
Iso14443_3aError iso14443_3a_poller_activate(Iso14443_3aPoller*, Iso14443_3aData*);
Iso14443_3aError iso14443_3a_poller_check_presence(Iso14443_3aPoller*);
Iso14443_3aError iso14443_3a_poller_halt(Iso14443_3aPoller*);
Iso14443_3aError iso14443_3a_poller_send_standard_frame(Iso14443_3aPoller*, const BitBuffer*, BitBuffer*, uint32_t);
Iso14443_3aError iso14443_3a_poller_sync_read(Nfc*, Iso14443_3aData*);
Iso14443_3aError iso14443_3a_poller_txrx(Iso14443_3aPoller*, const BitBuffer*, BitBuffer*, uint32_t);
Iso14443_3aError iso14443_3a_poller_txrx_custom_parity(Iso14443_3aPoller*, const BitBuffer*, BitBuffer*, uint32_t);
void iso14443_3a_reset(Iso14443_3aData*);
_Bool iso14443_3a_save(const Iso14443_3aData*, FlipperFormat*);
void iso14443_3a_set_atqa(Iso14443_3aData*, const uint8_t[2]);
void iso14443_3a_set_sak(Iso14443_3aData*, uint8_t);
_Bool iso14443_3a_set_uid(Iso14443_3aData*, const uint8_t*, size_t);
_Bool iso14443_3a_supports_iso14443_4(const Iso14443_3aData*);
_Bool iso14443_3a_verify(Iso14443_3aData*, const FuriString*);
Iso14443_3bData* iso14443_3b_alloc(void);
void iso14443_3b_copy(Iso14443_3bData*, const Iso14443_3bData*);
void iso14443_3b_free(Iso14443_3bData*);
const uint8_t* iso14443_3b_get_application_data(const Iso14443_3bData*, size_t*);
Iso14443_3bData* iso14443_3b_get_base_data(const Iso14443_3bData*);
const char* iso14443_3b_get_device_name(const Iso14443_3bData*, NfcDeviceNameType);
uint16_t iso14443_3b_get_frame_size_max(const Iso14443_3bData*);
uint32_t iso14443_3b_get_fwt_fc_max(const Iso14443_3bData*);
const uint8_t* iso14443_3b_get_uid(const Iso14443_3bData*, size_t*);
_Bool iso14443_3b_is_equal(const Iso14443_3bData*, const Iso14443_3bData*);
_Bool iso14443_3b_load(Iso14443_3bData*, FlipperFormat*, uint32_t);
Iso14443_3bError iso14443_3b_poller_activate(Iso14443_3bPoller*, Iso14443_3bData*);
Iso14443_3bError iso14443_3b_poller_halt(Iso14443_3bPoller*);
Iso14443_3bError iso14443_3b_poller_send_frame(Iso14443_3bPoller*, const BitBuffer*, BitBuffer*);
void iso14443_3b_reset(Iso14443_3bData*);
_Bool iso14443_3b_save(const Iso14443_3bData*, FlipperFormat*);
_Bool iso14443_3b_set_uid(Iso14443_3bData*, const uint8_t*, size_t);
_Bool iso14443_3b_supports_bit_rate(const Iso14443_3bData*, Iso14443_3bBitRate);
_Bool iso14443_3b_supports_frame_option(const Iso14443_3bData*, Iso14443_3bFrameOption);
_Bool iso14443_3b_supports_iso14443_4(const Iso14443_3bData*);
_Bool iso14443_3b_verify(Iso14443_3bData*, const FuriString*);
Iso14443_4aData* iso14443_4a_alloc(void);
void iso14443_4a_copy(Iso14443_4aData*, const Iso14443_4aData*);
void iso14443_4a_free(Iso14443_4aData*);
Iso14443_3aData* iso14443_4a_get_base_data(const Iso14443_4aData*);
const char* iso14443_4a_get_device_name(const Iso14443_4aData*, NfcDeviceNameType);
uint16_t iso14443_4a_get_frame_size_max(const Iso14443_4aData*);
uint32_t iso14443_4a_get_fwt_fc_max(const Iso14443_4aData*);
const uint8_t* iso14443_4a_get_historical_bytes(const Iso14443_4aData*, uint32_t*);
const uint8_t* iso14443_4a_get_uid(const Iso14443_4aData*, size_t*);
_Bool iso14443_4a_is_equal(const Iso14443_4aData*, const Iso14443_4aData*);
Iso14443_4aError iso14443_4a_listener_send_block(Iso14443_4aListener*, const BitBuffer*);
_Bool iso14443_4a_load(Iso14443_4aData*, FlipperFormat*, uint32_t);
Iso14443_4aError iso14443_4a_poller_halt(Iso14443_4aPoller*);
Iso14443_4aError iso14443_4a_poller_read_ats(Iso14443_4aPoller*, Iso14443_4aAtsData*);
Iso14443_4aError iso14443_4a_poller_send_block(Iso14443_4aPoller*, const BitBuffer*, BitBuffer*);
Iso14443_4aError iso14443_4a_poller_send_block_pwt_ext(Iso14443_4aPoller*, const BitBuffer*, BitBuffer*);
Iso14443_4aError iso14443_4a_poller_send_chain_block(Iso14443_4aPoller*, const BitBuffer*, BitBuffer*);
Iso14443_4aError iso14443_4a_poller_send_receive_ready_block(Iso14443_4aPoller*, _Bool, const BitBuffer*, BitBuffer*);
Iso14443_4aError iso14443_4a_poller_send_supervisory_block(Iso14443_4aPoller*, _Bool, const BitBuffer*, BitBuffer*);
void iso14443_4a_reset(Iso14443_4aData*);
_Bool iso14443_4a_save(const Iso14443_4aData*, FlipperFormat*);
_Bool iso14443_4a_set_uid(Iso14443_4aData*, const uint8_t*, size_t);
_Bool iso14443_4a_supports_bit_rate(const Iso14443_4aData*, Iso14443_4aBitRate);
_Bool iso14443_4a_supports_frame_option(const Iso14443_4aData*, Iso14443_4aFrameOption);
_Bool iso14443_4a_verify(Iso14443_4aData*, const FuriString*);
Iso14443_4bData* iso14443_4b_alloc(void);
void iso14443_4b_copy(Iso14443_4bData*, const Iso14443_4bData*);
void iso14443_4b_free(Iso14443_4bData*);
Iso14443_3bData* iso14443_4b_get_base_data(const Iso14443_4bData*);
const char* iso14443_4b_get_device_name(const Iso14443_4bData*, NfcDeviceNameType);
const uint8_t* iso14443_4b_get_uid(const Iso14443_4bData*, size_t*);
_Bool iso14443_4b_is_equal(const Iso14443_4bData*, const Iso14443_4bData*);
_Bool iso14443_4b_load(Iso14443_4bData*, FlipperFormat*, uint32_t);
Iso14443_4bError iso14443_4b_poller_halt(Iso14443_4bPoller*);
Iso14443_4bError iso14443_4b_poller_send_block(Iso14443_4bPoller*, const BitBuffer*, BitBuffer*);
void iso14443_4b_reset(Iso14443_4bData*);
_Bool iso14443_4b_save(const Iso14443_4bData*, FlipperFormat*);
_Bool iso14443_4b_set_uid(Iso14443_4bData*, const uint8_t*, size_t);
_Bool iso14443_4b_verify(Iso14443_4bData*, const FuriString*);
void iso14443_crc_append(Iso14443CrcType, BitBuffer*);
_Bool iso14443_crc_check(Iso14443CrcType, const BitBuffer*);
void iso14443_crc_trim(BitBuffer*);
```

### iso15693 (27)

```c
Iso15693_3Data* iso15693_3_alloc(void);
void iso15693_3_copy(Iso15693_3Data*, const Iso15693_3Data*);
void iso15693_3_free(Iso15693_3Data*);
Iso15693_3Data* iso15693_3_get_base_data(const Iso15693_3Data*);
uint16_t iso15693_3_get_block_count(const Iso15693_3Data*);
const uint8_t* iso15693_3_get_block_data(const Iso15693_3Data*, uint8_t);
uint8_t iso15693_3_get_block_size(const Iso15693_3Data*);
const char* iso15693_3_get_device_name(const Iso15693_3Data*, NfcDeviceNameType);
uint8_t iso15693_3_get_manufacturer_id(const Iso15693_3Data*);
const uint8_t* iso15693_3_get_uid(const Iso15693_3Data*, size_t*);
_Bool iso15693_3_is_block_locked(const Iso15693_3Data*, uint8_t);
_Bool iso15693_3_is_equal(const Iso15693_3Data*, const Iso15693_3Data*);
_Bool iso15693_3_load(Iso15693_3Data*, FlipperFormat*, uint32_t);
Iso15693_3Error iso15693_3_poller_activate(Iso15693_3Poller*, Iso15693_3Data*);
Iso15693_3Error iso15693_3_poller_get_blocks_security(Iso15693_3Poller*, uint8_t*, uint16_t);
const Iso15693_3Data* iso15693_3_poller_get_data(Iso15693_3Poller*);
Iso15693_3Error iso15693_3_poller_get_system_info(Iso15693_3Poller*, Iso15693_3SystemInfo*);
Iso15693_3Error iso15693_3_poller_inventory(Iso15693_3Poller*, uint8_t*);
Iso15693_3Error iso15693_3_poller_read_block(Iso15693_3Poller*, uint8_t*, uint8_t, uint8_t);
Iso15693_3Error iso15693_3_poller_read_blocks(Iso15693_3Poller*, uint8_t*, uint16_t, uint8_t);
Iso15693_3Error iso15693_3_poller_send_frame(Iso15693_3Poller*, const BitBuffer*, BitBuffer*, uint32_t);
Iso15693_3Error iso15693_3_poller_write_block(Iso15693_3Poller*, const uint8_t*, uint8_t, uint8_t);
Iso15693_3Error iso15693_3_poller_write_blocks(Iso15693_3Poller*, const uint8_t*, uint16_t, uint8_t);
void iso15693_3_reset(Iso15693_3Data*);
_Bool iso15693_3_save(const Iso15693_3Data*, FlipperFormat*);
_Bool iso15693_3_set_uid(Iso15693_3Data*, const uint8_t*, size_t);
_Bool iso15693_3_verify(Iso15693_3Data*, const FuriString*);
```

### itoa (1)

```c
char* itoa(int, char*, int);
```

### keys (9)

```c
_Bool keys_dict_add_key(KeysDict*, const uint8_t*, size_t);
KeysDict* keys_dict_alloc(const char*, KeysDictMode, size_t);
_Bool keys_dict_check_presence(const char*);
_Bool keys_dict_delete_key(KeysDict*, const uint8_t*, size_t);
void keys_dict_free(KeysDict*);
_Bool keys_dict_get_next_key(KeysDict*, uint8_t*, size_t);
size_t keys_dict_get_total_keys(KeysDict*);
_Bool keys_dict_is_key_present(KeysDict*, const uint8_t*, size_t);
_Bool keys_dict_rewind(KeysDict*);
```

### lfrfid (26)

```c
ProtocolId lfrfid_dict_file_load(ProtocolDict*, const char*);
_Bool lfrfid_dict_file_save(ProtocolDict*, ProtocolId, const char*);
LFRFIDRawFile* lfrfid_raw_file_alloc(Storage*);
void lfrfid_raw_file_free(LFRFIDRawFile*);
_Bool lfrfid_raw_file_open_read(LFRFIDRawFile*, const char*);
_Bool lfrfid_raw_file_open_write(LFRFIDRawFile*, const char*);
_Bool lfrfid_raw_file_read_header(LFRFIDRawFile*, float*, float*);
_Bool lfrfid_raw_file_read_pair(LFRFIDRawFile*, uint32_t*, uint32_t*, _Bool*);
_Bool lfrfid_raw_file_write_buffer(LFRFIDRawFile*, uint8_t*, size_t);
_Bool lfrfid_raw_file_write_header(LFRFIDRawFile*, float, float, uint32_t);
LFRFIDRawWorker* lfrfid_raw_worker_alloc(void);
void lfrfid_raw_worker_free(LFRFIDRawWorker*);
void lfrfid_raw_worker_start_emulate(LFRFIDRawWorker*, const char*, LFRFIDWorkerEmulateRawCallback, void*);
void lfrfid_raw_worker_start_read(LFRFIDRawWorker*, const char*, float, float, LFRFIDWorkerReadRawCallback, void*);
void lfrfid_raw_worker_stop(LFRFIDRawWorker*);
LFRFIDWorker* lfrfid_worker_alloc(ProtocolDict*);
void lfrfid_worker_emulate_raw_start(LFRFIDWorker*, const char*, LFRFIDWorkerEmulateRawCallback, void*);
void lfrfid_worker_emulate_start(LFRFIDWorker*, LFRFIDProtocol);
void lfrfid_worker_free(LFRFIDWorker*);
void lfrfid_worker_read_raw_start(LFRFIDWorker*, const char*, LFRFIDWorkerReadType, LFRFIDWorkerReadRawCallback, void*);
void lfrfid_worker_read_start(LFRFIDWorker*, LFRFIDWorkerReadType, LFRFIDWorkerReadCallback, void*);
void lfrfid_worker_start_thread(LFRFIDWorker*);
void lfrfid_worker_stop(LFRFIDWorker*);
void lfrfid_worker_stop_thread(LFRFIDWorker*);
void lfrfid_worker_write_and_set_pass_start(LFRFIDWorker*, LFRFIDProtocol, LFRFIDWorkerWriteCallback, void*);
void lfrfid_worker_write_start(LFRFIDWorker*, LFRFIDProtocol, LFRFIDWorkerWriteCallback, void*);
```

### loader (14)

```c
void loader_clear_launch_queue(Loader*);
void loader_enqueue_launch(Loader*, const char*, const char*, LoaderDeferredLaunchFlag);
_Bool loader_get_application_launch_path(Loader*, FuriString*);
_Bool loader_get_application_name(Loader*, FuriString*);
FuriPubSub* loader_get_pubsub(Loader*);
_Bool loader_is_locked(Loader*);
_Bool loader_lock(Loader*);
void loader_show_menu(Loader*);
void loader_show_settings(Loader*);
_Bool loader_signal(Loader*, uint32_t, void*);
LoaderStatus loader_start(Loader*, const char*, const char*, FuriString*);
void loader_start_detached_with_gui_error(Loader*, const char*, const char*);
LoaderStatus loader_start_with_gui_error(Loader*, const char*, const char*);
void loader_unlock(Loader*);
```

### loading (3)

```c
Loading* loading_alloc(void);
void loading_free(Loading*);
View* loading_get_view(Loading*);
```

### locale (10)

```c
float locale_celsius_to_fahrenheit(float);
float locale_fahrenheit_to_celsius(float);
void locale_format_date(FuriString*, const DateTime*, const LocaleDateFormat, const char*);
void locale_format_time(FuriString*, const DateTime*, const LocaleTimeFormat, const _Bool);
LocaleDateFormat locale_get_date_format(void);
LocaleMeasurementUnits locale_get_measurement_unit(void);
LocaleTimeFormat locale_get_time_format(void);
void locale_set_date_format(LocaleDateFormat);
void locale_set_measurement_unit(LocaleMeasurementUnits);
void locale_set_time_format(LocaleTimeFormat);
```

### malloc (1)

```c
void* malloc(size_t);
```

### manchester (4)

```c
_Bool manchester_advance(ManchesterState, ManchesterEvent, ManchesterState*, _Bool*);
_Bool manchester_encoder_advance(ManchesterEncoderState*, const _Bool, ManchesterEncoderResult*);
ManchesterEncoderResult manchester_encoder_finish(ManchesterEncoderState*);
void manchester_encoder_reset(ManchesterEncoderState*);
```

### maxim (1)

```c
uint8_t maxim_crc8(const uint8_t*, const uint8_t, const uint8_t);
```

### md5 (2)

```c
_Bool md5_calc_file(File*, const char*, unsigned char[16], FS_Error*);
_Bool md5_string_calc_file(File*, const char*, FuriString*, FS_Error*);
```

### memchr (1)

```c
void* memchr(const void*, int, size_t);
```

### memcmp (1)

```c
int memcmp(const void*, const void*, size_t);
```

### memcpy (1)

```c
void* memcpy(void*, const void*, size_t);
```

### memmgr (8)

```c
size_t memmgr_get_free_heap(void);
size_t memmgr_get_minimum_free_heap(void);
size_t memmgr_get_total_heap(void);
void memmgr_heap_disable_thread_trace(FuriThreadId);
void memmgr_heap_enable_thread_trace(FuriThreadId);
size_t memmgr_heap_get_max_free_block(void);
size_t memmgr_heap_get_thread_memory(FuriThreadId);
void memmgr_heap_printf_free_blocks(void);
```

### memmove (1)

```c
void* memmove(void*, const void*, size_t);
```

### memset (1)

```c
void* memset(void*, int, size_t);
```

### menu (7)

```c
void menu_add_item(Menu*, const char*, const Icon*, uint32_t, MenuItemCallback, void*);
Menu* menu_alloc(void);
void menu_free(Menu*);
uint32_t menu_get_selected_item(Menu*);
View* menu_get_view(Menu*);
void menu_reset(Menu*);
void menu_set_selected_item(Menu*, uint32_t);
```

### mf (151)

```c
MfClassicData* mf_classic_alloc(void);
_Bool mf_classic_block_to_value(const MfClassicBlock*, int32_t*, uint8_t*);
void mf_classic_copy(MfClassicData*, const MfClassicData*);
void mf_classic_free(MfClassicData*);
Iso14443_3aData* mf_classic_get_base_data(const MfClassicData*);
uint8_t mf_classic_get_blocks_num_in_sector(uint8_t);
const char* mf_classic_get_device_name(const MfClassicData*, NfcDeviceNameType);
uint8_t mf_classic_get_first_block_num_of_sector(uint8_t);
MfClassicKey mf_classic_get_key(const MfClassicData*, uint8_t, MfClassicKeyType);
void mf_classic_get_read_sectors_and_keys(const MfClassicData*, uint8_t*, uint8_t*);
uint8_t mf_classic_get_sector_by_block(uint8_t);
MfClassicSectorTrailer* mf_classic_get_sector_trailer_by_sector(const MfClassicData*, uint8_t);
uint8_t mf_classic_get_sector_trailer_num_by_block(uint8_t);
uint8_t mf_classic_get_sector_trailer_num_by_sector(uint8_t);
uint16_t mf_classic_get_total_block_num(MfClassicType);
uint8_t mf_classic_get_total_sectors_num(MfClassicType);
const uint8_t* mf_classic_get_uid(const MfClassicData*, size_t*);
_Bool mf_classic_is_allowed_access(MfClassicData*, uint8_t, MfClassicKeyType, MfClassicAction);
_Bool mf_classic_is_allowed_access_data_block(MfClassicSectorTrailer*, uint8_t, MfClassicKeyType, MfClassicAction);
_Bool mf_classic_is_block_read(const MfClassicData*, uint8_t);
_Bool mf_classic_is_card_read(const MfClassicData*);
_Bool mf_classic_is_equal(const MfClassicData*, const MfClassicData*);
_Bool mf_classic_is_key_found(const MfClassicData*, uint8_t, MfClassicKeyType);
_Bool mf_classic_is_sector_read(const MfClassicData*, uint8_t);
_Bool mf_classic_is_sector_trailer(uint8_t);
_Bool mf_classic_is_value_block(MfClassicSectorTrailer*, uint8_t);
_Bool mf_classic_load(MfClassicData*, FlipperFormat*, uint32_t);
MfClassicError mf_classic_poller_auth(MfClassicPoller*, uint8_t, MfClassicKey*, MfClassicKeyType, MfClassicAuthContext*, _Bool);
MfClassicError mf_classic_poller_auth_nested(MfClassicPoller*, uint8_t, MfClassicKey*, MfClassicKeyType, MfClassicAuthContext*, _Bool, _Bool);
MfClassicError mf_classic_poller_get_nt(MfClassicPoller*, uint8_t, MfClassicKeyType, MfClassicNt*, _Bool);
MfClassicError mf_classic_poller_get_nt_nested(MfClassicPoller*, uint8_t, MfClassicKeyType, MfClassicNt*, _Bool);
MfClassicError mf_classic_poller_halt(MfClassicPoller*);
MfClassicError mf_classic_poller_read_block(MfClassicPoller*, uint8_t, MfClassicBlock*);
MfClassicError mf_classic_poller_send_custom_parity_frame(MfClassicPoller*, const BitBuffer*, BitBuffer*, uint32_t);
MfClassicError mf_classic_poller_send_encrypted_frame(MfClassicPoller*, const BitBuffer*, BitBuffer*, uint32_t);
MfClassicError mf_classic_poller_send_frame(MfClassicPoller*, const BitBuffer*, BitBuffer*, uint32_t);
MfClassicError mf_classic_poller_send_standard_frame(MfClassicPoller*, const BitBuffer*, BitBuffer*, uint32_t);
MfClassicError mf_classic_poller_sync_auth(Nfc*, uint8_t, MfClassicKey*, MfClassicKeyType, MfClassicAuthContext*);
MfClassicError mf_classic_poller_sync_change_value(Nfc*, uint8_t, MfClassicKey*, MfClassicKeyType, int32_t, int32_t*);
MfClassicError mf_classic_poller_sync_collect_nt(Nfc*, uint8_t, MfClassicKeyType, MfClassicNt*);
MfClassicError mf_classic_poller_sync_detect_type(Nfc*, MfClassicType*);
MfClassicError mf_classic_poller_sync_read(Nfc*, const MfClassicDeviceKeys*, MfClassicData*);
MfClassicError mf_classic_poller_sync_read_block(Nfc*, uint8_t, MfClassicKey*, MfClassicKeyType, MfClassicBlock*);
MfClassicError mf_classic_poller_sync_read_value(Nfc*, uint8_t, MfClassicKey*, MfClassicKeyType, int32_t*);
MfClassicError mf_classic_poller_sync_write_block(Nfc*, uint8_t, MfClassicKey*, MfClassicKeyType, MfClassicBlock*);
MfClassicError mf_classic_poller_value_cmd(MfClassicPoller*, uint8_t, MfClassicValueCommand, int32_t);
MfClassicError mf_classic_poller_value_transfer(MfClassicPoller*, uint8_t);
MfClassicError mf_classic_poller_write_block(MfClassicPoller*, uint8_t, MfClassicBlock*);
void mf_classic_reset(MfClassicData*);
_Bool mf_classic_save(const MfClassicData*, FlipperFormat*);
void mf_classic_set_block_read(MfClassicData*, uint8_t, MfClassicBlock*);
void mf_classic_set_key_found(MfClassicData*, uint8_t, MfClassicKeyType, uint64_t);
void mf_classic_set_key_not_found(MfClassicData*, uint8_t, MfClassicKeyType);
void mf_classic_set_sector_trailer_read(MfClassicData*, uint8_t, MfClassicSectorTrailer*);
_Bool mf_classic_set_uid(MfClassicData*, const uint8_t*, size_t);
void mf_classic_value_to_block(int32_t, uint8_t, MfClassicBlock*);
_Bool mf_classic_verify(MfClassicData*, const FuriString*);
MfDesfireData* mf_desfire_alloc(void);
void mf_desfire_copy(MfDesfireData*, const MfDesfireData*);
void mf_desfire_free(MfDesfireData*);
const MfDesfireApplication* mf_desfire_get_application(const MfDesfireData*, const MfDesfireApplicationId*);
Iso14443_4aData* mf_desfire_get_base_data(const MfDesfireData*);
const char* mf_desfire_get_device_name(const MfDesfireData*, NfcDeviceNameType);
const MfDesfireFileData* mf_desfire_get_file_data(const MfDesfireApplication*, const MfDesfireFileId*);
const MfDesfireFileSettings* mf_desfire_get_file_settings(const MfDesfireApplication*, const MfDesfireFileId*);
const uint8_t* mf_desfire_get_uid(const MfDesfireData*, size_t*);
_Bool mf_desfire_is_equal(const MfDesfireData*, const MfDesfireData*);
_Bool mf_desfire_load(MfDesfireData*, FlipperFormat*, uint32_t);
MfDesfireError mf_desfire_poller_create_application(MfDesfirePoller*, const MfDesfireApplicationId*, const MfDesfireKeySettings*, uint16_t, const uint8_t*, uint8_t);
MfDesfireError mf_desfire_poller_create_file(MfDesfirePoller*, MfDesfireFileId, const MfDesfireFileSettings*, uint16_t);
MfDesfireError mf_desfire_poller_read_application(MfDesfirePoller*, MfDesfireApplication*);
MfDesfireError mf_desfire_poller_read_application_ids(MfDesfirePoller*, SimpleArray*);
MfDesfireError mf_desfire_poller_read_applications(MfDesfirePoller*, const SimpleArray*, SimpleArray*);
MfDesfireError mf_desfire_poller_read_file_data(MfDesfirePoller*, MfDesfireFileId, uint32_t, size_t, MfDesfireFileData*);
MfDesfireError mf_desfire_poller_read_file_data_multi(MfDesfirePoller*, const SimpleArray*, const SimpleArray*, SimpleArray*);
MfDesfireError mf_desfire_poller_read_file_ids(MfDesfirePoller*, SimpleArray*);
MfDesfireError mf_desfire_poller_read_file_records(MfDesfirePoller*, MfDesfireFileId, uint32_t, size_t, MfDesfireFileData*);
MfDesfireError mf_desfire_poller_read_file_settings(MfDesfirePoller*, MfDesfireFileId, MfDesfireFileSettings*);
MfDesfireError mf_desfire_poller_read_file_settings_multi(MfDesfirePoller*, const SimpleArray*, SimpleArray*);
MfDesfireError mf_desfire_poller_read_file_value(MfDesfirePoller*, MfDesfireFileId, MfDesfireFileData*);
MfDesfireError mf_desfire_poller_read_free_memory(MfDesfirePoller*, MfDesfireFreeMemory*);
MfDesfireError mf_desfire_poller_read_key_settings(MfDesfirePoller*, MfDesfireKeySettings*);
MfDesfireError mf_desfire_poller_read_key_version(MfDesfirePoller*, uint8_t, MfDesfireKeyVersion*);
MfDesfireError mf_desfire_poller_read_key_versions(MfDesfirePoller*, SimpleArray*, uint32_t);
MfDesfireError mf_desfire_poller_read_version(MfDesfirePoller*, MfDesfireVersion*);
MfDesfireError mf_desfire_poller_select_application(MfDesfirePoller*, const MfDesfireApplicationId*);
MfDesfireError mf_desfire_poller_send_chunks(MfDesfirePoller*, const BitBuffer*, BitBuffer*);
void mf_desfire_poller_set_command_mode(MfDesfirePoller*, NxpNativeCommandMode);
void mf_desfire_reset(MfDesfireData*);
_Bool mf_desfire_save(const MfDesfireData*, FlipperFormat*);
_Bool mf_desfire_set_uid(MfDesfireData*, const uint8_t*, size_t);
_Bool mf_desfire_verify(MfDesfireData*, const FuriString*);
MfPlusData* mf_plus_alloc(void);
void mf_plus_copy(MfPlusData*, const MfPlusData*);
void mf_plus_free(MfPlusData*);
Iso14443_4aData* mf_plus_get_base_data(const MfPlusData*);
const char* mf_plus_get_device_name(const MfPlusData*, NfcDeviceNameType);
const uint8_t* mf_plus_get_uid(const MfPlusData*, size_t*);
_Bool mf_plus_is_equal(const MfPlusData*, const MfPlusData*);
_Bool mf_plus_load(MfPlusData*, FlipperFormat*, uint32_t);
MfPlusError mf_plus_poller_read_version(MfPlusPoller*, MfPlusVersion*);
void mf_plus_reset(MfPlusData*);
_Bool mf_plus_save(const MfPlusData*, FlipperFormat*);
_Bool mf_plus_set_uid(MfPlusData*, const uint8_t*, size_t);
_Bool mf_plus_verify(MfPlusData*, const FuriString*);
void mf_ultralight_3des_decrypt(mbedtls_des3_context*, const uint8_t*, const uint8_t*, const uint8_t*, const uint8_t, uint8_t*);
void mf_ultralight_3des_encrypt(mbedtls_des3_context*, const uint8_t*, const uint8_t*, const uint8_t*, const uint8_t, uint8_t*);
const uint8_t* mf_ultralight_3des_get_key(const MfUltralightData*);
_Bool mf_ultralight_3des_key_valid(const MfUltralightData*);
void mf_ultralight_3des_shift_data(uint8_t* const);
MfUltralightData* mf_ultralight_alloc(void);
void mf_ultralight_copy(MfUltralightData*, const MfUltralightData*);
_Bool mf_ultralight_detect_protocol(const Iso14443_3aData*);
void mf_ultralight_free(MfUltralightData*);
Iso14443_3aData* mf_ultralight_get_base_data(const MfUltralightData*);
_Bool mf_ultralight_get_config_page(const MfUltralightData*, MfUltralightConfigPages**);
uint16_t mf_ultralight_get_config_page_num(MfUltralightType);
const char* mf_ultralight_get_device_name(const MfUltralightData*, NfcDeviceNameType);
uint32_t mf_ultralight_get_feature_support_set(MfUltralightType);
uint16_t mf_ultralight_get_pages_total(MfUltralightType);
uint8_t mf_ultralight_get_pwd_page_num(MfUltralightType);
MfUltralightType mf_ultralight_get_type_by_version(MfUltralightVersion*);
const uint8_t* mf_ultralight_get_uid(const MfUltralightData*, size_t*);
uint8_t mf_ultralight_get_write_end_page(MfUltralightType);
_Bool mf_ultralight_is_all_data_read(const MfUltralightData*);
_Bool mf_ultralight_is_counter_configured(const MfUltralightData*);
_Bool mf_ultralight_is_equal(const MfUltralightData*, const MfUltralightData*);
_Bool mf_ultralight_is_page_pwd_or_pack(MfUltralightType, uint16_t);
_Bool mf_ultralight_load(MfUltralightData*, FlipperFormat*, uint32_t);
MfUltralightError mf_ultralight_poller_auth_pwd(MfUltralightPoller*, MfUltralightPollerAuthContext*);
MfUltralightError mf_ultralight_poller_authenticate_end(MfUltralightPoller*, const uint8_t*, const uint8_t*, uint8_t*);
MfUltralightError mf_ultralight_poller_authenticate_start(MfUltralightPoller*, const uint8_t*, uint8_t*);
MfUltralightError mf_ultralight_poller_read_counter(MfUltralightPoller*, uint8_t, MfUltralightCounter*);
MfUltralightError mf_ultralight_poller_read_page(MfUltralightPoller*, uint8_t, MfUltralightPageReadCommandData*);
MfUltralightError mf_ultralight_poller_read_page_from_sector(MfUltralightPoller*, uint8_t, uint8_t, MfUltralightPageReadCommandData*);
MfUltralightError mf_ultralight_poller_read_signature(MfUltralightPoller*, MfUltralightSignature*);
MfUltralightError mf_ultralight_poller_read_tearing_flag(MfUltralightPoller*, uint8_t, MfUltralightTearingFlag*);
MfUltralightError mf_ultralight_poller_read_version(MfUltralightPoller*, MfUltralightVersion*);
MfUltralightError mf_ultralight_poller_sync_read_card(Nfc*, MfUltralightData*, const MfUltralightPollerAuthContext*);
MfUltralightError mf_ultralight_poller_sync_read_counter(Nfc*, uint8_t, MfUltralightCounter*);
MfUltralightError mf_ultralight_poller_sync_read_page(Nfc*, uint16_t, MfUltralightPage*);
MfUltralightError mf_ultralight_poller_sync_read_signature(Nfc*, MfUltralightSignature*);
MfUltralightError mf_ultralight_poller_sync_read_tearing_flag(Nfc*, uint8_t, MfUltralightTearingFlag*);
MfUltralightError mf_ultralight_poller_sync_read_version(Nfc*, MfUltralightVersion*);
MfUltralightError mf_ultralight_poller_sync_write_page(Nfc*, uint16_t, MfUltralightPage*);
MfUltralightError mf_ultralight_poller_write_page(MfUltralightPoller*, uint8_t, const MfUltralightPage*);
void mf_ultralight_reset(MfUltralightData*);
_Bool mf_ultralight_save(const MfUltralightData*, FlipperFormat*);
_Bool mf_ultralight_set_uid(MfUltralightData*, const uint8_t*, size_t);
_Bool mf_ultralight_support_feature(const uint32_t, const uint32_t);
_Bool mf_ultralight_verify(MfUltralightData*, const FuriString*);
```

### misc (32)

```c
double __aeabi_f2d(float);
void* __aeabi_uldivmod(uint64_t, uint64_t);
void __assert_func(const char*, int, const char*, const char*);
void __clear_cache(void*, void*);
void __cxa_pure_virtual(void);
int* __errno(void);
void __furi_crash_implementation(void);
__FuriCriticalInfo __furi_critical_enter(void);
void __furi_critical_exit(__FuriCriticalInfo);
void __furi_halt_implementation(void);
void __retarget_lock_acquire(_LOCK_T);
void __retarget_lock_acquire_recursive(_LOCK_T);
void __retarget_lock_close_recursive(_LOCK_T);
void __retarget_lock_init_recursive(_LOCK_T*);
void __retarget_lock_release(_LOCK_T);
void __retarget_lock_release_recursive(_LOCK_T);
void __wrap___assert(const char*, int, const char*);
void __wrap___assert_func(const char*, int, const char*, const char*);
int __wrap_fflush(FILE*);
int __wrap_fgetc(FILE*);
char* __wrap_fgets(char*, size_t, FILE*);
int __wrap_getc(FILE*);
int __wrap_getchar(void);
int __wrap_printf(const char*, ...);
int __wrap_putc(int, FILE*);
int __wrap_putchar(int);
int __wrap_puts(const char*);
int __wrap_snprintf(char*, size_t, const char*, ...);
double __wrap_strtod(const char*, char**);
float __wrap_strtof(const char*, char**);
int __wrap_ungetc(int, FILE*);
int __wrap_vsnprintf(char*, size_t, const char*, va_list);
```

### mjs (77)

```c
mjs_err_t mjs_apply(mjs*, mjs_val_t*, mjs_val_t, mjs_val_t, int, mjs_val_t*);
mjs_val_t mjs_arg(mjs*, int);
char* mjs_array_buf_get_ptr(mjs*, mjs_val_t, size_t*);
void mjs_array_del(mjs*, mjs_val_t, unsigned long);
mjs_val_t mjs_array_get(mjs*, mjs_val_t, unsigned long);
unsigned long mjs_array_length(mjs*, mjs_val_t);
mjs_err_t mjs_array_push(mjs*, mjs_val_t, mjs_val_t);
mjs_err_t mjs_array_set(mjs*, mjs_val_t, unsigned long, mjs_val_t);
mjs_err_t mjs_call(mjs*, mjs_val_t*, mjs_val_t, mjs_val_t, int, ...);
mjs* mjs_create(void*);
mjs_val_t mjs_dataview_get_buf(mjs*, mjs_val_t);
int mjs_del(mjs*, mjs_val_t, const char*, size_t);
void mjs_destroy(mjs*);
void mjs_disasm_all(mjs*, MjsPrintCallback, void*);
int mjs_disown(mjs*, mjs_val_t*);
mjs_err_t mjs_exec(mjs*, const char*, mjs_val_t*);
mjs_err_t mjs_exec_file(mjs*, const char*, mjs_val_t*);
void mjs_exit(mjs*);
void* mjs_ffi_resolve(mjs*, const char*);
mjs_val_t mjs_get(mjs*, mjs_val_t, const char*, size_t);
int mjs_get_bool(mjs*, mjs_val_t);
void* mjs_get_context(mjs*);
const char* mjs_get_cstring(mjs*, mjs_val_t*);
double mjs_get_double(mjs*, mjs_val_t);
mjs_val_t mjs_get_global(mjs*);
int mjs_get_int(mjs*, mjs_val_t);
int32_t mjs_get_int32(mjs*, mjs_val_t);
int mjs_get_lineno_by_offset(mjs*, int);
int mjs_get_offset_by_call_frame_num(mjs*, int);
void* mjs_get_ptr(mjs*, mjs_val_t);
const char* mjs_get_stack_trace(mjs*);
const char* mjs_get_string(mjs*, mjs_val_t*, size_t*);
mjs_val_t mjs_get_this(mjs*);
mjs_val_t mjs_get_v(mjs*, mjs_val_t, mjs_val_t);
mjs_val_t mjs_get_v_proto(mjs*, mjs_val_t, mjs_val_t);
int mjs_is_array(mjs_val_t);
int mjs_is_array_buf(mjs_val_t);
int mjs_is_boolean(mjs_val_t);
int mjs_is_data_view(mjs_val_t);
int mjs_is_foreign(mjs_val_t);
int mjs_is_function(mjs_val_t);
int mjs_is_null(mjs_val_t);
int mjs_is_number(mjs_val_t);
int mjs_is_object(mjs_val_t);
int mjs_is_object_based(mjs_val_t);
int mjs_is_string(mjs_val_t);
int mjs_is_truthy(mjs*, mjs_val_t);
int mjs_is_typed_array(mjs_val_t);
int mjs_is_undefined(mjs_val_t);
mjs_val_t mjs_mk_array(mjs*);
mjs_val_t mjs_mk_array_buf(mjs*, char*, size_t);
mjs_val_t mjs_mk_boolean(mjs*, int);
mjs_val_t mjs_mk_foreign(mjs*, void*);
mjs_val_t mjs_mk_foreign_func(mjs*, mjs_func_ptr_t);
mjs_val_t mjs_mk_function(mjs*, size_t);
mjs_val_t mjs_mk_null(void);
mjs_val_t mjs_mk_number(mjs*, double);
mjs_val_t mjs_mk_object(mjs*);
mjs_val_t mjs_mk_string(mjs*, const char*, size_t, int);
mjs_val_t mjs_mk_undefined(void);
int mjs_nargs(mjs*);
mjs_val_t mjs_next(mjs*, mjs_val_t, mjs_val_t*);
void mjs_own(mjs*, mjs_val_t*);
mjs_err_t mjs_prepend_errorf(mjs*, mjs_err_t, const char*, ...);
void mjs_return(mjs*, mjs_val_t);
mjs_err_t mjs_set(mjs*, mjs_val_t, const char*, size_t, mjs_val_t);
mjs_err_t mjs_set_errorf(mjs*, mjs_err_t, const char*, ...);
void mjs_set_exec_flags_poller(mjs*, mjs_flags_poller_t);
void mjs_set_ffi_resolver(mjs*, mjs_ffi_resolver_t*, void*);
mjs_err_t mjs_set_v(mjs*, mjs_val_t, mjs_val_t, mjs_val_t);
void mjs_sprintf(mjs_val_t, mjs*, char*, size_t);
int mjs_strcmp(mjs*, mjs_val_t*, const char*, size_t);
const char* mjs_strerror(mjs*, mjs_err);
mjs_val_t mjs_struct_to_obj(mjs*, const void*, const mjs_c_struct_member*);
mjs_val_t mjs_to_boolean_v(mjs*, mjs_val_t);
mjs_err_t mjs_to_string(mjs*, mjs_val_t*, char**, size_t*, int*);
const char* mjs_typeof(mjs_val_t);
```

### momentum (1)

```c
void momentum_settings_save(void);
```

### name (7)

```c
void name_generator_make_auto(char*, size_t, const char*);
void name_generator_make_auto_basic(char*, size_t, const char*);
void name_generator_make_auto_datetime(char*, size_t, const char*, DateTime*);
void name_generator_make_detailed(char*, size_t, const char*);
void name_generator_make_detailed_datetime(char*, size_t, const char*, DateTime*, _Bool);
void name_generator_make_random(char*, size_t);
void name_generator_make_random_prefixed(char*, size_t, const char*, _Bool);
```

### nfc (64)

```c
Nfc* nfc_alloc(void);
void nfc_config(Nfc*, NfcMode, NfcTech);
void nfc_data_generator_fill_data(NfcDataGeneratorType, NfcDevice*);
const char* nfc_data_generator_get_name(NfcDataGeneratorType);
NfcDevice* nfc_device_alloc(void);
void nfc_device_clear(NfcDevice*);
void nfc_device_copy_data(const NfcDevice*, NfcProtocol, NfcDeviceData*);
void nfc_device_free(NfcDevice*);
const NfcDeviceData* nfc_device_get_data(const NfcDevice*, NfcProtocol);
const char* nfc_device_get_name(const NfcDevice*, NfcDeviceNameType);
NfcProtocol nfc_device_get_protocol(const NfcDevice*);
const char* nfc_device_get_protocol_name(NfcProtocol);
const uint8_t* nfc_device_get_uid(const NfcDevice*, size_t*);
_Bool nfc_device_is_equal(const NfcDevice*, const NfcDevice*);
_Bool nfc_device_is_equal_data(const NfcDevice*, NfcProtocol, const NfcDeviceData*);
_Bool nfc_device_load(NfcDevice*, const char*);
void nfc_device_reset(NfcDevice*);
_Bool nfc_device_save(NfcDevice*, const char*);
void nfc_device_set_data(NfcDevice*, NfcProtocol, const NfcDeviceData*);
void nfc_device_set_loading_callback(NfcDevice*, NfcLoadingCallback, void*);
_Bool nfc_device_set_uid(NfcDevice*, const uint8_t*, size_t);
NfcError nfc_felica_listener_set_sensf_res_data(Nfc*, const uint8_t*, const uint8_t, const uint8_t*, const uint8_t, const uint16_t);
void nfc_felica_listener_timer_anticol_start(Nfc*, uint8_t);
void nfc_felica_listener_timer_anticol_stop(Nfc*);
void nfc_free(Nfc*);
NfcError nfc_iso14443a_listener_set_col_res_data(Nfc*, uint8_t*, uint8_t, uint8_t*, uint8_t);
NfcError nfc_iso14443a_listener_tx_custom_parity(Nfc*, const BitBuffer*);
NfcError nfc_iso14443a_poller_trx_custom_parity(Nfc*, const BitBuffer*, BitBuffer*, uint32_t);
NfcError nfc_iso14443a_poller_trx_sdd_frame(Nfc*, const BitBuffer*, BitBuffer*, uint32_t);
NfcError nfc_iso14443a_poller_trx_short_frame(Nfc*, NfcIso14443aShortFrame, BitBuffer*, uint32_t);
NfcError nfc_iso15693_listener_tx_sof(Nfc*);
NfcListener* nfc_listener_alloc(Nfc*, NfcProtocol, const NfcDeviceData*);
void nfc_listener_free(NfcListener*);
const NfcDeviceData* nfc_listener_get_data(const NfcListener*, NfcProtocol);
NfcProtocol nfc_listener_get_protocol(const NfcListener*);
void nfc_listener_start(NfcListener*, NfcGenericCallback, void*);
void nfc_listener_stop(NfcListener*);
NfcError nfc_listener_tx(Nfc*, const BitBuffer*);
NfcPoller* nfc_poller_alloc(Nfc*, NfcProtocol);
_Bool nfc_poller_detect(NfcPoller*);
void nfc_poller_free(NfcPoller*);
const NfcDeviceData* nfc_poller_get_data(const NfcPoller*);
NfcProtocol nfc_poller_get_protocol(const NfcPoller*);
void nfc_poller_start(NfcPoller*, NfcGenericCallback, void*);
void nfc_poller_start_ex(NfcPoller*, NfcGenericCallbackEx, void*);
void nfc_poller_stop(NfcPoller*);
NfcError nfc_poller_trx(Nfc*, const BitBuffer*, BitBuffer*, uint32_t);
NfcProtocol nfc_protocol_get_parent(NfcProtocol);
_Bool nfc_protocol_has_parent(NfcProtocol, NfcProtocol);
NfcScanner* nfc_scanner_alloc(Nfc*);
void nfc_scanner_free(NfcScanner*);
void nfc_scanner_start(NfcScanner*, NfcScannerCallback, void*);
void nfc_scanner_stop(NfcScanner*);
void nfc_set_fdt_listen_fc(Nfc*, uint32_t);
void nfc_set_fdt_poll_fc(Nfc*, uint32_t);
void nfc_set_fdt_poll_poll_us(Nfc*, uint32_t);
void nfc_set_guard_time_us(Nfc*, uint32_t);
void nfc_set_mask_receive_time_fc(Nfc*, uint32_t);
void nfc_start(Nfc*, NfcEventCallback, void*);
void nfc_stop(Nfc*);
uint8_t nfc_util_even_parity32(uint32_t);
uint8_t nfc_util_even_parity8(uint8_t);
void nfc_util_odd_parity(const uint8_t*, uint8_t*, uint8_t);
uint8_t nfc_util_odd_parity8(uint8_t);
```

### notification (5)

```c
void notification_internal_message(NotificationApp*, const NotificationSequence*);
void notification_internal_message_block(NotificationApp*, const NotificationSequence*);
void notification_message(NotificationApp*, const NotificationSequence*);
void notification_message_block(NotificationApp*, const NotificationSequence*);
float notification_messages_notes_frequency_from_name(const char*);
```

### ntag4xx (13)

```c
Ntag4xxData* ntag4xx_alloc(void);
void ntag4xx_copy(Ntag4xxData*, const Ntag4xxData*);
void ntag4xx_free(Ntag4xxData*);
Iso14443_4aData* ntag4xx_get_base_data(const Ntag4xxData*);
const char* ntag4xx_get_device_name(const Ntag4xxData*, NfcDeviceNameType);
Ntag4xxType ntag4xx_get_type_from_version(const Ntag4xxVersion* const);
const uint8_t* ntag4xx_get_uid(const Ntag4xxData*, size_t*);
_Bool ntag4xx_is_equal(const Ntag4xxData*, const Ntag4xxData*);
_Bool ntag4xx_load(Ntag4xxData*, FlipperFormat*, uint32_t);
void ntag4xx_reset(Ntag4xxData*);
_Bool ntag4xx_save(const Ntag4xxData*, FlipperFormat*);
_Bool ntag4xx_set_uid(Ntag4xxData*, const uint8_t*, size_t);
_Bool ntag4xx_verify(Ntag4xxData*, const FuriString*);
```

### number (5)

```c
NumberInput* number_input_alloc(void);
void number_input_free(NumberInput*);
View* number_input_get_view(NumberInput*);
void number_input_set_header_text(NumberInput*, const char*);
void number_input_set_result_callback(NumberInput*, NumberInputCallback, void*, int32_t, int32_t, int32_t);
```

### onewire (29)

```c
OneWireHost* onewire_host_alloc(const GpioPin*);
void onewire_host_free(OneWireHost*);
uint8_t onewire_host_read(OneWireHost*);
_Bool onewire_host_read_bit(OneWireHost*);
void onewire_host_read_bytes(OneWireHost*, uint8_t*, uint16_t);
_Bool onewire_host_reset(OneWireHost*);
void onewire_host_reset_search(OneWireHost*);
_Bool onewire_host_search(OneWireHost*, uint8_t*, OneWireHostSearchMode);
void onewire_host_set_overdrive(OneWireHost*, _Bool);
void onewire_host_set_timings_default(OneWireHost*);
void onewire_host_set_timings_tm01x(OneWireHost*);
void onewire_host_start(OneWireHost*);
void onewire_host_stop(OneWireHost*);
void onewire_host_target_search(OneWireHost*, uint8_t);
void onewire_host_write(OneWireHost*, uint8_t);
void onewire_host_write_bit(OneWireHost*, _Bool);
void onewire_host_write_bytes(OneWireHost*, const uint8_t*, uint16_t);
OneWireSlave* onewire_slave_alloc(const GpioPin*);
void onewire_slave_free(OneWireSlave*);
_Bool onewire_slave_receive(OneWireSlave*, uint8_t*, size_t);
_Bool onewire_slave_receive_bit(OneWireSlave*);
_Bool onewire_slave_send(OneWireSlave*, const uint8_t*, size_t);
_Bool onewire_slave_send_bit(OneWireSlave*, _Bool);
void onewire_slave_set_command_callback(OneWireSlave*, OneWireSlaveCommandCallback, void*);
void onewire_slave_set_overdrive(OneWireSlave*, _Bool);
void onewire_slave_set_reset_callback(OneWireSlave*, OneWireSlaveResetCallback, void*);
void onewire_slave_set_result_callback(OneWireSlave*, OneWireSlaveResultCallback, void*);
void onewire_slave_start(OneWireSlave*);
void onewire_slave_stop(OneWireSlave*);
```

### path (9)

```c
void path_append(FuriString*, const char*);
void path_concat(const char*, const char*, FuriString*);
_Bool path_contains_only_ascii(const char*);
void path_extract_basename(const char*, FuriString*);
void path_extract_dirname(const char*, FuriString*);
void path_extract_ext_str(FuriString*, FuriString*);
void path_extract_extension(FuriString*, char*, size_t);
void path_extract_filename(FuriString*, FuriString*, _Bool);
void path_extract_filename_no_ext(const char*, FuriString*);
```

### pb (29)

```c
_Bool pb_close_string_substream(pb_istream_t*, pb_istream_t*);
_Bool pb_decode(pb_istream_t*, const pb_msgdesc_t*, void*);
_Bool pb_decode_bool(pb_istream_t*, _Bool*);
_Bool pb_decode_ex(pb_istream_t*, const pb_msgdesc_t*, void*, unsigned int);
_Bool pb_decode_fixed32(pb_istream_t*, void*);
_Bool pb_decode_fixed64(pb_istream_t*, void*);
_Bool pb_decode_svarint(pb_istream_t*, int64_t*);
_Bool pb_decode_tag(pb_istream_t*, pb_wire_type_t*, uint32_t*, _Bool*);
_Bool pb_decode_varint(pb_istream_t*, uint64_t*);
_Bool pb_decode_varint32(pb_istream_t*, uint32_t*);
_Bool pb_default_field_callback(pb_istream_t*, pb_ostream_t*, const pb_field_t*);
_Bool pb_encode(pb_ostream_t*, const pb_msgdesc_t*, const void*);
_Bool pb_encode_ex(pb_ostream_t*, const pb_msgdesc_t*, const void*, unsigned int);
_Bool pb_encode_fixed32(pb_ostream_t*, const void*);
_Bool pb_encode_fixed64(pb_ostream_t*, const void*);
_Bool pb_encode_string(pb_ostream_t*, const pb_byte_t*, size_t);
_Bool pb_encode_submessage(pb_ostream_t*, const pb_msgdesc_t*, const void*);
_Bool pb_encode_svarint(pb_ostream_t*, int64_t);
_Bool pb_encode_tag(pb_ostream_t*, pb_wire_type_t, uint32_t);
_Bool pb_encode_tag_for_field(pb_ostream_t*, const pb_field_iter_t*);
_Bool pb_encode_varint(pb_ostream_t*, uint64_t);
_Bool pb_get_encoded_size(size_t*, const pb_msgdesc_t*, const void*);
pb_istream_t pb_istream_from_buffer(const pb_byte_t*, size_t);
_Bool pb_make_string_substream(pb_istream_t*, pb_istream_t*);
pb_ostream_t pb_ostream_from_buffer(pb_byte_t*, size_t);
_Bool pb_read(pb_istream_t*, pb_byte_t*, size_t);
void pb_release(const pb_msgdesc_t*, void*);
_Bool pb_skip_field(pb_istream_t*, pb_wire_type_t);
_Bool pb_write(pb_ostream_t*, const pb_byte_t*, size_t);
```

### pipe (17)

```c
PipeSideBundle pipe_alloc(size_t, size_t);
PipeSideBundle pipe_alloc_ex(PipeSideReceiveSettings, PipeSideReceiveSettings);
void pipe_attach_to_event_loop(PipeSide*, FuriEventLoop*);
size_t pipe_bytes_available(PipeSide*);
void pipe_detach_from_event_loop(PipeSide*);
void pipe_free(PipeSide*);
void pipe_install_as_stdio(PipeSide*);
size_t pipe_receive(PipeSide*, void*, size_t);
PipeRole pipe_role(PipeSide*);
size_t pipe_send(PipeSide*, const void*, size_t);
void pipe_set_broken_callback(PipeSide*, PipeSideBrokenCallback, FuriEventLoopEvent);
void pipe_set_callback_context(PipeSide*, void*);
void pipe_set_data_arrived_callback(PipeSide*, PipeSideDataArrivedCallback, FuriEventLoopEvent);
void pipe_set_space_freed_callback(PipeSide*, PipeSideSpaceFreedCallback, FuriEventLoopEvent);
void pipe_set_state_check_period(PipeSide*, FuriWait);
size_t pipe_spaces_available(PipeSide*);
PipeState pipe_state(PipeSide*);
```

### plugin (7)

```c
PluginManager* plugin_manager_alloc(const char*, uint32_t, const ElfApiInterface*);
void plugin_manager_free(PluginManager*);
const FlipperAppPluginDescriptor* plugin_manager_get(PluginManager*, uint32_t);
uint32_t plugin_manager_get_count(PluginManager*);
const void* plugin_manager_get_ep(PluginManager*, uint32_t);
PluginManagerError plugin_manager_load_all(PluginManager*, const char*);
PluginManagerError plugin_manager_load_single(PluginManager*, const char*);
```

### popup (12)

```c
Popup* popup_alloc(void);
void popup_disable_timeout(Popup*);
void popup_enable_timeout(Popup*);
void popup_free(Popup*);
View* popup_get_view(Popup*);
void popup_reset(Popup*);
void popup_set_callback(Popup*, PopupCallback);
void popup_set_context(Popup*, void*);
void popup_set_header(Popup*, const char*, uint8_t, uint8_t, Align, Align);
void popup_set_icon(Popup*, uint8_t, uint8_t, const Icon*);
void popup_set_text(Popup*, const char*, uint8_t, uint8_t, Align, Align);
void popup_set_timeout(Popup*, uint32_t);
```

### power (8)

```c
void power_enable_low_battery_level_notification(Power*, _Bool);
void power_enable_otg(Power*, _Bool);
void power_get_info(Power*, PowerInfo*);
FuriPubSub* power_get_pubsub(Power*);
_Bool power_is_battery_healthy(Power*);
_Bool power_is_otg_enabled(Power*);
void power_off(Power*);
void power_reboot(Power*, PowerBootMode);
```

### powf (1)

```c
float powf(float, float);
```

### pretty (1)

```c
void pretty_format_bytes_hex_canonical(FuriString*, size_t, const char*, const uint8_t*, size_t);
```

### process (1)

```c
_Bool process_favorite_launch(char**);
```

### property (1)

```c
void property_value_out(PropertyValueContext*, const char*, unsigned int, ...);
```

### protocol (21)

```c
ProtocolDict* protocol_dict_alloc(const ProtocolBase* const*, size_t);
ProtocolId protocol_dict_decoders_feed(ProtocolDict*, _Bool, uint32_t);
ProtocolId protocol_dict_decoders_feed_by_feature(ProtocolDict*, uint32_t, _Bool, uint32_t);
ProtocolId protocol_dict_decoders_feed_by_id(ProtocolDict*, size_t, _Bool, uint32_t);
void protocol_dict_decoders_start(ProtocolDict*);
_Bool protocol_dict_encoder_start(ProtocolDict*, size_t);
LevelDuration protocol_dict_encoder_yield(ProtocolDict*, size_t);
void protocol_dict_free(ProtocolDict*);
void protocol_dict_get_data(ProtocolDict*, size_t, uint8_t*, size_t);
size_t protocol_dict_get_data_size(ProtocolDict*, size_t);
uint32_t protocol_dict_get_features(ProtocolDict*, size_t);
const char* protocol_dict_get_manufacturer(ProtocolDict*, size_t);
size_t protocol_dict_get_max_data_size(ProtocolDict*);
const char* protocol_dict_get_name(ProtocolDict*, size_t);
ProtocolId protocol_dict_get_protocol_by_name(ProtocolDict*, const char*);
uint32_t protocol_dict_get_validate_count(ProtocolDict*, size_t);
_Bool protocol_dict_get_write_data(ProtocolDict*, size_t, void*);
void protocol_dict_render_brief_data(ProtocolDict*, FuriString*, size_t);
void protocol_dict_render_data(ProtocolDict*, FuriString*, size_t);
void protocol_dict_render_uid(ProtocolDict*, FuriString*, size_t);
void protocol_dict_set_data(ProtocolDict*, size_t, const uint8_t*, size_t);
```

### pulse (5)

```c
PulseGlue* pulse_glue_alloc(void);
void pulse_glue_free(PulseGlue*);
void pulse_glue_pop(PulseGlue*, uint32_t*, uint32_t*);
_Bool pulse_glue_push(PulseGlue*, _Bool, uint32_t);
void pulse_glue_reset(PulseGlue*);
```

### rand (1)

```c
int rand(void);
```

### random (1)

```c
long random(void);
```

### realloc (1)

```c
void* realloc(void*, size_t);
```

### rgb (12)

```c
void rgb_backlight_get_color(uint8_t, RgbColor*);
uint32_t rgb_backlight_get_rainbow_interval(void);
RGBBacklightRainbowMode rgb_backlight_get_rainbow_mode(void);
uint8_t rgb_backlight_get_rainbow_saturation(void);
uint8_t rgb_backlight_get_rainbow_speed(void);
void rgb_backlight_reconfigure(_Bool);
void rgb_backlight_save_settings(void);
void rgb_backlight_set_color(uint8_t, const RgbColor*);
void rgb_backlight_set_rainbow_interval(uint32_t);
void rgb_backlight_set_rainbow_mode(RGBBacklightRainbowMode);
void rgb_backlight_set_rainbow_saturation(uint8_t);
void rgb_backlight_set_rainbow_speed(uint8_t);
```

### rgb2hsv (1)

```c
void rgb2hsv(const RgbColor*, HsvColor*);
```

### rgbcmp (1)

```c
int rgbcmp(const RgbColor*, const RgbColor*);
```

### roundf (1)

```c
float roundf(float);
```

### rpc (19)

```c
size_t rpc_get_sessions_count(Rpc*);
void rpc_session_close(RpcSession*);
size_t rpc_session_feed(RpcSession*, const uint8_t*, size_t, uint32_t);
size_t rpc_session_get_available_size(RpcSession*);
RpcOwner rpc_session_get_owner(RpcSession*);
RpcSession* rpc_session_open(Rpc*, RpcOwner);
void rpc_session_set_buffer_is_empty_callback(RpcSession*, RpcBufferIsEmptyCallback);
void rpc_session_set_close_callback(RpcSession*, RpcSessionClosedCallback);
void rpc_session_set_context(RpcSession*, void*);
void rpc_session_set_send_bytes_callback(RpcSession*, RpcSendBytesCallback);
void rpc_session_set_terminated_callback(RpcSession*, RpcSessionTerminatedCallback);
void rpc_system_app_confirm(RpcAppSystem*, _Bool);
void rpc_system_app_error_reset(RpcAppSystem*);
void rpc_system_app_exchange_data(RpcAppSystem*, const uint8_t*, size_t);
void rpc_system_app_send_exited(RpcAppSystem*);
void rpc_system_app_send_started(RpcAppSystem*);
void rpc_system_app_set_callback(RpcAppSystem*, RpcAppSystemCallback, void*);
void rpc_system_app_set_error_code(RpcAppSystem*, uint32_t);
void rpc_system_app_set_error_text(RpcAppSystem*, const char*);
```

### saved (3)

```c
_Bool saved_struct_get_metadata(const char*, uint8_t*, uint8_t*, size_t*);
_Bool saved_struct_load(const char*, void*, size_t, uint8_t, uint8_t);
_Bool saved_struct_save(const char*, const void*, size_t, uint8_t, uint8_t);
```

### scalbnf (1)

```c
float scalbnf(float, int);
```

### scene (15)

```c
SceneManager* scene_manager_alloc(const SceneManagerHandlers*, void*);
void scene_manager_free(SceneManager*);
uint32_t scene_manager_get_current_scene(SceneManager*);
uint32_t scene_manager_get_scene_state(const SceneManager*, uint32_t);
_Bool scene_manager_handle_back_event(SceneManager*);
_Bool scene_manager_handle_custom_event(SceneManager*, uint32_t);
void scene_manager_handle_tick_event(SceneManager*);
_Bool scene_manager_has_previous_scene(const SceneManager*, uint32_t);
void scene_manager_next_scene(SceneManager*, uint32_t);
_Bool scene_manager_previous_scene(SceneManager*);
_Bool scene_manager_search_and_switch_to_another_scene(SceneManager*, uint32_t);
_Bool scene_manager_search_and_switch_to_previous_scene(SceneManager*, uint32_t);
_Bool scene_manager_search_and_switch_to_previous_scene_one_of(SceneManager*, const uint32_t*, size_t);
void scene_manager_set_scene_state(SceneManager*, uint32_t, uint32_t);
void scene_manager_stop(SceneManager*);
```

### sd (1)

```c
const char* sd_api_get_fs_type_text(SDFsType);
```

### signal (8)

```c
SignalReader* signal_reader_alloc(const GpioPin*, uint32_t);
void signal_reader_free(SignalReader*);
void signal_reader_set_polarity(SignalReader*, SignalReaderPolarity);
void signal_reader_set_pull(SignalReader*, GpioPull);
void signal_reader_set_sample_rate(SignalReader*, SignalReaderTimeUnit, uint32_t);
void signal_reader_set_trigger(SignalReader*, SignalReaderTrigger);
void signal_reader_start(SignalReader*, SignalReaderCallback, void*);
void signal_reader_stop(SignalReader*);
```

### simple (11)

```c
SimpleArray* simple_array_alloc(const SimpleArrayConfig*);
const SimpleArrayElement* simple_array_cget(const SimpleArray*, uint32_t);
const SimpleArrayData* simple_array_cget_data(const SimpleArray*);
void simple_array_copy(SimpleArray*, const SimpleArray*);
void simple_array_free(SimpleArray*);
SimpleArrayElement* simple_array_get(SimpleArray*, uint32_t);
uint32_t simple_array_get_count(const SimpleArray*);
SimpleArrayData* simple_array_get_data(SimpleArray*);
void simple_array_init(SimpleArray*, uint32_t);
_Bool simple_array_is_equal(const SimpleArray*, const SimpleArray*);
void simple_array_reset(SimpleArray*);
```

### slix (27)

```c
SlixData* slix_alloc(void);
void slix_copy(SlixData*, const SlixData*);
void slix_free(SlixData*);
const Iso15693_3Data* slix_get_base_data(const SlixData*);
uint16_t slix_get_counter(const SlixData*);
const char* slix_get_device_name(const SlixData*, NfcDeviceNameType);
SlixPassword slix_get_password(const SlixData*, SlixPasswordType);
SlixType slix_get_type(const SlixData*);
const uint8_t* slix_get_uid(const SlixData*, size_t*);
_Bool slix_is_block_protected(const SlixData*, SlixPasswordType, uint8_t);
_Bool slix_is_counter_increment_protected(const SlixData*);
_Bool slix_is_equal(const SlixData*, const SlixData*);
_Bool slix_is_privacy_mode(const SlixData*);
_Bool slix_load(SlixData*, FlipperFormat*, uint32_t);
SlixError slix_poller_get_nxp_system_info(SlixPoller*, SlixSystemInfo*);
SlixError slix_poller_get_random_number(SlixPoller*, SlixRandomNumber*);
SlixError slix_poller_read_signature(SlixPoller*, SlixSignature*);
SlixError slix_poller_send_frame(SlixPoller*, const BitBuffer*, BitBuffer*, uint32_t);
SlixError slix_poller_set_password(SlixPoller*, SlixPasswordType, SlixPassword, SlixRandomNumber);
SlixError slix_poller_write_block(SlixPoller*, const uint8_t*, uint8_t, uint8_t);
SlixError slix_poller_write_blocks(SlixPoller*, const uint8_t*, uint16_t, uint8_t);
void slix_reset(SlixData*);
_Bool slix_save(const SlixData*, FlipperFormat*);
_Bool slix_set_uid(SlixData*, const uint8_t*, size_t);
_Bool slix_type_has_features(SlixType, SlixTypeFeatures);
_Bool slix_type_supports_password(SlixType, SlixPasswordType);
_Bool slix_verify(SlixData*, const FuriString*);
```

### snprintf (1)

```c
int snprintf(char*, size_t, const char*, ...);
```

### srand (1)

```c
void srand(unsigned);
```

### sscanf (1)

```c
int sscanf(const char*, const char*, ...);
```

### st25r3916 (23)

```c
void st25r3916_change_reg_bits(const FuriHalSpiBusHandle*, uint8_t, uint8_t, uint8_t);
void st25r3916_change_test_reg_bits(const FuriHalSpiBusHandle*, uint8_t, uint8_t, uint8_t);
_Bool st25r3916_check_reg(const FuriHalSpiBusHandle*, uint8_t, uint8_t, uint8_t);
void st25r3916_clear_reg_bits(const FuriHalSpiBusHandle*, uint8_t, uint8_t);
void st25r3916_direct_cmd(const FuriHalSpiBusHandle*, uint8_t);
uint32_t st25r3916_get_irq(const FuriHalSpiBusHandle*);
void st25r3916_mask_irq(const FuriHalSpiBusHandle*, uint32_t);
void st25r3916_modify_reg(const FuriHalSpiBusHandle*, uint8_t, uint8_t, uint8_t);
void st25r3916_read_burst_regs(const FuriHalSpiBusHandle*, uint8_t, uint8_t*, uint8_t);
_Bool st25r3916_read_fifo(const FuriHalSpiBusHandle*, uint8_t*, size_t, size_t*);
void st25r3916_read_pta_mem(const FuriHalSpiBusHandle*, uint8_t*, size_t);
void st25r3916_read_reg(const FuriHalSpiBusHandle*, uint8_t, uint8_t*);
void st25r3916_read_test_reg(const FuriHalSpiBusHandle*, uint8_t, uint8_t*);
void st25r3916_reg_read_fifo(const FuriHalSpiBusHandle*, uint8_t*, size_t);
void st25r3916_reg_write_fifo(const FuriHalSpiBusHandle*, const uint8_t*, size_t);
void st25r3916_set_reg_bits(const FuriHalSpiBusHandle*, uint8_t, uint8_t);
void st25r3916_write_burst_regs(const FuriHalSpiBusHandle*, uint8_t, const uint8_t*, uint8_t);
void st25r3916_write_fifo(const FuriHalSpiBusHandle*, const uint8_t*, size_t);
void st25r3916_write_pta_mem(const FuriHalSpiBusHandle*, const uint8_t*, size_t);
void st25r3916_write_ptf_mem(const FuriHalSpiBusHandle*, const uint8_t*, size_t);
void st25r3916_write_pttsn_mem(const FuriHalSpiBusHandle*, uint8_t*, size_t);
void st25r3916_write_reg(const FuriHalSpiBusHandle*, uint8_t, uint8_t);
void st25r3916_write_test_reg(const FuriHalSpiBusHandle*, uint8_t, uint8_t);
```

### st25tb (25)

```c
St25tbData* st25tb_alloc(void);
void st25tb_copy(St25tbData*, const St25tbData*);
void st25tb_free(St25tbData*);
St25tbData* st25tb_get_base_data(const St25tbData*);
uint8_t st25tb_get_block_count(St25tbType);
const char* st25tb_get_device_name(const St25tbData*, NfcDeviceNameType);
St25tbType st25tb_get_type_from_uid(const uint8_t*);
const uint8_t* st25tb_get_uid(const St25tbData*, size_t*);
_Bool st25tb_is_equal(const St25tbData*, const St25tbData*);
_Bool st25tb_load(St25tbData*, FlipperFormat*, uint32_t);
St25tbError st25tb_poller_get_uid(St25tbPoller*, uint8_t*);
St25tbError st25tb_poller_halt(St25tbPoller*);
St25tbError st25tb_poller_initiate(St25tbPoller*, uint8_t*);
St25tbError st25tb_poller_read_block(St25tbPoller*, uint32_t*, uint8_t);
St25tbError st25tb_poller_select(St25tbPoller*, uint8_t*);
St25tbError st25tb_poller_send_frame(St25tbPoller*, const BitBuffer*, BitBuffer*, uint32_t);
St25tbError st25tb_poller_sync_detect_type(Nfc*, St25tbType*);
St25tbError st25tb_poller_sync_read(Nfc*, St25tbData*);
St25tbError st25tb_poller_sync_read_block(Nfc*, uint8_t, uint32_t*);
St25tbError st25tb_poller_sync_write_block(Nfc*, uint8_t, uint32_t);
St25tbError st25tb_poller_write_block(St25tbPoller*, uint32_t, uint8_t);
void st25tb_reset(St25tbData*);
_Bool st25tb_save(const St25tbData*, FlipperFormat*);
_Bool st25tb_set_uid(St25tbData*, const uint8_t*, size_t);
_Bool st25tb_verify(St25tbData*, const FuriString*);
```

### storage (55)

```c
FS_Error storage_common_copy(Storage*, const char*, const char*);
_Bool storage_common_equivalent_path(Storage*, const char*, const char*);
_Bool storage_common_exists(Storage*, const char*);
FS_Error storage_common_fs_info(Storage*, const char*, uint64_t*, uint64_t*);
_Bool storage_common_is_subdir(Storage*, const char*, const char*);
FS_Error storage_common_merge(Storage*, const char*, const char*);
FS_Error storage_common_migrate(Storage*, const char*, const char*);
FS_Error storage_common_mkdir(Storage*, const char*);
FS_Error storage_common_remove(Storage*, const char*);
FS_Error storage_common_rename(Storage*, const char*, const char*);
FS_Error storage_common_rename_safe(Storage*, const char*, const char*);
void storage_common_resolve_path_and_ensure_app_directory(Storage*, FuriString*);
FS_Error storage_common_stat(Storage*, const char*, FileInfo*);
FS_Error storage_common_timestamp(Storage*, const char*, uint32_t*);
_Bool storage_dir_close(File*);
_Bool storage_dir_exists(Storage*, const char*);
_Bool storage_dir_open(File*, const char*);
_Bool storage_dir_read(File*, FileInfo*, char*, uint16_t);
const char* storage_error_get_desc(FS_Error);
File* storage_file_alloc(Storage*);
_Bool storage_file_close(File*);
_Bool storage_file_copy_to_file(File*, File*, size_t);
_Bool storage_file_eof(File*);
_Bool storage_file_exists(Storage*, const char*);
_Bool storage_file_expand(File*, uint64_t);
void storage_file_free(File*);
FS_Error storage_file_get_error(File*);
const char* storage_file_get_error_desc(File*);
_Bool storage_file_is_dir(File*);
_Bool storage_file_is_open(File*);
_Bool storage_file_open(File*, const char*, FS_AccessMode, FS_OpenMode);
size_t storage_file_read(File*, void*, size_t);
_Bool storage_file_seek(File*, uint32_t, _Bool);
uint64_t storage_file_size(File*);
_Bool storage_file_sync(File*);
uint64_t storage_file_tell(File*);
_Bool storage_file_truncate(File*);
size_t storage_file_write(File*, const void*, size_t);
void storage_get_next_filename(Storage*, const char*, const char*, const char*, FuriString*, uint8_t);
FuriPubSub* storage_get_pubsub(Storage*);
FS_Error storage_int_backup(Storage*, const char*);
FS_Error storage_int_restore(Storage*, const char*, StorageNameConverter);
FS_Error storage_sd_format(Storage*);
FS_Error storage_sd_info(Storage*, SDInfo*);
FS_Error storage_sd_mount(Storage*);
FS_Error storage_sd_status(Storage*);
FS_Error storage_sd_unmount(Storage*);
_Bool storage_simply_mkdir(Storage*, const char*);
_Bool storage_simply_remove(Storage*, const char*);
_Bool storage_simply_remove_recursive(Storage*, const char*);
FS_Error storage_virtual_format(Storage*);
FS_Error storage_virtual_init(Storage*, File*);
FS_Error storage_virtual_mount(Storage*);
FS_Error storage_virtual_quit(Storage*);
FS_Error storage_virtual_unmount(Storage*);
```

### str (2)

```c
void str_buffer_clear_all_clones(StrBuffer*);
const char* str_buffer_make_owned_clone(StrBuffer*, const char*);
```

### strcasecmp (1)

```c
int strcasecmp(const char*, const char*);
```

### strcasestr (1)

```c
char* strcasestr(const char*, const char*);
```

### strcat (1)

```c
char* strcat(char*, const char*);
```

### strchr (1)

```c
char* strchr(const char*, int);
```

### strcmp (1)

```c
int strcmp(const char*, const char*);
```

### strcpy (1)

```c
char* strcpy(char*, const char*);
```

### strcspn (1)

```c
size_t strcspn(const char*, const char*);
```

### strdup (1)

```c
char* strdup(const char*);
```

### stream (35)

```c
void stream_clean(Stream*);
size_t stream_copy(Stream*, Stream*, size_t);
size_t stream_copy_full(Stream*, Stream*);
_Bool stream_delete(Stream*, size_t);
_Bool stream_delete_and_insert(Stream*, size_t, StreamWriteCB, const void*);
_Bool stream_delete_and_insert_char(Stream*, size_t, char);
_Bool stream_delete_and_insert_cstring(Stream*, size_t, const char*);
_Bool stream_delete_and_insert_format(Stream*, size_t, const char*, ...);
_Bool stream_delete_and_insert_string(Stream*, size_t, FuriString*);
_Bool stream_delete_and_insert_vaformat(Stream*, size_t, const char*, va_list);
void stream_dump_data(Stream*);
_Bool stream_eof(Stream*);
void stream_free(Stream*);
_Bool stream_insert(Stream*, const uint8_t*, size_t);
_Bool stream_insert_char(Stream*, char);
_Bool stream_insert_cstring(Stream*, const char*);
_Bool stream_insert_format(Stream*, const char*, ...);
_Bool stream_insert_string(Stream*, FuriString*);
_Bool stream_insert_vaformat(Stream*, const char*, va_list);
size_t stream_load_from_file(Stream*, Storage*, const char*);
size_t stream_read(Stream*, uint8_t*, size_t);
_Bool stream_read_line(Stream*, FuriString*);
_Bool stream_rewind(Stream*);
size_t stream_save_to_file(Stream*, Storage*, const char*, FS_OpenMode);
_Bool stream_seek(Stream*, int32_t, StreamOffset);
_Bool stream_seek_to_char(Stream*, char, StreamDirection);
size_t stream_size(Stream*);
_Bool stream_split(Stream*, Stream*, Stream*);
size_t stream_tell(Stream*);
size_t stream_write(Stream*, const uint8_t*, size_t);
size_t stream_write_char(Stream*, char);
size_t stream_write_cstring(Stream*, const char*);
size_t stream_write_format(Stream*, const char*, ...);
size_t stream_write_string(Stream*, FuriString*);
size_t stream_write_vaformat(Stream*, const char*, va_list);
```

### string (1)

```c
Stream* string_stream_alloc(void);
```

### strint (6)

```c
StrintParseError strint_to_int16(const char*, char**, int16_t*, uint8_t);
StrintParseError strint_to_int32(const char*, char**, int32_t*, uint8_t);
StrintParseError strint_to_int64(const char*, char**, int64_t*, uint8_t);
StrintParseError strint_to_uint16(const char*, char**, uint16_t*, uint8_t);
StrintParseError strint_to_uint32(const char*, char**, uint32_t*, uint8_t);
StrintParseError strint_to_uint64(const char*, char**, uint64_t*, uint8_t);
```

### strlcat (1)

```c
size_t strlcat(char*, const char*, size_t);
```

### strlcpy (1)

```c
size_t strlcpy(char*, const char*, size_t);
```

### strlen (1)

```c
size_t strlen(const char*);
```

### strncasecmp (1)

```c
int strncasecmp(const char*, const char*, size_t);
```

### strncmp (1)

```c
int strncmp(const char*, const char*, size_t);
```

### strncpy (1)

```c
char* strncpy(char*, const char*, size_t);
```

### strnlen (1)

```c
size_t strnlen(const char*, size_t);
```

### strrchr (1)

```c
char* strrchr(const char*, int);
```

### strspn (1)

```c
size_t strspn(const char*, const char*);
```

### strstr (1)

```c
char* strstr(const char*, const char*);
```

### strtod (1)

```c
double strtod(const char*, char**);
```

### strtof (1)

```c
float strtof(const char*, char**);
```

### strtok (2)

```c
char* strtok(char*, const char*);
char* strtok_r(char*, const char*, char**);
```

### strtol (1)

```c
long strtol(const char*, char**, int);
```

### strtoul (1)

```c
unsigned long strtoul(const char*, char**, int);
```

### strtoull (1)

```c
unsigned long long strtoull(const char*, char**, int);
```

### subghz (191)

```c
SubGhzProtocolStatus subghz_block_generic_deserialize(SubGhzBlockGeneric*, FlipperFormat*);
SubGhzProtocolStatus subghz_block_generic_deserialize_check_count_bit(SubGhzBlockGeneric*, FlipperFormat*, uint16_t);
void subghz_block_generic_get_preset_name(const char*, FuriString*);
_Bool subghz_block_generic_global_button_override_get(uint8_t*);
void subghz_block_generic_global_button_override_set(uint8_t);
_Bool subghz_block_generic_global_counter_override_get(uint32_t*);
void subghz_block_generic_global_counter_override_set(uint32_t);
void subghz_block_generic_global_reset(void*);
SubGhzProtocolStatus subghz_block_generic_serialize(SubGhzBlockGeneric*, FlipperFormat*, SubGhzRadioPreset*);
uint8_t subghz_custom_btn_get(void);
uint8_t subghz_custom_btn_get_original(void);
_Bool subghz_custom_btn_is_allowed(void);
_Bool subghz_custom_btn_set(uint8_t);
void subghz_custom_btns_reset(void);
_Bool subghz_devices_begin(const SubGhzDevice*);
SubGhzTx subghz_devices_check_tx(const SubGhzDevice*, uint32_t);
void subghz_devices_deinit(void);
void subghz_devices_end(const SubGhzDevice*);
void subghz_devices_flush_rx(const SubGhzDevice*);
void subghz_devices_flush_tx(const SubGhzDevice*);
const SubGhzDevice* subghz_devices_get_by_name(const char*);
const GpioPin* subghz_devices_get_data_gpio(const SubGhzDevice*);
uint8_t subghz_devices_get_lqi(const SubGhzDevice*);
const char* subghz_devices_get_name(const SubGhzDevice*);
float subghz_devices_get_rssi(const SubGhzDevice*);
void subghz_devices_idle(const SubGhzDevice*);
void subghz_devices_init(void);
_Bool subghz_devices_is_async_complete_tx(const SubGhzDevice*);
_Bool subghz_devices_is_connect(const SubGhzDevice*);
_Bool subghz_devices_is_frequency_valid(const SubGhzDevice*, uint32_t);
_Bool subghz_devices_is_rx_data_crc_valid(const SubGhzDevice*);
void subghz_devices_load_preset(const SubGhzDevice*, FuriHalSubGhzPreset, uint8_t*);
void subghz_devices_read_packet(const SubGhzDevice*, uint8_t*, uint8_t*);
void subghz_devices_reset(const SubGhzDevice*);
_Bool subghz_devices_rx_pipe_not_empty(const SubGhzDevice*);
void subghz_devices_set_async_mirror_pin(const SubGhzDevice*, const GpioPin*);
uint32_t subghz_devices_set_frequency(const SubGhzDevice*, uint32_t);
void subghz_devices_set_rx(const SubGhzDevice*);
_Bool subghz_devices_set_tx(const SubGhzDevice*);
void subghz_devices_sleep(const SubGhzDevice*);
void subghz_devices_start_async_rx(const SubGhzDevice*, void*, void*);
_Bool subghz_devices_start_async_tx(const SubGhzDevice*, void*, void*);
void subghz_devices_stop_async_rx(const SubGhzDevice*);
void subghz_devices_stop_async_tx(const SubGhzDevice*);
void subghz_devices_write_packet(const SubGhzDevice*, const uint8_t*, uint8_t);
SubGhzEnvironment* subghz_environment_alloc(void);
void subghz_environment_free(SubGhzEnvironment*);
const char* subghz_environment_get_alutech_at_4n_rainbow_table_file_name(SubGhzEnvironment*);
const char* subghz_environment_get_came_atomo_rainbow_table_file_name(SubGhzEnvironment*);
SubGhzKeystore* subghz_environment_get_keystore(SubGhzEnvironment*);
const char* subghz_environment_get_nice_flor_s_rainbow_table_file_name(SubGhzEnvironment*);
const char* subghz_environment_get_protocol_name_registry(SubGhzEnvironment*, size_t);
const SubGhzProtocolRegistry* subghz_environment_get_protocol_registry(SubGhzEnvironment*);
_Bool subghz_environment_load_keystore(SubGhzEnvironment*, const char*);
void subghz_environment_reset_keeloq(SubGhzEnvironment*);
void subghz_environment_set_alutech_at_4n_rainbow_table_file_name(SubGhzEnvironment*, const char*);
void subghz_environment_set_came_atomo_rainbow_table_file_name(SubGhzEnvironment*, const char*);
void subghz_environment_set_nice_flor_s_rainbow_table_file_name(SubGhzEnvironment*, const char*);
void subghz_environment_set_protocol_registry(SubGhzEnvironment*, const SubGhzProtocolRegistry*);
SubGhzFileEncoderWorker* subghz_file_encoder_worker_alloc(void);
void subghz_file_encoder_worker_callback_end(SubGhzFileEncoderWorker*, SubGhzFileEncoderWorkerCallbackEnd, void*);
void subghz_file_encoder_worker_free(SubGhzFileEncoderWorker*);
LevelDuration subghz_file_encoder_worker_get_level_duration(void*);
void subghz_file_encoder_worker_get_text_progress(SubGhzFileEncoderWorker*, FuriString*);
_Bool subghz_file_encoder_worker_is_running(SubGhzFileEncoderWorker*);
_Bool subghz_file_encoder_worker_start(SubGhzFileEncoderWorker*, const char*, const char*);
void subghz_file_encoder_worker_stop(SubGhzFileEncoderWorker*);
SubGhzKeystore* subghz_keystore_alloc(void);
void subghz_keystore_free(SubGhzKeystore*);
SubGhzKeyArray_t* subghz_keystore_get_data(SubGhzKeystore*);
_Bool subghz_keystore_load(SubGhzKeystore*, const char*);
_Bool subghz_keystore_raw_encrypted_save(const char*, const char*, uint8_t*);
_Bool subghz_keystore_raw_get_data(const char*, size_t, uint8_t*, size_t);
void subghz_keystore_reset_kl(SubGhzKeystore*);
_Bool subghz_keystore_save(SubGhzKeystore*, const char*, uint8_t*);
_Bool subghz_protocol_alutech_at_4n_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, SubGhzRadioPreset*);
_Bool subghz_protocol_beninca_arc_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint32_t, SubGhzRadioPreset*);
void subghz_protocol_blocks_add_bit(SubGhzBlockDecoder*, uint8_t);
uint8_t subghz_protocol_blocks_add_bytes(const uint8_t[], size_t);
void subghz_protocol_blocks_add_to_128_bit(SubGhzBlockDecoder*, uint8_t, uint64_t*);
uint16_t subghz_protocol_blocks_crc16(const uint8_t[], size_t, uint16_t, uint16_t);
uint16_t subghz_protocol_blocks_crc16lsb(const uint8_t[], size_t, uint16_t, uint16_t);
uint8_t subghz_protocol_blocks_crc4(const uint8_t[], size_t, uint8_t, uint8_t);
uint8_t subghz_protocol_blocks_crc7(const uint8_t[], size_t, uint8_t, uint8_t);
uint8_t subghz_protocol_blocks_crc8(const uint8_t[], size_t, uint8_t, uint8_t);
uint8_t subghz_protocol_blocks_crc8le(const uint8_t[], size_t, uint8_t, uint8_t);
_Bool subghz_protocol_blocks_get_bit_array(uint8_t[], size_t);
uint8_t subghz_protocol_blocks_get_hash_data(SubGhzBlockDecoder*, size_t);
uint32_t subghz_protocol_blocks_get_hash_data_long(SubGhzBlockDecoder*, size_t);
uint8_t subghz_protocol_blocks_get_parity(uint64_t, uint8_t);
size_t subghz_protocol_blocks_get_upload_from_bit_array(uint8_t[], size_t, LevelDuration*, size_t, uint32_t, SubGhzProtocolBlockAlignBit);
uint16_t subghz_protocol_blocks_lfsr_digest16(const uint8_t[], size_t, uint16_t, uint16_t);
uint8_t subghz_protocol_blocks_lfsr_digest8(const uint8_t[], size_t, uint8_t, uint8_t);
uint8_t subghz_protocol_blocks_lfsr_digest8_reflect(const uint8_t[], size_t, uint8_t, uint8_t);
uint8_t subghz_protocol_blocks_parity8(uint8_t);
uint8_t subghz_protocol_blocks_parity_bytes(const uint8_t[], size_t);
uint64_t subghz_protocol_blocks_reverse_key(uint64_t, uint8_t);
void subghz_protocol_blocks_set_bit_array(_Bool, uint8_t[], size_t, size_t);
uint8_t subghz_protocol_blocks_xor_bytes(const uint8_t[], size_t);
_Bool subghz_protocol_came_atomo_create_data(void*, FlipperFormat*, uint32_t, uint16_t, SubGhzRadioPreset*);
SubGhzProtocolStatus subghz_protocol_decoder_base_deserialize(SubGhzProtocolDecoderBase*, FlipperFormat*);
uint8_t subghz_protocol_decoder_base_get_hash_data(SubGhzProtocolDecoderBase*);
uint32_t subghz_protocol_decoder_base_get_hash_data_long(SubGhzProtocolDecoderBase*);
_Bool subghz_protocol_decoder_base_get_string(SubGhzProtocolDecoderBase*, FuriString*);
SubGhzProtocolStatus subghz_protocol_decoder_base_serialize(SubGhzProtocolDecoderBase*, FlipperFormat*, SubGhzRadioPreset*);
void subghz_protocol_decoder_bin_raw_data_input_rssi(SubGhzProtocolDecoderBinRAW*, float);
void* subghz_protocol_decoder_raw_alloc(SubGhzEnvironment*);
SubGhzProtocolStatus subghz_protocol_decoder_raw_deserialize(void*, FlipperFormat*);
void subghz_protocol_decoder_raw_feed(void*, _Bool, uint32_t);
void subghz_protocol_decoder_raw_free(void*);
void subghz_protocol_decoder_raw_get_string(void*, FuriString*);
void subghz_protocol_decoder_raw_reset(void*);
_Bool subghz_protocol_ditec_gol4_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, SubGhzRadioPreset*);
void* subghz_protocol_encoder_raw_alloc(SubGhzEnvironment*);
SubGhzProtocolStatus subghz_protocol_encoder_raw_deserialize(void*, FlipperFormat*);
void subghz_protocol_encoder_raw_free(void*);
void subghz_protocol_encoder_raw_stop(void*);
LevelDuration subghz_protocol_encoder_raw_yield(void*);
_Bool subghz_protocol_faac_slh_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint32_t, uint32_t, const char*, SubGhzRadioPreset*);
_Bool subghz_protocol_jarolift_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, SubGhzRadioPreset*);
_Bool subghz_protocol_keeloq_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, const char*, SubGhzRadioPreset*);
_Bool subghz_protocol_keeloq_seed_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, uint32_t, const char*, SubGhzRadioPreset*);
_Bool subghz_protocol_kinggates_stylo_4k_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, SubGhzRadioPreset*);
uint8_t subghz_protocol_marantec_crc8(uint8_t*, size_t);
_Bool subghz_protocol_nice_flor_s_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, SubGhzRadioPreset*, _Bool);
_Bool subghz_protocol_phoenix_v2_create_data(void*, FlipperFormat*, uint32_t, uint16_t, SubGhzRadioPreset*);
void subghz_protocol_raw_file_encoder_worker_set_callback_end(SubGhzProtocolEncoderRAW*, SubGhzProtocolEncoderRAWCallbackEnd, void*);
void subghz_protocol_raw_gen_fff_data(FlipperFormat*, const char*, const char*);
size_t subghz_protocol_raw_get_sample_write(SubGhzProtocolDecoderRAW*);
_Bool subghz_protocol_raw_save_to_file_init(SubGhzProtocolDecoderRAW*, const char*, SubGhzRadioPreset*);
void subghz_protocol_raw_save_to_file_pause(SubGhzProtocolDecoderRAW*, _Bool);
void subghz_protocol_raw_save_to_file_stop(SubGhzProtocolDecoderRAW*);
size_t subghz_protocol_registry_count(const SubGhzProtocolRegistry*);
const SubGhzProtocol* subghz_protocol_registry_get_by_index(const SubGhzProtocolRegistry*, size_t);
const SubGhzProtocol* subghz_protocol_registry_get_by_name(const SubGhzProtocolRegistry*, const char*);
_Bool subghz_protocol_secplus_v1_check_fixed(uint32_t);
_Bool subghz_protocol_secplus_v2_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint32_t, SubGhzRadioPreset*);
_Bool subghz_protocol_somfy_keytis_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, SubGhzRadioPreset*);
_Bool subghz_protocol_somfy_telis_create_data(void*, FlipperFormat*, uint32_t, uint8_t, uint16_t, SubGhzRadioPreset*);
SubGhzReceiver* subghz_receiver_alloc_init(SubGhzEnvironment*);
void subghz_receiver_decode(SubGhzReceiver*, _Bool, uint32_t);
void subghz_receiver_free(SubGhzReceiver*);
void subghz_receiver_reset(SubGhzReceiver*);
SubGhzProtocolDecoderBase* subghz_receiver_search_decoder_base_by_name(SubGhzReceiver*, const char*);
void subghz_receiver_set_filter(SubGhzReceiver*, SubGhzProtocolFlag);
void subghz_receiver_set_ignore_filter(SubGhzReceiver*, SubGhzProtocolFilter);
void subghz_receiver_set_rx_callback(SubGhzReceiver*, SubGhzReceiverCallback, void*);
SubGhzSetting* subghz_setting_alloc(void);
uint8_t subghz_setting_customs_presets_to_log(SubGhzSetting*);
_Bool subghz_setting_delete_custom_preset(SubGhzSetting*, const char*);
void subghz_setting_free(SubGhzSetting*);
uint32_t subghz_setting_get_default_frequency(SubGhzSetting*);
uint32_t subghz_setting_get_frequency(SubGhzSetting*, size_t);
size_t subghz_setting_get_frequency_count(SubGhzSetting*);
uint32_t subghz_setting_get_frequency_default_index(SubGhzSetting*);
uint32_t subghz_setting_get_hopper_frequency(SubGhzSetting*, size_t);
size_t subghz_setting_get_hopper_frequency_count(SubGhzSetting*);
int subghz_setting_get_inx_preset_by_name(SubGhzSetting*, const char*);
size_t subghz_setting_get_preset_count(SubGhzSetting*);
uint8_t* subghz_setting_get_preset_data(SubGhzSetting*, size_t);
uint8_t* subghz_setting_get_preset_data_by_name(SubGhzSetting*, const char*);
size_t subghz_setting_get_preset_data_size(SubGhzSetting*, size_t);
const char* subghz_setting_get_preset_name(SubGhzSetting*, size_t);
void subghz_setting_load(SubGhzSetting*, const char*);
_Bool subghz_setting_load_custom_preset(SubGhzSetting*, const char*, FlipperFormat*);
void subghz_setting_set_default_frequency(SubGhzSetting*, uint32_t);
SubGhzTransmitter* subghz_transmitter_alloc_init(SubGhzEnvironment*, const char*);
SubGhzProtocolStatus subghz_transmitter_deserialize(SubGhzTransmitter*, FlipperFormat*);
void subghz_transmitter_free(SubGhzTransmitter*);
SubGhzProtocolEncoderBase* subghz_transmitter_get_protocol_instance(SubGhzTransmitter*);
_Bool subghz_transmitter_stop(SubGhzTransmitter*);
LevelDuration subghz_transmitter_yield(void*);
SubGhzTxRxWorker* subghz_tx_rx_worker_alloc(void);
size_t subghz_tx_rx_worker_available(SubGhzTxRxWorker*);
void subghz_tx_rx_worker_free(SubGhzTxRxWorker*);
_Bool subghz_tx_rx_worker_is_running(SubGhzTxRxWorker*);
size_t subghz_tx_rx_worker_read(SubGhzTxRxWorker*, uint8_t*, size_t);
void subghz_tx_rx_worker_set_callback_have_read(SubGhzTxRxWorker*, SubGhzTxRxWorkerCallbackHaveRead, void*);
_Bool subghz_tx_rx_worker_start(SubGhzTxRxWorker*, const SubGhzDevice*, uint32_t);
void subghz_tx_rx_worker_stop(SubGhzTxRxWorker*);
_Bool subghz_tx_rx_worker_write(SubGhzTxRxWorker*, uint8_t*, size_t);
SubGhzWorker* subghz_worker_alloc(void);
void subghz_worker_free(SubGhzWorker*);
_Bool subghz_worker_is_running(SubGhzWorker*);
void subghz_worker_rx_callback(_Bool, uint32_t, void*);
void subghz_worker_set_context(SubGhzWorker*, void*);
void subghz_worker_set_filter(SubGhzWorker*, uint16_t);
void subghz_worker_set_overrun_callback(SubGhzWorker*, SubGhzWorkerOverrunCallback);
void subghz_worker_set_pair_callback(SubGhzWorker*, SubGhzWorkerPairCallback);
void subghz_worker_start(SubGhzWorker*);
void subghz_worker_stop(SubGhzWorker*);
```

### submenu (13)

```c
void submenu_add_item(Submenu*, const char*, uint32_t, SubmenuItemCallback, void*);
void submenu_add_item_ex(Submenu*, const char*, uint32_t, SubmenuItemCallbackEx, void*);
void submenu_add_lockable_item(Submenu*, const char*, uint32_t, SubmenuItemCallback, void*, _Bool, const char*);
Submenu* submenu_alloc(void);
void submenu_change_item_label(Submenu*, uint32_t, const char*);
void submenu_free(Submenu*);
uint32_t submenu_get_selected_item(Submenu*);
View* submenu_get_view(Submenu*);
void submenu_remove_item(Submenu*, uint32_t);
void submenu_reset(Submenu*);
void submenu_set_header(Submenu*, const char*);
void submenu_set_orientation(Submenu*, ViewOrientation);
void submenu_set_selected_item(Submenu*, uint32_t);
```

### t5577 (3)

```c
void t5577_write(LFRFIDT5577*);
void t5577_write_with_mask(LFRFIDT5577*, uint8_t, _Bool, uint32_t);
void t5577_write_with_pass(LFRFIDT5577*, uint32_t);
```

### tar (18)

```c
_Bool tar_archive_add_dir(TarArchive*, const char*, const char*);
_Bool tar_archive_add_file(TarArchive*, const char*, const char*, const int32_t);
TarArchive* tar_archive_alloc(Storage*);
_Bool tar_archive_dir_add_element(TarArchive*, const char*);
_Bool tar_archive_file_add_data_block(TarArchive*, const uint8_t*, const int32_t);
_Bool tar_archive_file_add_header(TarArchive*, const char*, const int32_t);
_Bool tar_archive_file_finalize(TarArchive*);
_Bool tar_archive_finalize(TarArchive*);
void tar_archive_free(TarArchive*);
int32_t tar_archive_get_entries_count(TarArchive*);
TarOpenMode tar_archive_get_mode_for_path(const char*);
_Bool tar_archive_get_read_progress(TarArchive*, int32_t*, int32_t*);
_Bool tar_archive_open(TarArchive*, const char*, TarOpenMode);
void tar_archive_set_file_callback(TarArchive*, tar_unpack_file_cb, void*);
void tar_archive_set_read_callback(TarArchive*, tar_unpack_read_cb, void*);
_Bool tar_archive_store_data(TarArchive*, const char*, const uint8_t*, const int32_t);
_Bool tar_archive_unpack_file(TarArchive*, const char*, const char*);
_Bool tar_archive_unpack_to(TarArchive*, const char*, TarArchiveNameConverter);
```

### text (18)

```c
TextBox* text_box_alloc(void);
void text_box_free(TextBox*);
View* text_box_get_view(TextBox*);
void text_box_reset(TextBox*);
void text_box_set_focus(TextBox*, TextBoxFocus);
void text_box_set_font(TextBox*, TextBoxFont);
void text_box_set_text(TextBox*, const char*);
TextInput* text_input_alloc(void);
void text_input_free(TextInput*);
TextInputValidatorCallback text_input_get_validator_callback(TextInput*);
void* text_input_get_validator_callback_context(TextInput*);
View* text_input_get_view(TextInput*);
void text_input_reset(TextInput*);
void text_input_set_header_text(TextInput*, const char*);
void text_input_set_minimum_length(TextInput*, size_t);
void text_input_set_result_callback(TextInput*, TextInputCallback, void*, char*, size_t, _Bool);
void text_input_set_validator(TextInput*, TextInputValidatorCallback, void*);
void text_input_show_illegal_symbols(TextInput*, _Bool);
```

### type (12)

```c
Type4TagData* type_4_tag_alloc(void);
void type_4_tag_copy(Type4TagData*, const Type4TagData*);
void type_4_tag_free(Type4TagData*);
Iso14443_4aData* type_4_tag_get_base_data(const Type4TagData*);
const char* type_4_tag_get_device_name(const Type4TagData*, NfcDeviceNameType);
const uint8_t* type_4_tag_get_uid(const Type4TagData*, size_t*);
_Bool type_4_tag_is_equal(const Type4TagData*, const Type4TagData*);
_Bool type_4_tag_load(Type4TagData*, FlipperFormat*, uint32_t);
void type_4_tag_reset(Type4TagData*);
_Bool type_4_tag_save(const Type4TagData*, FlipperFormat*);
_Bool type_4_tag_set_uid(Type4TagData*, const uint8_t*, size_t);
_Bool type_4_tag_verify(Type4TagData*, const FuriString*);
```

### uint8 (1)

```c
void uint8_to_hex_chars(const uint8_t*, uint8_t*, int);
```

### validator (3)

```c
ValidatorIsFile* validator_is_file_alloc_init(const char*, const char*, const char*);
_Bool validator_is_file_callback(const char*, FuriString*, void*);
void validator_is_file_free(ValidatorIsFile*);
```

### value (4)

```c
size_t value_index_bool(const _Bool, const _Bool[], size_t);
size_t value_index_float(const float, const float[], size_t);
size_t value_index_int32(const int32_t, const int32_t[], size_t);
size_t value_index_uint32(const uint32_t, const uint32_t[], size_t);
```

### variable (17)

```c
void* variable_item_get_context(VariableItem*);
uint8_t variable_item_get_current_value_index(VariableItem*);
VariableItem* variable_item_list_add(VariableItemList*, const char*, uint8_t, VariableItemChangeCallback, void*);
VariableItemList* variable_item_list_alloc(void);
void variable_item_list_free(VariableItemList*);
VariableItem* variable_item_list_get(VariableItemList*, uint8_t);
uint8_t variable_item_list_get_selected_item_index(VariableItemList*);
View* variable_item_list_get_view(VariableItemList*);
void variable_item_list_reset(VariableItemList*);
void variable_item_list_set_enter_callback(VariableItemList*, VariableItemListEnterCallback, void*);
void variable_item_list_set_header(VariableItemList*, const char*);
void variable_item_list_set_selected_item(VariableItemList*, uint8_t);
void variable_item_set_current_value_index(VariableItem*, uint8_t);
void variable_item_set_current_value_text(VariableItem*, const char*);
void variable_item_set_item_label(VariableItem*, const char*);
void variable_item_set_locked(VariableItem*, _Bool, const char*);
void variable_item_set_values_count(VariableItem*, uint8_t);
```

### varint (6)

```c
size_t varint_int32_length(int32_t);
size_t varint_int32_pack(int32_t, uint8_t*);
size_t varint_int32_unpack(int32_t*, const uint8_t*, size_t);
size_t varint_uint32_length(uint32_t);
size_t varint_uint32_pack(uint32_t, uint8_t*);
size_t varint_uint32_unpack(uint32_t*, const uint8_t*, size_t);
```

### version (10)

```c
const Version* version_get(void);
const char* version_get_builddate(const Version*);
_Bool version_get_dirty_flag(const Version*);
const char* version_get_firmware_origin(const Version*);
const char* version_get_git_origin(const Version*);
const char* version_get_gitbranch(const Version*);
const char* version_get_gitbranchnum(const Version*);
const char* version_get_githash(const Version*);
uint8_t version_get_target(const Version*);
const char* version_get_version(const Version*);
```

### view (65)

```c
View* view_alloc(void);
void view_allocate_model(View*, ViewModelType, size_t);
void view_commit_model(View*, _Bool);
void view_dispatcher_add_view(ViewDispatcher*, uint32_t, View*);
ViewDispatcher* view_dispatcher_alloc(void);
ViewDispatcher* view_dispatcher_alloc_ex(FuriEventLoop*);
void view_dispatcher_attach_to_gui(ViewDispatcher*, Gui*, ViewDispatcherType);
void view_dispatcher_enable_queue(ViewDispatcher*);
void view_dispatcher_free(ViewDispatcher*);
FuriEventLoop* view_dispatcher_get_event_loop(ViewDispatcher*);
void view_dispatcher_remove_view(ViewDispatcher*, uint32_t);
void view_dispatcher_run(ViewDispatcher*);
void view_dispatcher_send_custom_event(ViewDispatcher*, uint32_t);
void view_dispatcher_send_to_back(ViewDispatcher*);
void view_dispatcher_send_to_front(ViewDispatcher*);
void view_dispatcher_set_custom_event_callback(ViewDispatcher*, ViewDispatcherCustomEventCallback);
void view_dispatcher_set_event_callback_context(ViewDispatcher*, void*);
void view_dispatcher_set_navigation_event_callback(ViewDispatcher*, ViewDispatcherNavigationEventCallback);
void view_dispatcher_set_tick_event_callback(ViewDispatcher*, ViewDispatcherTickEventCallback, uint32_t);
void view_dispatcher_stop(ViewDispatcher*);
void view_dispatcher_switch_to_view(ViewDispatcher*, uint32_t);
void view_free(View*);
void view_free_model(View*);
void* view_get_model(View*);
ViewHolder* view_holder_alloc(void);
void view_holder_attach_to_gui(ViewHolder*, Gui*);
void view_holder_free(ViewHolder*);
void* view_holder_get_free_context(ViewHolder*);
void view_holder_send_to_back(ViewHolder*);
void view_holder_send_to_front(ViewHolder*);
void view_holder_set_back_callback(ViewHolder*, BackCallback, void*);
void view_holder_set_free_callback(ViewHolder*, FreeCallback, void*);
void view_holder_set_view(ViewHolder*, View*);
void view_holder_update(View*, void*);
ViewPort* view_port_alloc(void);
void view_port_ascii_callback_set(ViewPort*, ViewPortAsciiCallback, void*);
void view_port_draw_callback_set(ViewPort*, ViewPortDrawCallback, void*);
void view_port_enabled_set(ViewPort*, _Bool);
void view_port_free(ViewPort*);
uint8_t view_port_get_height(const ViewPort*);
ViewPortOrientation view_port_get_orientation(const ViewPort*);
uint8_t view_port_get_width(const ViewPort*);
void view_port_input_callback_set(ViewPort*, ViewPortInputCallback, void*);
_Bool view_port_is_enabled(const ViewPort*);
void view_port_set_height(ViewPort*, uint8_t);
void view_port_set_orientation(ViewPort*, ViewPortOrientation);
void view_port_set_width(ViewPort*, uint8_t);
void view_port_update(ViewPort*);
void view_set_ascii_callback(View*, ViewAsciiCallback);
void view_set_context(View*, void*);
void view_set_custom_callback(View*, ViewCustomCallback);
void view_set_draw_callback(View*, ViewDrawCallback);
void view_set_enter_callback(View*, ViewCallback);
void view_set_exit_callback(View*, ViewCallback);
void view_set_input_callback(View*, ViewInputCallback);
void view_set_orientation(View*, ViewOrientation);
void view_set_previous_callback(View*, ViewNavigationCallback);
void view_set_update_callback(View*, ViewUpdateCallback);
void view_set_update_callback_context(View*, void*);
void view_stack_add_view(ViewStack*, View*);
ViewStack* view_stack_alloc(void);
void view_stack_free(ViewStack*);
View* view_stack_get_view(ViewStack*);
void view_stack_remove_view(ViewStack*, View*);
void view_tie_icon_animation(View*, IconAnimation*);
```

### widget (13)

```c
void widget_add_button_element(Widget*, GuiButtonType, const char*, ButtonCallback, void*);
void widget_add_circle_element(Widget*, uint8_t, uint8_t, uint8_t, _Bool);
void widget_add_icon_element(Widget*, uint8_t, uint8_t, const Icon*);
void widget_add_line_element(Widget*, uint8_t, uint8_t, uint8_t, uint8_t);
void widget_add_rect_element(Widget*, uint8_t, uint8_t, uint8_t, uint8_t, uint8_t, _Bool);
void widget_add_string_element(Widget*, uint8_t, uint8_t, Align, Align, Font, const char*);
void widget_add_string_multiline_element(Widget*, uint8_t, uint8_t, Align, Align, Font, const char*);
WidgetElement* widget_add_text_box_element(Widget*, uint8_t, uint8_t, uint8_t, uint8_t, Align, Align, const char*, _Bool);
void widget_add_text_scroll_element(Widget*, uint8_t, uint8_t, uint8_t, uint8_t, const char*);
Widget* widget_alloc(void);
void widget_free(Widget*);
View* widget_get_view(Widget*);
void widget_reset(Widget*);
```

## Variables disponibles

```c
extern const Icon A_125khz_14;
extern const Icon A_Alarm_47x39;
extern const Icon A_BadUsb_14;
extern const Icon A_GPIO_14;
extern const Icon A_Infrared_14;
extern const Icon A_Levelup_128x64;
extern const Icon A_Loading_24;
extern const Icon A_Momentum_14;
extern const Icon A_NFC_14;
extern const Icon A_Plugins_14;
extern const Icon A_Round_loader_8x8;
extern const Icon A_Settings_14;
extern const Icon A_Sub1ghz_14;
extern const Icon A_U2F_14;
extern const Icon A_iButton_14;
extern const FlipperInternalApplication[] FLIPPER_APPS;
extern const size_t FLIPPER_APPS_COUNT;
extern const FlipperExternalApplication[] FLIPPER_EXTERNAL_APPS;
extern const size_t FLIPPER_EXTERNAL_APPS_COUNT;
extern const FlipperExternalApplication[] FLIPPER_SETTINGS_APPS;
extern const size_t FLIPPER_SETTINGS_APPS_COUNT;
extern const IconPath[] ICON_PATHS;
extern const size_t ICON_PATHS_COUNT;
extern const Icon I_125_10px;
extern const Icon I_ActiveConnection_50x64;
extern const Icon I_Apps_10px;
extern const Icon I_ArrowC_1_36x36;
extern const Icon I_ArrowUpEmpty_14x15;
extern const Icon I_ArrowUpFilled_14x15;
extern const Icon I_Auth_62x31;
extern const Icon I_BLE_Pairing_128x64;
extern const Icon I_BLE_beacon_7x8;
extern const Icon I_Background_128x11;
extern const Icon I_Bad_BLE_48x22;
extern const Icon I_BatteryBody_52x28;
extern const Icon I_Battery_16x16;
extern const Icon I_Battery_25x8;
extern const Icon I_Ble_connected_15x15;
extern const Icon I_Ble_disconnected_15x15;
extern const Icon I_Bluetooth_Connected_16x8;
extern const Icon I_Bluetooth_Idle_5x8;
extern const Icon I_ButtonCenter_7x7;
extern const Icon I_ButtonDown_7x4;
extern const Icon I_ButtonLeftSmall_3x5;
extern const Icon I_ButtonLeft_4x7;
extern const Icon I_ButtonRightSmall_3x5;
extern const Icon I_ButtonRight_4x7;
extern const Icon I_ButtonUp_7x4;
extern const Icon I_Button_18x18;
extern const Icon I_CC_Bluetooth_16x16;
extern const Icon I_CC_DarkMode_16x16;
extern const Icon I_CC_LefthandedMode_16x16;
extern const Icon I_CC_Lock_16x16;
extern const Icon I_CC_Momentum_16x16;
extern const Icon I_CC_Settings_16x16;
extern const Icon I_Charging_lightning_9x10;
extern const Icon I_Charging_lightning_mask_9x10;
extern const Icon I_Circles_47x47;
extern const Icon I_Clock_18x18;
extern const Icon I_Connect_me_62x31;
extern const Icon I_Connected_62x31;
extern const Icon I_Cos_9x7;
extern const Icon I_DolphinDone_80x58;
extern const Icon I_DolphinMafia_119x62;
extern const Icon I_DolphinReadingSuccess_59x63;
extern const Icon I_DolphinSaved_92x58;
extern const Icon I_DolphinSuccess_91x55;
extern const Icon I_DolphinWait_59x54;
extern const Icon I_Drive_112x35;
extern const Icon I_Dynamic_9x7;
extern const Icon I_Error_18x18;
extern const Icon I_Error_62x31;
extern const Icon I_EviSmile1_18x21;
extern const Icon I_EviSmile2_18x21;
extern const Icon I_EviWaiting1_18x21;
extern const Icon I_EviWaiting2_18x21;
extern const Icon I_Exp_module_connected_12x8;
extern const Icon I_FaceCharging_29x14;
extern const Icon I_FaceConfused_29x14;
extern const Icon I_FaceNopower_29x14;
extern const Icon I_FaceNormal_29x14;
extern const Icon I_Fishing_123x52;
extern const Icon I_Hashmark_7x7;
extern const Icon I_Health_16x16;
extern const Icon I_Hidden_window_9x8;
extern const Icon I_InfraredArrowDown_4x8;
extern const Icon I_InfraredArrowUp_4x8;
extern const Icon I_InfraredLearnShort_128x31;
extern const Icon I_KeyBackspaceSelected_17x11;
extern const Icon I_KeyBackspace_17x11;
extern const Icon I_KeyKeyboardSelected_10x11;
extern const Icon I_KeyKeyboard_10x11;
extern const Icon I_KeySaveBlockedSelected_22x11;
extern const Icon I_KeySaveBlocked_22x11;
extern const Icon I_KeySaveSelected_22x11;
extern const Icon I_KeySave_22x11;
extern const Icon I_KeySignSelected_21x11;
extern const Icon I_KeySign_21x11;
extern const Icon I_Keychain_39x36;
extern const Icon I_Left_mouse_icon_9x9;
extern const Icon I_LoadingHourglass_24x24;
extern const Icon I_Lock_7x8;
extern const Icon I_Lockscreen;
extern const Icon I_MHz_25x11;
extern const Icon I_Modern_reader_18x34;
extern const Icon I_More_data_placeholder_5x7;
extern const Icon I_Move_flipper_26x39;
extern const Icon I_Muted_8x8;
extern const Icon I_NFC_dolphin_emulation_51x64;
extern const Icon I_NFC_manual_60x50;
extern const Icon I_Nfc_10px;
extern const Icon I_Ok_btn_9x9;
extern const Icon I_Ok_btn_pressed_13x13;
extern const Icon I_Percent_10x14;
extern const Icon I_Pin_arrow_up_7x9;
extern const Icon I_Pin_attention_dpad_29x29;
extern const Icon I_Pin_back_arrow_10x8;
extern const Icon I_Pin_pointer_5x3;
extern const Icon I_Pin_star_7x7;
extern const Icon I_Pressed_Button_13x13;
extern const Icon I_Quest_7x8;
extern const Icon I_RFIDDolphinReceive_97x61;
extern const Icon I_RFIDDolphinSend_97x61;
extern const Icon I_RFIDSmallChip_14x14;
extern const Icon I_Raw_9x7;
extern const Icon I_Release_arrow_18x15;
extern const Icon I_Right_mouse_icon_9x9;
extern const Icon I_Rpc_active_7x8;
extern const Icon I_SDQuestion_35x43;
extern const Icon I_SDcardMounted_11x8;
extern const Icon I_Sats_6x9;
extern const Icon I_Scanning_123x52;
extern const Icon I_SmallArrowDown_3x5;
extern const Icon I_SmallArrowUp_3x5;
extern const Icon I_Smile_18x18;
extern const Icon I_Space_65x18;
extern const Icon I_Static_9x7;
extern const Icon I_Temperature_16x16;
extern const Icon I_Unlock_7x8;
extern const Icon I_Unplug_bg_bottom_128x10;
extern const Icon I_Unplug_bg_top_128x14;
extern const Icon I_UsbTree_48x22;
extern const Icon I_Voldwn_6x6;
extern const Icon I_Voltage_16x16;
extern const Icon I_Volup_8x6;
extern const Icon I_WarningDolphinFlip_45x42;
extern const Icon I_WarningDolphin_45x42;
extern const Icon I_arrow_nano_down;
extern const Icon I_arrow_nano_up;
extern const Icon I_back_10px;
extern const Icon I_badusb_10px;
extern const Icon I_blue_19x20;
extern const Icon I_blue_hover_19x20;
extern const Icon I_brightness_text_40x5;
extern const Icon I_celsius_24x23;
extern const Icon I_celsius_hover_24x23;
extern const Icon I_ch_down_24x21;
extern const Icon I_ch_down_hover_24x21;
extern const Icon I_ch_text_31x34;
extern const Icon I_ch_up_24x21;
extern const Icon I_ch_up_hover_24x21;
extern const Icon I_check_big_20x17;
extern const Icon I_color_text_24x5;
extern const Icon I_cool_30x51;
extern const Icon I_dir_10px;
extern const Icon I_dolph_cry_49x54;
extern const Icon I_dry_19x20;
extern const Icon I_dry_hover_19x20;
extern const Icon I_dry_text_15x5;
extern const Icon I_eject_19x20;
extern const Icon I_eject_hover_19x20;
extern const Icon I_eject_text_19x5;
extern const Icon I_exit_19x20;
extern const Icon I_exit_hover_19x20;
extern const Icon I_exit_text_18x5;
extern const Icon I_fahren_24x23;
extern const Icon I_fahren_hover_24x23;
extern const Icon I_fast_backward_19x20;
extern const Icon I_fast_backward_hover_19x20;
extern const Icon I_fast_backward_text_19x6;
extern const Icon I_fast_f_19x20;
extern const Icon I_fast_f_hover_19x20;
extern const Icon I_fast_f_text_19x6;
extern const Icon I_file_10px;
extern const Icon I_floppydisk_10px;
extern const Icon I_green_19x20;
extern const Icon I_green_hover_19x20;
extern const Icon I_heat_30x51;
extern const Icon I_iButtonDolphinVerySuccess_92x55;
extern const Icon I_iButtonKey_49x44;
extern const Icon I_ibutt_10px;
extern const Icon I_input_19x20;
extern const Icon I_input_hover_19x20;
extern const Icon I_input_text_24x5;
extern const Icon I_ir_10px;
extern const Icon I_ir_scope_10px;
extern const Icon I_js_script_10px;
extern const Icon I_keyboard_10px;
extern const Icon I_loading_10px;
extern const Icon I_mag_card_10px;
extern const Icon I_max_24x23;
extern const Icon I_max_hover_24x23;
extern const Icon I_menu_text_20x5;
extern const Icon I_minus_19x20;
extern const Icon I_minus_hover_19x20;
extern const Icon I_mode_19x20;
extern const Icon I_mode_hover_19x20;
extern const Icon I_mode_text_20x5;
extern const Icon I_music_10px;
extern const Icon I_mute_19x20;
extern const Icon I_mute_hover_19x20;
extern const Icon I_mute_text_19x5;
extern const Icon I_next_19x20;
extern const Icon I_next_hover_19x20;
extern const Icon I_next_text_19x6;
extern const Icon I_off_19x20;
extern const Icon I_off_hover_19x20;
extern const Icon I_off_text_12x5;
extern const Icon I_ok_19x20;
extern const Icon I_ok_hover_19x20;
extern const Icon I_ok_text_19x5;
extern const Icon I_on_text_9x5;
extern const Icon I_passport_128x64;
extern const Icon I_passport_bad_46x49;
extern const Icon I_passport_happy_46x49;
extern const Icon I_passport_okay_46x49;
extern const Icon I_pause_19x20;
extern const Icon I_pause_hover_19x20;
extern const Icon I_pause_text_23x5;
extern const Icon I_play_19x20;
extern const Icon I_play_hover_19x20;
extern const Icon I_play_text_19x5;
extern const Icon I_plus_19x20;
extern const Icon I_plus_hover_19x20;
extern const Icon I_power_19x20;
extern const Icon I_power_hover_19x20;
extern const Icon I_power_text_24x5;
extern const Icon I_prev_19x20;
extern const Icon I_prev_hover_19x20;
extern const Icon I_prev_text_19x5;
extern const Icon I_protopirate_10px;
extern const Icon I_red_19x20;
extern const Icon I_red_hover_19x20;
extern const Icon I_rotate_19x20;
extern const Icon I_rotate_hover_19x20;
extern const Icon I_rotate_text_24x5;
extern const Icon I_search_10px;
extern const Icon I_settings_10px;
extern const Icon I_speed_text_30x30;
extern const Icon I_stop_19x20;
extern const Icon I_stop_hover_19x20;
extern const Icon I_stop_text_19x5;
extern const Icon I_sub1_10px;
extern const Icon I_subplaylist_10px;
extern const Icon I_subrem_10px;
extern const Icon I_subtitle_19x20;
extern const Icon I_subtitle_hover_19x20;
extern const Icon I_subtitle_text_19x5;
extern const Icon I_timer_19x20;
extern const Icon I_timer_hover_19x20;
extern const Icon I_timer_text_23x5;
extern const Icon I_u2f_10px;
extern const Icon I_unknown_10px;
extern const Icon I_update_10px;
extern const Icon I_vol_ac_text_30x30;
extern const Icon I_vol_tv_text_29x34;
extern const Icon I_voldown_24x21;
extern const Icon I_voldown_hover_24x21;
extern const Icon I_volup_24x21;
extern const Icon I_volup_hover_24x21;
extern const Icon I_white_19x20;
extern const Icon I_white_hover_19x20;
extern const Icon I_xremote_10px;
extern uint32_t SystemCoreClock;
extern const char[] _ctype_;
extern _reent _impure_data;
extern _reent* _impure_ptr;
extern const FuriHalBleProfileTemplate* const ble_profile_serial;
extern const CompressConfigHeatshrink compress_config_heatshrink_default;
extern const ElfApiInterface* const firmware_api_interface;
extern FuriHalI2cBus furi_hal_i2c_bus_external;
extern FuriHalI2cBus furi_hal_i2c_bus_power;
extern const FuriHalI2cBusHandle furi_hal_i2c_handle_external;
extern const FuriHalI2cBusHandle furi_hal_i2c_handle_power;
extern FuriHalSpiBus furi_hal_spi_bus_d;
extern const FuriHalSpiBusHandle furi_hal_spi_bus_handle_display;
extern const FuriHalSpiBusHandle furi_hal_spi_bus_handle_external;
extern const FuriHalSpiBusHandle furi_hal_spi_bus_handle_external_extra;
extern const FuriHalSpiBusHandle furi_hal_spi_bus_handle_nfc;
extern const FuriHalSpiBusHandle furi_hal_spi_bus_handle_sd_fast;
extern const FuriHalSpiBusHandle furi_hal_spi_bus_handle_sd_slow;
extern const FuriHalSpiBusHandle furi_hal_spi_bus_handle_subghz;
extern FuriHalSpiBus furi_hal_spi_bus_r;
extern const LL_SPI_InitTypeDef furi_hal_spi_preset_1edge_low_16m;
extern const LL_SPI_InitTypeDef furi_hal_spi_preset_1edge_low_2m;
extern const LL_SPI_InitTypeDef furi_hal_spi_preset_1edge_low_4m;
extern const LL_SPI_InitTypeDef furi_hal_spi_preset_1edge_low_8m;
extern const LL_SPI_InitTypeDef furi_hal_spi_preset_2edge_low_8m;
extern const GpioPin gpio_button_back;
extern const GpioPin gpio_button_down;
extern const GpioPin gpio_button_left;
extern const GpioPin gpio_button_ok;
extern const GpioPin gpio_button_right;
extern const GpioPin gpio_button_up;
extern const GpioPin gpio_cc1101_g0;
extern const GpioPin gpio_display_cs;
extern const GpioPin gpio_display_di;
extern const GpioPin gpio_display_rst_n;
extern const GpioPin gpio_ext_pa4;
extern const GpioPin gpio_ext_pa6;
extern const GpioPin gpio_ext_pa7;
extern const GpioPin gpio_ext_pb2;
extern const GpioPin gpio_ext_pb3;
extern const GpioPin gpio_ext_pc0;
extern const GpioPin gpio_ext_pc1;
extern const GpioPin gpio_ext_pc3;
extern const GpioPin gpio_i2c_power_scl;
extern const GpioPin gpio_i2c_power_sda;
extern const GpioPin gpio_ibutton;
extern const GpioPin gpio_infrared_rx;
extern const GpioPin gpio_infrared_tx;
extern const GpioPin gpio_nfc_cs;
extern const GpioPin gpio_nfc_irq_rfid_pull;
extern const GpioPin gpio_periph_power;
extern const GpioPinRecord[] gpio_pins;
extern const size_t gpio_pins_count;
extern const GpioPin gpio_rf_sw_0;
extern const GpioPin gpio_rfid_carrier;
extern const GpioPin gpio_rfid_carrier_out;
extern const GpioPin gpio_rfid_data_in;
extern const GpioPin gpio_sdcard_cd;
extern const GpioPin gpio_sdcard_cs;
extern const GpioPin gpio_speaker;
extern const GpioPin gpio_spi_d_miso;
extern const GpioPin gpio_spi_d_mosi;
extern const GpioPin gpio_spi_d_sck;
extern const GpioPin gpio_spi_r_miso;
extern const GpioPin gpio_spi_r_mosi;
extern const GpioPin gpio_spi_r_sck;
extern const GpioPin gpio_subghz_cs;
extern const GpioPin gpio_swclk;
extern const GpioPin gpio_swdio;
extern const GpioPin gpio_usart_rx;
extern const GpioPin gpio_usart_tx;
extern const GpioPin gpio_usb_dm;
extern const GpioPin gpio_usb_dp;
extern const GpioPin gpio_vibro;
extern const InputPin[] input_pins;
extern const size_t input_pins_count;
extern const ProtocolBase* const[] lfrfid_protocols;
extern const NotificationMessage message_blink_set_color_blue;
extern const NotificationMessage message_blink_set_color_cyan;
extern const NotificationMessage message_blink_set_color_green;
extern const NotificationMessage message_blink_set_color_magenta;
extern const NotificationMessage message_blink_set_color_red;
extern const NotificationMessage message_blink_set_color_white;
extern const NotificationMessage message_blink_set_color_yellow;
extern const NotificationMessage message_blink_start_10;
extern const NotificationMessage message_blink_start_100;
extern const NotificationMessage message_blink_stop;
extern const NotificationMessage message_blue_0;
extern const NotificationMessage message_blue_255;
extern const NotificationMessage message_click;
extern const NotificationMessage message_delay_1;
extern const NotificationMessage message_delay_10;
extern const NotificationMessage message_delay_100;
extern const NotificationMessage message_delay_1000;
extern const NotificationMessage message_delay_25;
extern const NotificationMessage message_delay_250;
extern const NotificationMessage message_delay_50;
extern const NotificationMessage message_delay_500;
extern const NotificationMessage message_display_backlight_enforce_auto;
extern const NotificationMessage message_display_backlight_enforce_on;
extern const NotificationMessage message_display_backlight_off;
extern const NotificationMessage message_display_backlight_on;
extern const NotificationMessage message_do_not_reset;
extern const NotificationMessage message_force_display_brightness_setting_1f;
extern const NotificationMessage message_force_speaker_volume_setting_1f;
extern const NotificationMessage message_force_vibro_setting_off;
extern const NotificationMessage message_force_vibro_setting_on;
extern const NotificationMessage message_green_0;
extern const NotificationMessage message_green_255;
extern const NotificationMessage message_lcd_contrast_update;
extern const NotificationMessage message_note_a0;
extern const NotificationMessage message_note_a1;
extern const NotificationMessage message_note_a2;
extern const NotificationMessage message_note_a3;
extern const NotificationMessage message_note_a4;
extern const NotificationMessage message_note_a5;
extern const NotificationMessage message_note_a6;
extern const NotificationMessage message_note_a7;
extern const NotificationMessage message_note_a8;
extern const NotificationMessage message_note_as0;
extern const NotificationMessage message_note_as1;
extern const NotificationMessage message_note_as2;
extern const NotificationMessage message_note_as3;
extern const NotificationMessage message_note_as4;
extern const NotificationMessage message_note_as5;
extern const NotificationMessage message_note_as6;
extern const NotificationMessage message_note_as7;
extern const NotificationMessage message_note_as8;
extern const NotificationMessage message_note_b0;
extern const NotificationMessage message_note_b1;
extern const NotificationMessage message_note_b2;
extern const NotificationMessage message_note_b3;
extern const NotificationMessage message_note_b4;
extern const NotificationMessage message_note_b5;
extern const NotificationMessage message_note_b6;
extern const NotificationMessage message_note_b7;
extern const NotificationMessage message_note_b8;
extern const NotificationMessage message_note_c0;
extern const NotificationMessage message_note_c1;
extern const NotificationMessage message_note_c2;
extern const NotificationMessage message_note_c3;
extern const NotificationMessage message_note_c4;
extern const NotificationMessage message_note_c5;
extern const NotificationMessage message_note_c6;
extern const NotificationMessage message_note_c7;
extern const NotificationMessage message_note_c8;
extern const NotificationMessage message_note_cs0;
extern const NotificationMessage message_note_cs1;
extern const NotificationMessage message_note_cs2;
extern const NotificationMessage message_note_cs3;
extern const NotificationMessage message_note_cs4;
extern const NotificationMessage message_note_cs5;
extern const NotificationMessage message_note_cs6;
extern const NotificationMessage message_note_cs7;
extern const NotificationMessage message_note_cs8;
extern const NotificationMessage message_note_d0;
extern const NotificationMessage message_note_d1;
extern const NotificationMessage message_note_d2;
extern const NotificationMessage message_note_d3;
extern const NotificationMessage message_note_d4;
extern const NotificationMessage message_note_d5;
extern const NotificationMessage message_note_d6;
extern const NotificationMessage message_note_d7;
extern const NotificationMessage message_note_d8;
extern const NotificationMessage message_note_ds0;
extern const NotificationMessage message_note_ds1;
extern const NotificationMessage message_note_ds2;
extern const NotificationMessage message_note_ds3;
extern const NotificationMessage message_note_ds4;
extern const NotificationMessage message_note_ds5;
extern const NotificationMessage message_note_ds6;
extern const NotificationMessage message_note_ds7;
extern const NotificationMessage message_note_ds8;
extern const NotificationMessage message_note_e0;
extern const NotificationMessage message_note_e1;
extern const NotificationMessage message_note_e2;
extern const NotificationMessage message_note_e3;
extern const NotificationMessage message_note_e4;
extern const NotificationMessage message_note_e5;
extern const NotificationMessage message_note_e6;
extern const NotificationMessage message_note_e7;
extern const NotificationMessage message_note_e8;
extern const NotificationMessage message_note_f0;
extern const NotificationMessage message_note_f1;
extern const NotificationMessage message_note_f2;
extern const NotificationMessage message_note_f3;
extern const NotificationMessage message_note_f4;
extern const NotificationMessage message_note_f5;
extern const NotificationMessage message_note_f6;
extern const NotificationMessage message_note_f7;
extern const NotificationMessage message_note_f8;
extern const NotificationMessage message_note_fs0;
extern const NotificationMessage message_note_fs1;
extern const NotificationMessage message_note_fs2;
extern const NotificationMessage message_note_fs3;
extern const NotificationMessage message_note_fs4;
extern const NotificationMessage message_note_fs5;
extern const NotificationMessage message_note_fs6;
extern const NotificationMessage message_note_fs7;
extern const NotificationMessage message_note_fs8;
extern const NotificationMessage message_note_g0;
extern const NotificationMessage message_note_g1;
extern const NotificationMessage message_note_g2;
extern const NotificationMessage message_note_g3;
extern const NotificationMessage message_note_g4;
extern const NotificationMessage message_note_g5;
extern const NotificationMessage message_note_g6;
extern const NotificationMessage message_note_g7;
extern const NotificationMessage message_note_g8;
extern const NotificationMessage message_note_gs0;
extern const NotificationMessage message_note_gs1;
extern const NotificationMessage message_note_gs2;
extern const NotificationMessage message_note_gs3;
extern const NotificationMessage message_note_gs4;
extern const NotificationMessage message_note_gs5;
extern const NotificationMessage message_note_gs6;
extern const NotificationMessage message_note_gs7;
extern const NotificationMessage message_note_gs8;
extern const NotificationMessage message_red_0;
extern const NotificationMessage message_red_255;
extern const NotificationMessage message_sound_off;
extern const NotificationMessage message_vibro_off;
extern const NotificationMessage message_vibro_on;
extern MomentumSettings momentum_settings;
extern const NotificationSequence sequence_audiovisual_alert;
extern const NotificationSequence sequence_blink_blue_10;
extern const NotificationSequence sequence_blink_blue_100;
extern const NotificationSequence sequence_blink_cyan_10;
extern const NotificationSequence sequence_blink_cyan_100;
extern const NotificationSequence sequence_blink_green_10;
extern const NotificationSequence sequence_blink_green_100;
extern const NotificationSequence sequence_blink_magenta_10;
extern const NotificationSequence sequence_blink_magenta_100;
extern const NotificationSequence sequence_blink_red_10;
extern const NotificationSequence sequence_blink_red_100;
extern const NotificationSequence sequence_blink_start_blue;
extern const NotificationSequence sequence_blink_start_cyan;
extern const NotificationSequence sequence_blink_start_green;
extern const NotificationSequence sequence_blink_start_magenta;
extern const NotificationSequence sequence_blink_start_red;
extern const NotificationSequence sequence_blink_start_yellow;
extern const NotificationSequence sequence_blink_stop;
extern const NotificationSequence sequence_blink_white_100;
extern const NotificationSequence sequence_blink_yellow_10;
extern const NotificationSequence sequence_blink_yellow_100;
extern const NotificationSequence sequence_charged;
extern const NotificationSequence sequence_charging;
extern const NotificationSequence sequence_display_backlight_enforce_auto;
extern const NotificationSequence sequence_display_backlight_enforce_on;
extern const NotificationSequence sequence_display_backlight_off;
extern const NotificationSequence sequence_display_backlight_off_delay_1000;
extern const NotificationSequence sequence_display_backlight_on;
extern const NotificationSequence sequence_double_vibro;
extern const NotificationSequence sequence_empty;
extern const NotificationSequence sequence_error;
extern const NotificationSequence sequence_lcd_contrast_update;
extern const NotificationSequence sequence_not_charging;
extern const NotificationSequence sequence_reset_blue;
extern const NotificationSequence sequence_reset_display;
extern const NotificationSequence sequence_reset_green;
extern const NotificationSequence sequence_reset_red;
extern const NotificationSequence sequence_reset_rgb;
extern const NotificationSequence sequence_reset_sound;
extern const NotificationSequence sequence_reset_vibro;
extern const NotificationSequence sequence_semi_success;
extern const NotificationSequence sequence_set_blue_255;
extern const NotificationSequence sequence_set_green_255;
extern const NotificationSequence sequence_set_only_blue_255;
extern const NotificationSequence sequence_set_only_green_255;
extern const NotificationSequence sequence_set_only_red_255;
extern const NotificationSequence sequence_set_red_255;
extern const NotificationSequence sequence_set_vibro_on;
extern const NotificationSequence sequence_single_vibro;
extern const NotificationSequence sequence_solid_yellow;
extern const NotificationSequence sequence_success;
extern const SimpleArrayConfig simple_array_config_uint8_t;
extern SubGhzBlockGenericGlobal subghz_block_generic_global;
extern const uint8_t[] subghz_device_cc1101_preset_2fsk_dev12khz_async_regs;
extern const uint8_t[] subghz_device_cc1101_preset_2fsk_dev2_38khz_async_regs;
extern const uint8_t[] subghz_device_cc1101_preset_2fsk_dev47_6khz_async_regs;
extern const uint8_t[] subghz_device_cc1101_preset_gfsk_9_99kb_async_regs;
extern const uint8_t[] subghz_device_cc1101_preset_msk_99_97kb_async_regs;
extern const uint8_t[] subghz_device_cc1101_preset_ook_270khz_async_regs;
extern const uint8_t[] subghz_device_cc1101_preset_ook_650khz_async_regs;
extern const SubGhzProtocol subghz_protocol_raw;
extern const SubGhzProtocolDecoder subghz_protocol_raw_decoder;
extern const SubGhzProtocolEncoder subghz_protocol_raw_encoder;
extern const SubGhzProtocolRegistry subghz_protocol_registry;
extern FuriHalUsbInterface usb_ccid;
extern FuriHalUsbInterface usb_cdc_dual;
extern FuriHalUsbInterface usb_cdc_single;
extern FuriHalUsbInterface usb_hid;
extern FuriHalUsbInterface usb_hid_u2f;
extern const usbd_driver usbd_devfs;
```
