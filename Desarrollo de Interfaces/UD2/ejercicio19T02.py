import sys
from PySide6.QtWidgets import (QApplication, QMainWindow, QPushButton,
                               QMessageBox, QWidget, QVBoxLayout, QLabel)
from PySide6.QtCore import Qt, Slot


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Gestión de tareas")
        self.resize(400, 180)

        central = QWidget()
        layout = QVBoxLayout(central)
        self.estado = QLabel("Estado: pendiente")
        self.estado.setAlignment(Qt.AlignmentFlag.AlignCenter)
        boton = QPushButton("Gestionar tarea")
        boton.clicked.connect(self.gestionar_tarea)
        layout.addWidget(self.estado)
        layout.addWidget(boton)
        self.setCentralWidget(central)

    @Slot()
    def gestionar_tarea(self):
        mensaje = QMessageBox(self)
        mensaje.setWindowTitle("Gestionar tarea")
        mensaje.setText("¿Qué quieres hacer con la tarea?")
        mensaje.setIcon(QMessageBox.Icon.Question)

        # Botones personalizados
        completar = mensaje.addButton("Completar", QMessageBox.ButtonRole.AcceptRole)
        posponer = mensaje.addButton("Posponer", QMessageBox.ButtonRole.ActionRole)
        mantener = mensaje.addButton("Mantener sin cambios",
                                     QMessageBox.ButtonRole.RejectRole)

        # Escape o la X equivalen a «Mantener sin cambios»
        mensaje.setEscapeButton(mantener)
        mensaje.exec()

        pulsado = mensaje.clickedButton()
        if pulsado == completar:
            self.estado.setText("Tarea completada")
        elif pulsado == posponer:
            self.estado.setText("Tarea pospuesta")
        else:
            self.statusBar().showMessage("Sin cambios", 3000)


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = VentanaPrincipal()
    ventana.show()
    sys.exit(app.exec())
