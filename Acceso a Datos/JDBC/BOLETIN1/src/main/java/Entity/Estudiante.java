package Entity;

import java.util.Objects;

public class Estudiante {
	
	private Long id;
	private String nombre;
	private int edad;
	private String email;
	private double nota_media;
	
	public Estudiante(Long id, String nombre, int edad, String email, double nota_media) {
		this.id = id;
		this.nombre = nombre;
		this.edad = edad;
		this.email = email;
		this.nota_media = nota_media;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public double getNota_media() {
		return nota_media;
	}

	public void setNota_media(double nota_media) {
		this.nota_media = nota_media;
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(edad), email, id, nombre, Double.valueOf(nota_media));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Estudiante other = (Estudiante) obj;
		return edad == other.edad && Objects.equals(email, other.email) && Objects.equals(id, other.id)
				&& Objects.equals(nombre, other.nombre)
				&& Double.doubleToLongBits(nota_media) == Double.doubleToLongBits(other.nota_media);
	}

	@Override
	public String toString() {
		return "Estudiante [id=" + id + ", nombre=" + nombre + ", edad=" + edad + ", email=" + email + ", nota_media="
				+ nota_media + "]";
	}
	
	

}
