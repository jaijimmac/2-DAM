package Entity;

import java.util.Objects;

public class Score {

	private Long id;
	private Tipo tipo;
	private double puntuacion;
	private Estudiante estudiante_id;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Tipo getTipo() {
		return tipo;
	}
	public void setTipo(Tipo tipo) {
		this.tipo = tipo;
	}
	public double getPuntuacion() {
		return puntuacion;
	}
	public void setPuntuacion(double puntuacion) {
		this.puntuacion = puntuacion;
	}
	public Estudiante getEstudiante_id() {
		return estudiante_id;
	}
	public void setEstudiante_id(Estudiante estudiante_id) {
		this.estudiante_id = estudiante_id;
	}
	
	
	@Override
	public int hashCode() {
		return Objects.hash(estudiante_id, id, Double.valueOf(puntuacion), tipo);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Score other = (Score) obj;
		return Objects.equals(estudiante_id, other.estudiante_id) && Objects.equals(id, other.id)
				&& Double.doubleToLongBits(puntuacion) == Double.doubleToLongBits(other.puntuacion)
				&& Objects.equals(tipo, other.tipo);
	}
	@Override
	public String toString() {
		return "Score [id=" + id + ", tipo=" + tipo + ", puntuacion=" + puntuacion + ", estudiante_id=" + estudiante_id
				+ "]";
	}
	
	
	
}
