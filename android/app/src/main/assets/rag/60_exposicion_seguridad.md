# Exposición de datos y consejos de seguridad

Marco defensivo para el demostrador de exposición. Uso solo en dispositivos y entorno propios, o con consentimiento expreso. El objetivo es enseñar qué queda al alcance de un dispositivo como el Flipper y cómo protegerse, nunca atacar a terceros.

## Sub-GHz (300-928 MHz): mandos y telemandos

Qué se expone: mandos de garaje, barreras, timbres, algunas alarmas y estaciones meteorológicas. Los de **código fijo** (EV1527, PT2262, Princeton) son los más vulnerables: su señal es siempre igual y puede repetirse. Los de **código rodante** (KeeLoq y similares) cambian en cada pulsación y resisten la repetición simple.

Consejos: sustituye los mandos de código fijo por código rodante; en garajes comunitarios, pide al administrador mandos cifrados; no dejes mandos a la vista en el coche; para alarmas, elige equipos con cifrado y detección de inhibición.

## NFC 13.56 MHz: tarjetas y etiquetas

Qué se expone: tarjetas de acceso (MIFARE Classic tiene cifrado roto hace años), abonos de transporte, etiquetas, y el **UID** de casi cualquier tarjeta. Las tarjetas bancarias contactless exponen datos limitados (no el PIN ni el CVV dinámico), pero conviene cuidarlas.

Consejos: si tu edificio usa MIFARE Classic, pide migrar a MIFARE DESFire o tarjetas con cifrado fuerte; usa una funda o cartera con bloqueo RFID para tarjetas de acceso y bancarias; no confíes el control de acceso solo al UID (se puede clonar): exige autenticación.

## RFID 125 kHz (LF): control de acceso antiguo

Qué se expone: llaveros y tarjetas EM4100/EM4102 y HID Prox antiguos no tienen cifrado: su identificador se lee y se copia con facilidad. Muy común en porteros y parkings viejos.

Consejos: migra a 13.56 MHz con cifrado; combina la tarjeta con un segundo factor (PIN, móvil); trata estos llaveros como una llave que se puede fotocopiar.

## Infrarrojos

Qué se expone: mandos de TV, aire acondicionado, proyectores. Riesgo bajo (molestias, no robo de datos), pero muestra cuántos aparatos responden a señales capturadas.

Consejos: riesgo menor; en salas sensibles, equipos sin IR o con control por app autenticada.

## iButton / 1-Wire

Qué se expone: llaves de contacto Dallas de porteros y algunas calefacciones. Identificador sin cifrar, clonable.

Consejos: igual que RFID de baja frecuencia: migrar a sistemas con cifrado y doble factor.

## BLE y USB

Qué se expone: por BLE, nombres y servicios de dispositivos cercanos (relojes, auriculares, balizas) que permiten rastrear presencia. Por USB, un dispositivo tipo teclado (BadUSB) puede teclear si lo conectas a un equipo desbloqueado.

Consejos: desactiva el Bluetooth cuando no lo uses y evita nombres que te identifiquen; no conectes dispositivos USB desconocidos; bloquea siempre el equipo; en empresa, políticas que limiten dispositivos HID.

## GPIO y sensores

Qué se expone: sondas del propio Flipper (señales en el header, niveles de pines). Útil para ver qué emite un aparato propio al depurarlo.

## Cómo priorizar las recomendaciones

1. **Graves (high)**: acceso físico clonable (RFID 125 kHz, iButton, MIFARE Classic, mandos de código fijo de puertas). Actuar primero.
2. **Medias (med)**: rastreo por BLE, abonos, etiquetas con datos personales.
3. **Bajas (low)**: IR, señales sin dato sensible.

Para cada hallazgo: explica en lenguaje llano qué es, por qué importa para lo que el usuario quiere proteger y una acción concreta. Prioriza por severidad y por el valor del dato.
