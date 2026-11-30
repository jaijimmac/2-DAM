import sys
from PySide6.QtWidgets import QApplication, QMainWindow, QLabel
from PySide6.QtGui import QAction, QKeySequence
from PySide6.QtCore import Qt, Slot


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Mi primer menú")
        self.resize(450, 250)

        etiqueta = QLabel("Usa el menú Archivo o sus atajos de teclado")
        etiqueta.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.setCentralWidget(etiqueta)

        # Acciones con su atajo de teclado
        self.mostrar = QAction("&Mostrar mensaje", self)
        self.mostrar.setShortcut(QKeySequence("Ctrl+M"))
        self.mostrar.triggered.connect(self.mostrar_mensaje)

        self.cambiar = QAction("Cambiar &título", self)
        self.cambiar.setShortcut(QKeySequence("Ctrl+L"))
        self.cambiar.triggered.connect(self.cambiar_titulo)

        self.salir = QAction("&Salir", self)
        self.salir.setShortcut(QKeySequence("Ctrl+Q"))
        self.salir.triggered.connect(self.close)

        # Menú Archivo con un separador antes de Salir
        menu_archivo = self.menuBar().addMenu("&Archivo")
        menu_archivo.addAction(self.mostrar)
        menu_archivo.addAction(self.cambiar)
        menu_archivo.addSeparator()
        menu_archivo.addAction(self.salir)

    @Slot()
    def mostrar_mensaje(self):
        print("Hola desde el menú")

    @Slot()
    def cambiar_titulo(self):
        self.setWindowTitle("Título cambiado desde el menú")


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = VentanaPrincipal()
    ventana.show()
    sys.exit(app.exec())
