# Esquema del log de exposición — app "Exposure Demo" (acordado con el APK)

Formato del registro que genera la app **Exposure Demo** (`appid: exposure_demo`)
del firmware y que ingiere la IA del APK para dar consejos de seguridad.
Reconcilia la propuesta del hilo del APK (envoltorio + campos núcleo) con el
enriquecimiento de este lado (campos opcionales que la IA puede aprovechar).

> **Encuadre (obligatorio en UI y docs):** herramienta **defensiva** y de uso
> **autorizado**. El usuario audita SU PROPIO material (tarjetas, llaves, mandos,
> dispositivos) o un entorno con permiso explícito, para ver qué exponen sus
> periféricos. No es para captación encubierta ni datos de terceros.

## Ubicación y formato
- Un **JSON por sesión** en `/ext/apps_data/exposure_demo/<timestamp>.json`
  (`/ext` = raíz de la SD). El APK lista esa carpeta, descarga los `.json` por
  BLE y se los pasa a su IA con el RAG.
- `appid` fijo: **`exposure_demo`** (para lanzarla desde el móvil).
- `detail` nunca vuelca el secreto completo (p. ej. muestra UID, no el volcado de
  claves); el dump completo, si existe, se referencia por ruta en `raw_ref`.

## Esquema (v1)

```json
{
  "version": 1,
  "device": "Flipper Zero",
  "firmware": "Momentum Lean Audit v0.1.0",
  "captured_at": "2026-12-08T05:01:12Z",
  "scope_ack": "self_audit_or_authorized_test",
  "summary": "3 elementos; máx severidad: high",
  "findings": [
    {
      "source": "nfc",
      "data_type": "Etiqueta NFC MIFARE Classic 1K (ISO14443A)",
      "severity": "high",
      "detail": "UID 04:A2:3F:19:5C:62:80, ATQA 0044, SAK 08; claves por defecto presentes.",
      "raw_ref": "/ext/nfc/mi_tarjeta.nfc",

      "capture": "live_read",
      "reveals": "Identificador único de la tarjeta y uso de claves por defecto; permite clonarla.",
      "data_categories": ["identifier", "access_credential"],
      "clonable": true,
      "attack_examples": ["Clonado del UID a una tarjeta magic", "Volcado con mfkey si el lector revela nonces"]
    }
  ]
}
```

## Campos

### Núcleo (los que consume el APK; siempre presentes)
| Campo | Tipo | Descripción |
|---|---|---|
| version | int | Versión del esquema (=1) |
| device | str | "Flipper Zero" |
| firmware | str | Firmware y versión |
| captured_at | ISO-8601 UTC | Inicio de la sesión |
| scope_ack | str | `self_audit_or_authorized_test` (fijo; confirmado al entrar) |
| summary | str | Resumen humano de la sesión |
| findings[].source | enum | `subghz` \| `nfc` \| `lfrfid` \| `ir` \| `ibutton` \| `ble` \| `usb` \| `gpio` |
| findings[].data_type | str | Tipo legible (p. ej. "mando 433MHz código fijo", "RFID 125kHz EM4100") |
| findings[].severity | enum | `low` \| `med` \| `high` |
| findings[].detail | str | Qué se captó, **sin** volcar secretos completos |
| findings[].raw_ref | str\|null | Ruta opcional del dump en la SD |

### Enriquecimiento (opcional; la IA lo usa si está, lo ignora si no)
| Campo | Tipo | Descripción |
|---|---|---|
| findings[].capture | enum | `live_read` (lectura en vivo con el periférico) \| `saved_dump` (archivo ya en la SD) |
| findings[].reveals | str | Qué revela el dato en lenguaje humano |
| findings[].data_categories | str[] | `identifier`, `access_credential`, `location`, `device_fingerprint`, `payment`, `transit`, `personal`, `telemetry` |
| findings[].clonable | bool | Si permite clonado/replay directo |
| findings[].attack_examples | str[] | Ejemplos de abuso (para ilustrar el riesgo) |

## Notas para la IA del APK
- Prioriza por `severity` y por `clonable=true`.
- Usa `reveals`, `data_categories` y `attack_examples` para consejos accionables
  según el tipo de dato a proteger. Consejos **defensivos** (mitigación), nunca
  de explotación.
- `scope_ack` siempre indica uso autorizado.
