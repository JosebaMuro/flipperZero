// audit_badusb_recon.js — Demostracion DEFENSIVA de riesgo BadUSB (HID).
// USO AUTORIZADO: conecta el Flipper a TU PROPIO ordenador para ver que puede
// hacer un dispositivo HID no confiable en segundos. NO exfiltra nada: solo
// abre una nota y escribe un aviso para concienciar. Edita a tu gusto.
let badusb = require("badusb");

badusb.setup({ vid: 0xFFFF, pid: 0xFFFF, mfrName: "AuditDemo", prodName: "ExposureDemo" });

print("Conecta el Flipper al PC. Esperando enumeracion HID...");
while (!badusb.isConnected()) {
    delay(500);
}
delay(1500);

// Windows: abrir el dialogo Ejecutar y lanzar el bloc de notas (accion inocua).
badusb.press("GUI", "r");
delay(600);
badusb.println("notepad");
delay(1500);
badusb.println("[Demo de concienciacion BadUSB]");
badusb.println("Un dispositivo HID no confiable conectado a este equipo");
badusb.println("podria ejecutar comandos en segundos, sin tu permiso.");
badusb.println("Bloquea el equipo al ausentarte y no conectes USB desconocidos.");
badusb.quit();
print("Demostracion enviada. Revisa la ventana abierta en tu PC.");
