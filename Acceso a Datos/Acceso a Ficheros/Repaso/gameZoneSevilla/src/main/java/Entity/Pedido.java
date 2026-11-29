package Entity;

import java.util.List;
import java.util.Objects;

import org.apache.logging.log4j.util.PropertySource;
import org.apache.logging.log4j.util.PropertySource.Comparator;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import Entity.Enums.EstadoPedido;
import Exception.ErrorValidacion;

public class Pedido{
	private String id;
	private String idCliente;
	private LocalDate fecha;
	private EstadoPedido estado;
	private List<LineaPedido> lineas;
	
	public Pedido(String id, String idCliente, String fecha, String estado, List<LineaPedido> lineas) throws ErrorValidacion {
		if(id == null || id.isBlank()) {
			throw new ErrorValidacion("PEDIDO " + id + " - id: Campo obligatorio vacío");
		}
		if(!id.matches("PED\\d{3}")) {
			throw new ErrorValidacion("PEDIDO " + id + " - id: Formato de id no válido (PEDnnn)");
		}


		if(idCliente == null || idCliente.isBlank()) {
			throw new ErrorValidacion("PEDIDO " + id + " - cliente: Campo obligatorio vacío");
		}

		if(fecha == null || fecha.isBlank()) {
			throw new ErrorValidacion("PEDIDO " + id + " - fecha: Campo obligatorio vacío");
		}
		try {
			this.fecha = LocalDate.parse(fecha);
		} catch (DateTimeParseException e) {
			throw new ErrorValidacion("PEDIDO " + id + " - fecha: Fecha no válida (yyyy-MM-dd)");
		}
		if(this.fecha.isAfter(LocalDate.now())) {
			throw new ErrorValidacion("PEDIDO " + id + " - fecha: La fecha no puede ser posterior a hoy");
		}

		if(estado == null || estado.isBlank()) {
			throw new ErrorValidacion("PEDIDO " + id + " - estado: Campo obligatorio vacío");
		}
		try {
			this.estado = EstadoPedido.valueOf(estado);
		} catch (IllegalArgumentException e) {
			throw new ErrorValidacion("PEDIDO " + id + " - estado: Estado no permitido");
		}

		if(lineas == null || lineas.isEmpty()) {
			throw new ErrorValidacion("PEDIDO " + id + " - linea: El pedido debe tener al menos una línea");
		}

		this.id = id;
		this.idCliente = idCliente;
		this.lineas = lineas;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(String idCliente) {
		this.idCliente = idCliente;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public EstadoPedido getEstado() {
		return estado;
	}

	public void setEstado(EstadoPedido estado) {
		this.estado = estado;
	}

	public List<LineaPedido> getLineas() {
		return lineas;
	}

	public void setLineas(List<LineaPedido> lineas) {
		this.lineas = lineas;
	}

	@Override
	public int hashCode() {
		return Objects.hash(estado, fecha, id, idCliente, lineas);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Pedido other = (Pedido) obj;
		return estado == other.estado && Objects.equals(fecha, other.fecha) && Objects.equals(id, other.id)
				&& Objects.equals(idCliente, other.idCliente) && Objects.equals(lineas, other.lineas);
	}

	@Override
	public String toString() {
		return "Pedido [id=" + id + ", idCliente=" + idCliente + ", fecha=" + fecha + ", estado=" + estado + ", lineas="
				+ lineas + "]";
	}

	
	
	
}
