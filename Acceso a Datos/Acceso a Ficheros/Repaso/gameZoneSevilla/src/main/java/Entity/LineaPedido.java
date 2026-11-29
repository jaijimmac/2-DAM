package Entity;

import java.util.Objects;

import Exception.ErrorValidacion;

public class LineaPedido {

	private String codigoProducto;
	private int cantidad;

	public LineaPedido(String idPedido, String producto, String cantidad) throws ErrorValidacion {
		if(producto == null || producto.isBlank()) {
			throw new ErrorValidacion("PEDIDO " + idPedido + " - producto: Campo obligatorio vacío");
		}

		if(cantidad == null || cantidad.isBlank()) {
			throw new ErrorValidacion("PEDIDO " + idPedido + " - cantidad: Campo obligatorio vacío");
		}
		try {
			this.cantidad = Integer.parseInt(cantidad);
		} catch (NumberFormatException e) {
			throw new ErrorValidacion("PEDIDO " + idPedido + " - cantidad: Valor entero no válido");
		}
		if(this.cantidad <= 0) {
			throw new ErrorValidacion("PEDIDO " + idPedido + " - cantidad: La cantidad debe ser mayor que 0");
		}

		this.codigoProducto = producto;
	}

	public String getCodigoProducto() {
		return codigoProducto;
	}

	public void setCodigoProducto(String codigoProducto) {
		this.codigoProducto = codigoProducto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	
	

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(cantidad), codigoProducto);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		LineaPedido other = (LineaPedido) obj;
		return cantidad == other.cantidad && Objects.equals(codigoProducto, other.codigoProducto);
	}

	@Override
	public String toString() {
		return "LineaPedido [codigoProducto=" + codigoProducto + ", cantidad=" + cantidad + "]";
	}
}