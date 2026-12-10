# Protocolo BLE y RPC del Flipper (referencia técnica)

## Servicio serie BLE

- Servicio: `8fe5b3d5-2e7f-4a98-2a48-7acc60fe0000`.
- RX `19ed82ae-ed21-4c9d-4145-228e62fe0000`: el móvil escribe (write / write without response).
- TX `19ed82ae-ed21-4c9d-4145-228e61fe0000`: el Flipper envía por indicaciones.
- Control de flujo `19ed82ae-ed21-4c9d-4145-228e63fe0000`: uint32 big-endian con los bytes libres del buffer del Flipper (lectura + notificación). No enviar más bytes que ese crédito.
- Estado RPC `19ed82ae-ed21-4c9d-4145-228e64fe0000`.
- Todas las características exigen enlace autenticado: emparejar con el PIN que muestra el Flipper.

## Formato RPC

Mensajes protobuf `PB.Main` (repositorio flipperzero-protobuf) precedidos de su longitud en varint. Las respuestas llevan el mismo `command_id`. `has_next = true` indica que siguen más partes (listados, lecturas, escrituras en trozos de 512 bytes).

## Comandos que usa la app

- `system_device_info_request`, `system_power_info_request`: información y batería.
- `storage_list_request`, `storage_mkdir_request`, `storage_write_request`, `storage_read_request`, `storage_delete_request`.
- `app_start_request(name, args)`, `app_exit_request`.
- `gui_start_screen_stream_request` / `gui_stop_screen_stream_request`: el Flipper envía `gui_screen_frame` (1024 bytes, 128x64, 1 bpp; píxel (x, y) = bit `y % 8` del byte `x + (y / 8) * 128`).
- `gui_send_input_event_request(key, type)`: teclas UP, DOWN, LEFT, RIGHT, OK, BACK; tipos PRESS, SHORT, LONG, REPEAT, RELEASE. Un clic = PRESS, SHORT, RELEASE.
- `system_update_request(update_manifest)` y `system_reboot_request(mode = UPDATE)`: actualización de firmware tras subir el paquete a `/ext/update/`.
