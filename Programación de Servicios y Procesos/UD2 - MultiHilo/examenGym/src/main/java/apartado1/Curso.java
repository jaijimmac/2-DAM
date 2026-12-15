package apartado1;

import java.time.LocalDateTime;
import java.util.Objects;

public class Curso {

	private int plazas;
	private String nombre;
	private LocalDateTime fecha;
	
	public Curso( String nombre, int plazas,LocalDateTime fecha) {
		
		this.nombre = nombre;
		this.plazas = plazas;
		this.fecha = fecha;
	}

	public int getPlazas() {
		return plazas;
	}

	public void setPlazas(int plazas) {
		this.plazas = plazas;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	@Override
	public int hashCode() {
		return Objects.hash(fecha, nombre, Integer.valueOf(plazas));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Curso other = (Curso) obj;
		return Objects.equals(fecha, other.fecha) && Objects.equals(nombre, other.nombre) && plazas == other.plazas;
	}

	@Override
	public String toString() {
		return "Curso [plazas=" + plazas + ", nombre=" + nombre + ", fecha=" + fecha + "]";
	}
	
	
}
