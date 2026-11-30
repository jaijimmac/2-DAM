import sys
import getpass
import platform
from PySide6.QtWidgets import QApplication, QMainWindow, QLabel, QToolBar
from PySide6.QtGui import QAction
from PySide6.QtCore import Qt, QTimer, Slot


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Información sin duplicados")
        self.resize(550, 300)

        etiqueta = QLabel("Prueba las acciones del menú y de la barra")
        etiqueta.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.setCentralWidget(etiqueta)

        # Indicadores de la barra de estado (se crean una sola vez)
        self.indicador_sistema = QLabel("Sistema: -")
        self.indicador_usuario = QLabel(f"Usuario: {getpass.getuser()}")
        self.statusBar().addPermanentWidget(self.indicador_sistema)
        self.statusBar().addPermanentWidget(self.indicador_usuario)

        # Acciones
        self.mensaje = QAction("Mostrar mensaje", self)
        self.mensaje.triggered.connect(self.mostrar_mensaje)

        self.borrar = QAction("Borrar mensaje", self)
        self.borrar.triggered.connect(self.statusBar().clearMessage)

        self.sistema = QAction("Mostrar sistema", self)
        self.sistema.triggered.connect(self.mostrar_sistema)

        # Ampliación: temporizador que alterna dos mensajes
        self.alternar = QAction("Alternar mensajes", self)
        self.alternar.triggered.connect(self.iniciar_alternancia)
        self.detener = QAction("Detener alternancia", self)
        self.detener.triggered.connect(self.detener_alternancia)

        self.temporizador = QTimer(self)
        self.temporizador.timeout.connect(self.cambiar_mensaje)
        self.mensajes = ["Recuerda guardar los cambios", "Todo funciona correctamente"]
        self.indice = 0

        # Las mismas acciones en el menú y en la barra de herramientas
        menu = self.menuBar().addMenu("&Información")
        barra = QToolBar("Información", self)
        self.addToolBar(barra)
        for accion in (self.mensaje, self.borrar, self.sistema,
                       self.alternar, self.detener):
            menu.addAction(accion)
            barra.addAction(accion)

    @Slot()
    def mostrar_mensaje(self):
        self.statusBar().showMessage("Mensaje temporal de tres segundos", 3000)

    @Slot()
    def mostrar_sistema(self):
        # Se actualiza el indicador que ya existe, no se crea otro
        self.indicador_sistema.setText(f"Sistema: {platform.system()}")

    @Slot()
    def iniciar_alternancia(self):
        self.cambiar_mensaje()
        self.temporizador.start(2000)

    @Slot()
    def detener_alternancia(self):
        self.temporizador.stop()
        self.statusBar().clearMessage()

    @Slot()
    def cambiar_mensaje(self):
        self.statusBar().showMessage(self.mensajes[self.indice])
        self.indice = (self.indice + 1) % len(self.mensajes)


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = VentanaPrincipal()
    ventana.show()
    sys.exit(app.exec())
