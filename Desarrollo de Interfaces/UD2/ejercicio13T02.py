import sys
from PySide6.QtWidgets import (QApplication, QMainWindow, QWidget, QPushButton,
                               QLineEdit, QLabel, QVBoxLayout, QHBoxLayout,
                               QFormLayout, QStackedLayout)


class VentanaPrincipal(QMainWindow):

    def __init__(self):
        super().__init__()
        self.setWindowTitle("Gestión de proyectos")
        self.resize(650, 350)

        # Contenedor central con un layout horizontal: navegación | contenido
        central = QWidget()
        principal = QHBoxLayout(central)
        self.setCentralWidget(central)

        # Zona izquierda: botones de navegación en columna
        navegacion = QVBoxLayout()
        self.boton_proyectos = QPushButton("Proyectos")
        self.boton_usuarios = QPushButton("Usuarios")
        self.boton_configuracion = QPushButton("Configuración")
        navegacion.addWidget(self.boton_proyectos)
        navegacion.addWidget(self.boton_usuarios)
        navegacion.addWidget(self.boton_configuracion)
        navegacion.addStretch()

        # Zona derecha (ampliación): páginas que se alternan con QStackedLayout
        self.paginas = QStackedLayout()
        self.paginas.addWidget(self.crear_pagina_proyecto())
        self.paginas.addWidget(QLabel("Página de usuarios"))
        self.paginas.addWidget(QLabel("Página de configuración"))

        principal.addLayout(navegacion)
        principal.addLayout(self.paginas, 1)

        # Cada botón muestra su página
        self.boton_proyectos.clicked.connect(lambda: self.paginas.setCurrentIndex(0))
        self.boton_usuarios.clicked.connect(lambda: self.paginas.setCurrentIndex(1))
        self.boton_configuracion.clicked.connect(lambda: self.paginas.setCurrentIndex(2))

    def crear_pagina_proyecto(self):
        pagina = QWidget()
        contenido = QVBoxLayout(pagina)

        # Formulario con etiquetas y campos
        formulario = QFormLayout()
        formulario.addRow("Nombre del proyecto:", QLineEdit())
        formulario.addRow("Responsable:", QLineEdit())
        contenido.addLayout(formulario)

        # Empuja los botones hacia abajo
        contenido.addStretch()

        # Fila de botones agrupados a la derecha
        botones = QHBoxLayout()
        botones.addStretch()
        botones.addWidget(QPushButton("Cancelar"))
        botones.addWidget(QPushButton("Guardar"))
        contenido.addLayout(botones)

        return pagina


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = VentanaPrincipal()
    ventana.show()
    sys.exit(app.exec())
