import sys
from PySide6.QtWidgets import QApplication, QMainWindow, QLabel, QToolBar, QStyle
from PySide6.QtGui import QAction, QKeySequence
from PySide6.QtCore import Qt, Slot


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Acciones sincronizadas")
        self.resize(600, 300)

        etiqueta = QLabel("Las mismas acciones están en el menú y en la barra")
        etiqueta.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.setCentralWidget(etiqueta)

        estilo = self.style()

        # Cuatro acciones con icono, atajo y ayuda contextual
        self.mensaje = QAction(
            estilo.standardIcon(QStyle.StandardPixmap.SP_MessageBoxInformation),
            "&Mostrar mensaje", self)
        self.mensaje.setShortcut(QKeySequence("Ctrl+M"))
        self.mensaje.setToolTip("Muestra un texto en la consola")
        self.mensaje.setStatusTip("Escribe un mensaje en la consola")
        self.mensaje.triggered.connect(self.mostrar_mensaje)

        self.titulo = QAction(
            estilo.standardIcon(QStyle.StandardPixmap.SP_FileDialogDetailedView),
            "Cambiar &título", self)
        self.titulo.setShortcut(QKeySequence("Ctrl+T"))
        self.titulo.setToolTip("Modifica el título de la ventana")
        self.titulo.setStatusTip("Cambia el título de la ventana")
        self.titulo.triggered.connect(self.cambiar_titulo)

        self.desactivar = QAction(
            estilo.standardIcon(QStyle.StandardPixmap.SP_DialogCancelButton),
            "&Desactivar acciones", self)
        self.desactivar.setShortcut(QKeySequence("Ctrl+D"))
        self.desactivar.setToolTip("Deshabilita las dos primeras acciones")
        self.desactivar.setStatusTip("Desactiva «Mostrar mensaje» y «Cambiar título»")
        self.desactivar.triggered.connect(self.desactivar_acciones)

        self.reactivar = QAction(
            estilo.standardIcon(QStyle.StandardPixmap.SP_DialogApplyButton),
            "&Reactivar acciones", self)
        self.reactivar.setShortcut(QKeySequence("Ctrl+R"))
        self.reactivar.setToolTip("Vuelve a habilitar las acciones")
        self.reactivar.setStatusTip("Reactiva «Mostrar mensaje» y «Cambiar título»")
        self.reactivar.triggered.connect(self.reactivar_acciones)

        acciones = (self.mensaje, self.titulo, self.desactivar, self.reactivar)

        # Las mismas instancias en el menú y en la barra
        menu = self.menuBar().addMenu("&Acciones")
        barra = QToolBar("Acciones", self)
        barra.setToolButtonStyle(Qt.ToolButtonStyle.ToolButtonTextUnderIcon)
        self.addToolBar(barra)
        for accion in acciones:
            menu.addAction(accion)
            barra.addAction(accion)

        self.statusBar()

    @Slot()
    def mostrar_mensaje(self):
        print("Mensaje desde una acción sincronizada")

    @Slot()
    def cambiar_titulo(self):
        self.setWindowTitle("Título cambiado")

    @Slot()
    def desactivar_acciones(self):
        # Al desactivar la acción se desactiva en el menú, la barra y el atajo
        self.mensaje.setEnabled(False)
        self.titulo.setEnabled(False)

    @Slot()
    def reactivar_acciones(self):
        self.mensaje.setEnabled(True)
        self.titulo.setEnabled(True)


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = VentanaPrincipal()
    ventana.show()
    sys.exit(app.exec())
