import sys
from pathlib import Path
from PySide6.QtWidgets import (QApplication, QMainWindow, QTextEdit, QWidget,
                               QPushButton, QVBoxLayout, QHBoxLayout,
                               QFileDialog, QColorDialog, QFontDialog,
                               QMessageBox)
from PySide6.QtCore import Slot


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.archivo = None
        self.resize(650, 450)

        self.editor = QTextEdit()
        self.editor.setAcceptRichText(False)
        # Ampliación: marcar cambios pendientes
        self.editor.textChanged.connect(self.marcar_cambios)

        abrir = QPushButton("Abrir")
        guardar = QPushButton("Guardar")
        color = QPushButton("Color de fondo")
        fuente = QPushButton("Fuente")
        abrir.clicked.connect(self.abrir_archivo)
        guardar.clicked.connect(self.guardar_archivo)
        color.clicked.connect(self.cambiar_color)
        fuente.clicked.connect(self.cambiar_fuente)

        botones = QHBoxLayout()
        for boton in (abrir, guardar, color, fuente):
            botones.addWidget(boton)

        central = QWidget()
        layout = QVBoxLayout(central)
        layout.addLayout(botones)
        layout.addWidget(self.editor)
        self.setCentralWidget(central)

        self.actualizar_titulo(False)

    def actualizar_titulo(self, modificado):
        nombre = self.archivo.name if self.archivo else "Sin título"
        marca = " *" if modificado else ""
        self.setWindowTitle(f"{nombre}{marca} — Editor")

    @Slot()
    def marcar_cambios(self):
        self.actualizar_titulo(True)

    @Slot()
    def abrir_archivo(self):
        ruta, _ = QFileDialog.getOpenFileName(
            self, "Abrir archivo", "", "Archivos de texto (*.txt)")
        if not ruta:  # el usuario ha cancelado
            return
        try:
            self.archivo = Path(ruta)
            self.editor.setPlainText(self.archivo.read_text(encoding="utf-8"))
            self.actualizar_titulo(False)
        except (OSError, UnicodeDecodeError) as error:
            QMessageBox.warning(self, "Error", f"No se pudo abrir el archivo:\n{error}")

    @Slot()
    def guardar_archivo(self):
        ruta, _ = QFileDialog.getSaveFileName(
            self, "Guardar archivo", "", "Archivos de texto (*.txt)")
        if not ruta:
            return
        try:
            self.archivo = Path(ruta)
            self.archivo.write_text(self.editor.toPlainText(), encoding="utf-8")
            self.actualizar_titulo(False)
            self.statusBar().showMessage("Archivo guardado correctamente", 3000)
        except OSError as error:
            QMessageBox.warning(self, "Error", f"No se pudo guardar el archivo:\n{error}")

    @Slot()
    def cambiar_color(self):
        color = QColorDialog.getColor(parent=self, title="Color de fondo")
        if color.isValid():  # no es válido si se cancela
            # Texto negro o blanco según la luminosidad del fondo
            texto = "black" if color.lightness() > 128 else "white"
            self.editor.setStyleSheet(
                f"background-color: {color.name()}; color: {texto};")

    @Slot()
    def cambiar_fuente(self):
        aceptado, fuente = QFontDialog.getFont(self.editor.font(), self)
        if aceptado:
            self.editor.setFont(fuente)


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = VentanaPrincipal()
    ventana.show()
    sys.exit(app.exec())
