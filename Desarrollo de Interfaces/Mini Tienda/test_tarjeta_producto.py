from componentes.tarjeta_producto import TarjetaProducto


def crear_tarjeta(qtbot, stock=None):
    if stock is None:
        tarjeta = TarjetaProducto("Teclado", "Teclado mecánico", 49.99)
    else:
        tarjeta = TarjetaProducto("Teclado", "Teclado mecánico", 49.99, stock)
    qtbot.addWidget(tarjeta)
    return tarjeta


def test_datos_iniciales(qtbot):
    tarjeta = crear_tarjeta(qtbot)
    assert tarjeta.lbl_nombre.text() == "Teclado"
    assert tarjeta.lbl_precio.text() == "49,99 €"


def test_stock_por_defecto(qtbot):
    tarjeta = crear_tarjeta(qtbot)
    assert tarjeta.stock == 1
    assert tarjeta.lbl_disponibilidad.text() == "Disponible"


def test_cambio_de_precio(qtbot):
    tarjeta = crear_tarjeta(qtbot)
    tarjeta.set_precio(24.5)
    assert tarjeta.lbl_precio.text() == "24,50 €"


def test_cambio_de_stock_a_cero(qtbot):
    tarjeta = crear_tarjeta(qtbot, stock=3)
    tarjeta.set_stock(0)
    assert tarjeta.lbl_disponibilidad.text() == "Agotado"
    assert not tarjeta.btn_anadir.isEnabled()


def test_boton_reduce_stock(qtbot):
    tarjeta = crear_tarjeta(qtbot, stock=3)
    tarjeta.btn_anadir.click()
    assert tarjeta.stock == 2
    assert tarjeta.lbl_stock.text() == "Stock: 2 unidades"


def test_boton_agota_producto(qtbot):
    tarjeta = crear_tarjeta(qtbot, stock=1)
    tarjeta.btn_anadir.click()
    assert tarjeta.stock == 0
    assert tarjeta.lbl_disponibilidad.text() == "Agotado"
    assert not tarjeta.btn_anadir.isEnabled()


def test_senal_producto_anadido(qtbot):
    tarjeta = crear_tarjeta(qtbot, stock=2)
    with qtbot.waitSignal(tarjeta.producto_anadido) as bloqueo:
        tarjeta.btn_anadir.click()
    assert bloqueo.args == ["Teclado"]


def test_producto_agotado_no_se_anade(qtbot):
    tarjeta = crear_tarjeta(qtbot, stock=0)
    with qtbot.assertNotEmitted(tarjeta.producto_anadido):
        tarjeta.anadir_al_carrito()
    assert tarjeta.stock == 0
