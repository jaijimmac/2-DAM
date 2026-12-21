from PySide6.QtCore import Qt, Signal
from PySide6.QtWidgets import QHBoxLayout, QLabel, QPushButton, QVBoxLayout, QWidget


class TarjetaProducto(QWidget):
    """Tarjeta de un producto de la tienda, con su botón para añadirlo al carrito.

    nombre : str
        Nombre del producto.
    descripcion : str
        Características, en pocas palabras.
    precio : float
        Precio en euros.
    stock : int, optional
        Unidades que hay. Si no se indica, 1.
    parent : QWidget, optional
        Widget padre.
    """

    producto_anadido = Signal(str)

    def __init__(self, nombre, descripcion, precio, stock=1, parent=None):
        super().__init__(parent)
        self.nombre = nombre
        self.descripcion = descripcion
        self.precio = precio
        self.stock = stock

        self.setObjectName("tarjeta")
        self.setAttribute(Qt.WA_StyledBackground, True)
        self.setMinimumWidth(240)

        self.lbl_nombre = QLabel(nombre)
        self.lbl_nombre.setObjectName("nombre")

        self.lbl_descripcion = QLabel(descripcion)
        self.lbl_descripcion.setObjectName("descripcion")
        self.lbl_descripcion.setWordWrap(True)
        self.lbl_descripcion.setAlignment(Qt.AlignTop | Qt.AlignLeft)

        self.lbl_precio = QLabel()
        self.lbl_precio.setObjectName("precio")

        self.lbl_stock = QLabel()
        self.lbl_stock.setObjectName("stock")

        self.lbl_disponibilidad = QLabel()
        self.lbl_disponibilidad.setObjectName("disponibilidad")

        self.btn_anadir = QPushButton("Añadir al carrito")
        self.btn_anadir.setObjectName("btn_anadir")
        self.btn_anadir.setCursor(Qt.PointingHandCursor)

        fila_precio = QHBoxLayout()
        fila_precio.addWidget(self.lbl_precio)
        fila_precio.addStretch()
        fila_precio.addWidget(self.lbl_disponibilidad)

        layout = QVBoxLayout(self)
        layout.setContentsMargins(16, 16, 16, 16)
        layout.setSpacing(8)
        layout.addWidget(self.lbl_nombre)
        layout.addWidget(self.lbl_descripcion, 1)
        layout.addLayout(fila_precio)
        layout.addWidget(self.lbl_stock)
        layout.addWidget(self.btn_anadir)

        self.setStyleSheet(self._estilos())

        self.btn_anadir.clicked.connect(self.anadir_al_carrito)

        self.set_precio(precio)
        self.set_stock(stock)

    @staticmethod
    def _estilos():
        return """
        #tarjeta {
            background-color: #ffffff;
            border: 2px solid #d0d7e2;
            border-radius: 12px;
        }
        #nombre {
            font-size: 18px;
            font-weight: bold;
            color: #1f2a44;
        }
        #descripcion {
            font-size: 13px;
            color: #5b6478;
        }
        #precio {
            font-size: 20px;
            font-weight: bold;
            color: #0a8f4e;
        }
        #stock {
            font-size: 12px;
            color: #5b6478;
        }
        #disponibilidad {
            font-size: 12px;
            font-weight: bold;
            color: #0a8f4e;
        }
        #btn_anadir {
            background-color: #2f6fed;
            color: white;
            border: none;
            border-radius: 8px;
            padding: 8px 14px;
            font-weight: bold;
        }
        #btn_anadir:hover {
            background-color: #1c52c0;
        }
        #btn_anadir:disabled {
            background-color: #c4c9d4;
            color: #7a8194;
        }
        """

    def set_precio(self, precio):
        """Cambia el precio de la tarjeta.

        precio : float
            Precio nuevo en euros.
        """
        self.precio = precio
        self.lbl_precio.setText(self.formatear_precio(precio))

    def set_stock(self, stock):
        """Cambia el stock. Si llega a 0 pone Agotado y desactiva el botón.

        stock : int
            Unidades que quedan.
        """
        self.stock = stock
        self.lbl_stock.setText(f"Stock: {stock} unidades")
        if stock > 0:
            self.lbl_disponibilidad.setText("Disponible")
            self.btn_anadir.setEnabled(True)
        else:
            self.lbl_disponibilidad.setText("Agotado")
            self.btn_anadir.setEnabled(False)

    def anadir_al_carrito(self):
        """Resta una unidad y avisa con la señal producto_anadido.

        Si no queda stock no hace nada.
        """
        if self.stock <= 0:
            return
        self.set_stock(self.stock - 1)
        self.producto_anadido.emit(self.nombre)

    @staticmethod
    def formatear_precio(precio):
        """Pasa el precio a texto, por ejemplo 12,50 €.

        precio : float
            Precio en euros.
        """
        return f"{precio:.2f}".replace(".", ",") + " €"