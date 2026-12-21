import sys

from PySide6.QtWidgets import QApplication, QHBoxLayout, QLabel, QVBoxLayout, QWidget

from componentes.tarjeta_producto import TarjetaProducto


class EjemploReutilizacion(QWidget):
    def __init__(self):
        super().__init__()
        self.setWindowTitle("Ejemplo de reutilización")
        self.pulsaciones = 0

        layout = QVBoxLayout(self)
        layout.setContentsMargins(20, 20, 20, 20)
        layout.setSpacing(14)

        layout.addWidget(QLabel("Librería de componentes: reutilización de TarjetaProducto"))

        fila = QHBoxLayout()
        self.libro = TarjetaProducto(
            "Libro de Python",
            "Guía práctica para aprender a programar con Python desde cero.",
            19.90,
            stock=3,
        )
        self.mochila = TarjetaProducto(
            "Mochila de portátil",
            "Mochila resistente al agua con compartimento acolchado para portátiles de 15 pulgadas.",
            39.00,
            stock=2,
        )
        self.agotado = TarjetaProducto("Edición limitada", "Unidad de coleccionista.", 99.00, stock=0)
        for tarjeta in (self.libro, self.mochila, self.agotado):
            tarjeta.producto_anadido.connect(self.mostrar_aviso)
            fila.addWidget(tarjeta)
        layout.addLayout(fila)

        self.lbl_aviso = QLabel("Pulsa un botón para añadir un producto")
        layout.addWidget(self.lbl_aviso)

    def mostrar_aviso(self, nombre):
        self.pulsaciones += 1
        self.lbl_aviso.setText(f"Añadido: {nombre} (total: {self.pulsaciones})")


if __name__ == "__main__":
    app = QApplication(sys.argv)
    ventana = EjemploReutilizacion()
    ventana.show()
    sys.exit(app.exec())
