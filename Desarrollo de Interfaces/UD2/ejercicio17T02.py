import sys
from PySide6.QtWidgets import (QApplication, QMainWindow, QTextEdit, QLabel,
                               QDockWidget, QToolBar)
from PySide6.QtGui import QAction
from PySide6.QtCore import Qt, Slot


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Espacio de trabajo")
        self.resize(800, 500)

        # Área central
        self.editor = QTextEdit()
        self.editor.setPlaceholderText("Área de trabajo")
        self.setCentralWidget(self.editor)

        # Panel Notas: izquierda, sin mover, cerrar ni flotar
        self.notas = QDockWidget("Notas", self)
        self.notas.setWidget(QLabel("Notas del proyecto"))
        self.notas.setFeatures(QDockWidget.DockWidgetFeature.NoDockWidgetFeatures)
        self.addDockWidget(Qt.DockWidgetArea.LeftDockWidgetArea, self.notas)

        # Panel Estado: derecha, se puede mover y hacer flotante
        self.estado = QDockWidget("Estado", self)
        self.estado.setWidget(QLabel("Sin tareas pendientes"))
        self.estado.setFeatures(
            QDockWidget.DockWidgetFeature.DockWidgetMovable
            | QDockWidget.DockWidgetFeature.DockWidgetFloatable
        )
        self.addDockWidget(Qt.DockWidgetArea.RightDockWidgetArea, self.estado)

        # Panel Ayuda: abajo, se puede mover, hacer flotante y cerrar
        self.ayuda = QDockWidget("Ayuda", self)
        self.ayuda.setWidget(QLabel("Escribe en el área central y usa el menú Ver"))
        self.ayuda.setFeatures(
            QDockWidget.DockWidgetFeature.DockWidgetMovable
            | QDockWidget.DockWidgetFeature.DockWidgetFloatable
            | QDockWidget.DockWidgetFeature.DockWidgetClosable
        )
        self.addDockWidget(Qt.DockWidgetArea.BottomDockWidgetArea, self.ayuda)

        # Menú Ver: toggleViewAction() muestra u oculta cada panel
        menu_ver = self.menuBar().addMenu("&Ver")
        menu_ver.addAction(self.notas.toggleViewAction())
        menu_ver.addAction(self.estado.toggleViewAction())
        menu_ver.addAction(self.ayuda.toggleViewAction())

        # Barra de herramientas con una acción
        self.limpiar = QAction("Limpiar", self)
        self.limpiar.triggered.connect(self.limpiar_editor)
        barra = QToolBar("Herramientas", self)
        barra.addAction(self.limpiar)
        self.addToolBar(barra)

        self.statusBar().showMessage("Espacio de trabajo preparado")

    @Slot()
    def limpiar_editor(self):
        self.editor.clear()
        self.statusBar().showMessage("Área de trabajo vacía", 3000)


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = VentanaPrincipal()
    ventana.show()
    sys.exit(app.exec())
