package Entity;

import java.util.Objects;

public class Direccion {
	private Long id;
	private String calle;
	private String ciudad;
	private int codidigo_postal;
	private Estudiante estudiante_id;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public int getCodidigoPostal() {
		return codidigo_postal;
	}
	public void setCodidigoPostal(int codidigoPostal) {
		this.codidigo_postal = codidigoPostal;
	}
	public Estudiante getEstudiante_id() {
		return estudiante_id;
	}
	public void setEstudiante_id(Estudiante estudiante_id) {
		this.estudiante_id = estudiante_id;
	}
	@Override
	public int hashCode() {
		return Objects.hash(calle, ciudad, Integer.valueOf(codidigo_postal), estudiante_id, id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Direccion other = (Direccion) obj;
		return Objects.equals(calle, other.calle) && Objects.equals(ciudad, other.ciudad)
				&& codidigo_postal == other.codidigo_postal && Objects.equals(estudiante_id, other.estudiante_id)
				&& Objects.equals(id, other.id);
	}
	@Override
	public String toString() {
		return "Direccion [id=" + id + ", calle=" + calle + ", ciudad=" + ciudad + ", codidigoPostal=" + codidigo_postal
				+ ", estudiante_id=" + estudiante_id + "]";
	}
	
	
}
