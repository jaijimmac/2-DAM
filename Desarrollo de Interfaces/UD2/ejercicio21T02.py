import sys
from PySide6.QtWidgets import (QApplication, QDialog, QDialogButtonBox,
                               QFormLayout, QLabel, QLineEdit,
                               QMainWindow, QMessageBox)
from PySide6.QtCore import Qt, Slot


class Login(QDialog):

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Acceso de prueba")
        formulario = QFormLayout(self)

        self.usuario = QLineEdit()
        self.clave = QLineEdit()
        self.clave.setEchoMode(QLineEdit.EchoMode.Password)

        botones = QDialogButtonBox(
            QDialogButtonBox.StandardButton.Ok
            | QDialogButtonBox.StandardButton.Cancel
        )
        botones.button(QDialogButtonBox.StandardButton.Ok).setText("Aceptar")
        botones.button(QDialogButtonBox.StandardButton.Cancel).setText("Cancelar")
        botones.accepted.connect(self.validar)
        botones.rejected.connect(self.reject)

        formulario.addRow("Usuario:", self.usuario)
        formulario.addRow("Contraseña:", self.clave)
        formulario.addRow(botones)

    @Slot()
    def validar(self):
        if self.usuario.text() == "admin" and self.clave.text() == "admin":
            self.accept()
        else:
            QMessageBox.warning(self, "Acceso denegado",
                                "Usuario o contraseña incorrectos.")
            self.clave.clear()
            self.clave.setFocus()


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Aplicación de demostración")
        etiqueta = QLabel("Bienvenido, admin")
        etiqueta.setAlignment(Qt.AlignmentFlag.AlignCenter)
        self.setCentralWidget(etiqueta)


if __name__ == "__main__":
    app = QApplication(sys.argv)
    app.setQuitOnLastWindowClosed(False)

    login = Login()
    if login.exec() == QDialog.DialogCode.Accepted:
        app.setQuitOnLastWindowClosed(True)
        ventana = VentanaPrincipal()
        ventana.showMaximized()
        sys.exit(app.exec())
    else:
        sys.exit(0)
