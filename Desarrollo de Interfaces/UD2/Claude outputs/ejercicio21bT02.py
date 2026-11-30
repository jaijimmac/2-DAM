import sys
from PySide6.QtWidgets import QApplication
from ejercicio21T02 import Login, VentanaPrincipal


class Aplicacion:
    """Ampliación: mismo comportamiento con open() y señales en vez de exec()."""

    def __init__(self, app):
        self.app = app
        self.ventana = None
        self.login = Login()
        self.login.accepted.connect(self.abrir_principal)
        self.login.rejected.connect(self.app.quit)
        self.login.open()

    def abrir_principal(self):
        self.app.setQuitOnLastWindowClosed(True)
        self.ventana = VentanaPrincipal()
        self.ventana.showMaximized()


if __name__ == "__main__":
    app = QApplication(sys.argv)
    app.setQuitOnLastWindowClosed(False)
    aplicacion = Aplicacion(app)
    sys.exit(app.exec())
