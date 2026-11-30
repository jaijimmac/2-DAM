"""Abre cada ejercicio de la UD2 y guarda una captura real de su ventana en ./capturas"""
import importlib.util, sys
from pathlib import Path
from PySide6.QtWidgets import QApplication
from PySide6.QtCore import QTimer, Qt, QPoint
from PySide6.QtTest import QTest
from PySide6.QtGui import QGuiApplication

CARPETA = Path(__file__).parent
SALIDA = CARPETA / "capturas"
SALIDA.mkdir(exist_ok=True)

app = QApplication.instance() or QApplication(sys.argv)
app.setQuitOnLastWindowClosed(False)


def cargar(nombre):
    spec = importlib.util.spec_from_file_location(nombre, CARPETA / f"{nombre}.py")
    modulo = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(modulo)
    return modulo


def ventana(n):
    return lambda m: m.VentanaPrincipal()


def dialogo_modo(m):
    d = m.DialogoModo("Modo A")
    d.mostrar_ayuda()
    return d


def mensaje_tarea(m):
    from PySide6.QtWidgets import QMessageBox
    msg = QMessageBox()
    msg.setWindowTitle("Gestionar tarea")
    msg.setText("¿Qué quieres hacer con la tarea?")
    msg.setIcon(QMessageBox.Icon.Question)
    msg.addButton("Completar", QMessageBox.ButtonRole.AcceptRole)
    msg.addButton("Posponer", QMessageBox.ButtonRole.ActionRole)
    msg.addButton("Mantener sin cambios", QMessageBox.ButtonRole.RejectRole)
    return msg


def editor(m):
    v = m.VentanaPrincipal()
    v.editor.setPlainText("Texto de prueba del editor.\nSegunda línea.")
    return v


def login(m):
    d = m.Login()
    d.usuario.setText("admin")
    return d


def avisos(m):
    v = m.VentanaPrincipal()
    v.mostrar_sistema()
    v.mostrar_mensaje()
    return v


# ---------- Parte 1 ----------
def p1_ventana(m):
    return m.Ventana()


def p1_toggle(m):
    v = m.Ventana()
    v.boton.setChecked(True)
    return v


def p1_pulsado(m):
    v = m.Ventana()
    v.boton.setDown(True)
    v.boton_presionado()
    return v


def p1_imagen(m):
    return m.VentanaImagen()


def p1_texto(m):
    v = m.VentanaPrincipal()
    v.campo.setText("Gestor de tareas")
    return v


def p1_notas(m):
    v = m.VentanaPrincipal()
    v.editor.setPlainText("Reunión del lunes: revisar la interfaz\ny preparar la entrega.")
    return v


def p1_check(m):
    v = m.VentanaPrincipal()
    v.resize(400, 100)
    v.checkbox.setChecked(True)
    return v


def p1_parcial(m):
    v = m.VentanaPrincipal()
    v.checkbox.setCheckState(Qt.CheckState.PartiallyChecked)
    return v


def p1_combo(m):
    v = m.VentanaPrincipal()
    v.resize(400, 100)
    v.despues = v.combo.showPopup
    return v


def p1_spin(valor, attr):
    def crear(m):
        v = m.VentanaPrincipal()
        if attr == "spinbox":
            v.resize(400, 100)
        getattr(v, attr).setValue(valor)
        return v
    return crear


def p1_fecha(m):
    v = m.VentanaPrincipal()
    v.despues = lambda: QTest.mouseClick(
        v.fecha, Qt.MouseButton.LeftButton, Qt.KeyboardModifier.NoModifier,
        QPoint(v.fecha.width() - 8, v.fecha.height() // 2))
    return v


def p1_progreso(valor, maximo=100):
    def crear(m):
        v = m.VentanaPrincipal()
        v.deslizador.setRange(0, maximo)
        v.deslizador.setValue(valor)
        return v
    return crear


TAREAS = [
    ("ejercicio01T02", "act01", p1_ventana),
    ("ejercicio02T02", "act02_off", p1_ventana),
    ("ejercicio02T02", "act02_on", p1_toggle),
    ("ejercicio02bT02", "act02b_pulsado", p1_pulsado),
    ("ejercicio02bT02", "act02b_liberado", p1_ventana),
    ("ejercicio03T02", "act03", ventana(3)),
    ("ejercicio03bT02", "act03b", p1_imagen),
    ("ejercicio04T02", "act04", p1_texto),
    ("ejercicio05T02", "act05", p1_notas),
    ("ejercicio06T02", "act06", p1_check),
    ("ejercicio06bT02", "act06b", p1_parcial),
    ("ejercicio07T02", "act07", p1_combo),
    ("ejercicio08T02", "act08", p1_spin(18, "spinbox")),
    ("ejercicio08bT02", "act08b", p1_spin(75.5, "precio")),
    ("ejercicio09T02", "act09", p1_fecha),
    ("ejercicio10T02", "act10", p1_spin(55, "volumen")),
    ("ejercicio10bT02", "act10b", p1_spin(70, "volumen")),
    ("ejercicio11T02", "act11", p1_progreso(25)),
    ("ejercicio11T02", "act11b", p1_progreso(10, 10)),
    ("ejercicio13T02", "act13", ventana(13)),
    ("ejercicio14T02", "act14", ventana(14)),
    ("ejercicio15T02", "act15", ventana(15)),
    ("ejercicio16T02", "act16", avisos),
    ("ejercicio17T02", "act17", ventana(17)),
    ("ejercicio18T02", "act18_ventana", ventana(18)),
    ("ejercicio18T02", "act18_dialogo", dialogo_modo),
    ("ejercicio19T02", "act19_ventana", ventana(19)),
    ("ejercicio19T02", "act19_mensaje", mensaje_tarea),
    ("ejercicio20T02", "act20", editor),
    ("ejercicio21T02", "act21_login", login),
]

pendientes = list(TAREAS)
actual = {}


def siguiente():
    if not pendientes:
        print("Capturas guardadas en", SALIDA)
        app.quit()
        return
    archivo, nombre, crear = pendientes.pop(0)
    w = crear(cargar(archivo))
    w.show()
    w.raise_()
    w.activateWindow()
    actual["w"], actual["n"] = w, nombre
    if hasattr(w, "despues"):
        QTimer.singleShot(500, w.despues)
    QTimer.singleShot(1200, capturar)


def capturar():
    w, nombre = actual["w"], actual["n"]
    ventanas = [w] + [o for o in QApplication.topLevelWidgets() if o is not w and o.isVisible()]
    marco = w.frameGeometry()
    for o in ventanas[1:]:
        marco = marco.united(o.frameGeometry())
    from PySide6.QtGui import QPixmap, QPainter, QColor
    imagen = QPixmap(marco.size())
    imagen.fill(QColor("#1f1f1f"))
    pintor = QPainter(imagen)
    for o in ventanas:
        g = o.frameGeometry()
        pantalla = QGuiApplication.screenAt(g.center()) or QGuiApplication.primaryScreen()
        trozo = pantalla.grabWindow(0, g.x() - pantalla.geometry().x(),
                                    g.y() - pantalla.geometry().y(), g.width(), g.height())
        pintor.drawPixmap(g.x() - marco.x(), g.y() - marco.y(), trozo)
    pintor.end()
    imagen.save(str(SALIDA / f"{nombre}.png"))
    print("OK", nombre)
    for otra in QApplication.topLevelWidgets():
        otra.close()
    QTimer.singleShot(300, siguiente)


QTimer.singleShot(300, siguiente)
app.exec()
