import sys

from PySide6.QtCore import Qt
from PySide6.QtWidgets import (
    QApplication,
    QGridLayout,
    QLabel,
    QMainWindow,
    QVBoxLayout,
    QWidget,
)

from componentes.tarjeta_producto import TarjetaProducto

PRODUCTOS = [
    ("Teclado mecánico", "Teclado mecánico con switches rojos, retroiluminación RGB y diseño compacto.", 59.99, 5),
    ("Ratón inalámbrico", "Ratón ergonómico inalámbrico con sensor óptico de 1600 DPI.", 24.99, 3),
    ("Monitor 24 pulgadas", "Monitor Full HD IPS de 24 pulgadas con 75 Hz, entrada HDMI y marcos finos.", 129.90, 2),
    ("Auriculares gaming", "Auriculares con micrófono, sonido envolvente 7.1 y almohadillas de espuma viscoelástica.", 44.50, 0),
    ("Webcam HD", "Webcam 1080p con micrófono integrado.", 34.95, 4),
]


class MiniTienda(QMainWindow):
    def __init__(self):
        super().__init__()
        self.setWindowTitle("MiniTienda")
        self.total_anadidos = 0

        self.setStyleSheet(
            """
            QMainWindow { background-color: #eef1f7; }
            #titulo_tienda { font-size: 28px; font-weight: bold; color: #1f2a44; }
            #titulo_resumen { font-size: 18px; font-weight: bold; color: #1f2a44; }
            #resumen {
                background-color: #ffffff;
                border: 2px solid #d0d7e2;
                border-radius: 12px;
            }
            #resumen QLabel { font-size: 14px; color: #1f2a44; }
            """
        )

        central = QWidget()
        self.setCentralWidget(central)
        layout_principal = QVBoxLayout(central)
        layout_principal.setContentsMargins(24, 24, 24, 24)
        layout_principal.setSpacing(16)

        titulo = QLabel("MiniTienda")
        titulo.setObjectName("titulo_tienda")
        layout_principal.addWidget(titulo)

        rejilla = QGridLayout()
        rejilla.setSpacing(16)
        self.tarjetas = []
        for i, (nombre, descripcion, precio, stock) in enumerate(PRODUCTOS):
            tarjeta = TarjetaProducto(nombre, descripcion, precio, stock)
            tarjeta.producto_anadido.connect(self.actualizar_resumen)
            self.tarjetas.append(tarjeta)
            rejilla.addWidget(tarjeta, i // 3, i % 3)
        layout_principal.addLayout(rejilla)

        resumen = QWidget()
        resumen.setObjectName("resumen")
        resumen.setAttribute(Qt.WA_StyledBackground, True)
        layout_resumen = QVBoxLayout(resumen)
        layout_resumen.setContentsMargins(16, 12, 16, 12)

        titulo_resumen = QLabel("Resumen del carrito")
        titulo_resumen.setObjectName("titulo_resumen")
        self.lbl_total = QLabel("Productos añadidos: 0")
        self.lbl_ultimo = QLabel("Último producto añadido: Ninguno")
        layout_resumen.addWidget(titulo_resumen)
        layout_resumen.addWidget(self.lbl_total)
        layout_resumen.addWidget(self.lbl_ultimo)
        layout_principal.addWidget(resumen)

    def actualizar_resumen(self, nombre):
        self.total_anadidos += 1
        self.lbl_total.setText(f"Productos añadidos: {self.total_anadidos}")
        self.lbl_ultimo.setText(f"Último producto añadido: {nombre}")


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = MiniTienda()
    ventana.show()
    sys.exit(app.exec())
