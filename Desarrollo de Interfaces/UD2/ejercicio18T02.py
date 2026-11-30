import sys
from PySide6.QtWidgets import (QApplication, QMainWindow, QPushButton, QDialog,
                               QVBoxLayout, QComboBox, QLabel, QDialogButtonBox)
from PySide6.QtCore import Slot


class DialogoModo(QDialog):

    def __init__(self, modo_actual, parent=None):
        super().__init__(parent)
        self.setWindowTitle("Elegir modo")
        layout = QVBoxLayout(self)

        self.combo = QComboBox()
        self.combo.addItems(["Modo A", "Modo B"])
        self.combo.setCurrentText(modo_actual)

        self.info = QLabel("")
        self.info.setWordWrap(True)

        # Botones con el texto en español
        botones = QDialogButtonBox(
            QDialogButtonBox.StandardButton.Ok
            | QDialogButtonBox.StandardButton.Cancel
            | QDialogButtonBox.StandardButton.Help
        )
        botones.button(QDialogButtonBox.StandardButton.Ok).setText("Aceptar")
        botones.button(QDialogButtonBox.StandardButton.Cancel).setText("Cancelar")
        botones.button(QDialogButtonBox.StandardButton.Help).setText("Ayuda")
        botones.accepted.connect(self.accept)
        botones.rejected.connect(self.reject)
        botones.helpRequested.connect(self.mostrar_ayuda)

        layout.addWidget(QLabel("Selecciona el modo de funcionamiento:"))
        layout.addWidget(self.combo)
        layout.addWidget(self.info)
        layout.addWidget(botones)

    @Slot()
    def mostrar_ayuda(self):
        # Ayuda no cierra el diálogo
        self.info.setText("Modo A: funcionamiento estándar.\n"
                          "Modo B: funcionamiento avanzado.")


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.modo = "Modo A"
        self.setWindowTitle(f"{self.modo} activado")
        self.resize(400, 150)

        boton = QPushButton("Elegir modo")
        boton.clicked.connect(self.abrir_dialogo)
        self.setCentralWidget(boton)

    @Slot()
    def abrir_dialogo(self):
        # Guardamos la referencia y abrimos con open()
        self.dialogo = DialogoModo(self.modo, self)
        self.dialogo.accepted.connect(self.aplicar_modo)
        self.dialogo.open()

    @Slot()
    def aplicar_modo(self):
        # Solo se ejecuta si se acepta: leemos la opción del combo
        self.modo = self.dialogo.combo.currentText()
        self.setWindowTitle(f"{self.modo} activado")


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = VentanaPrincipal()
    ventana.show()
    sys.exit(app.exec())
