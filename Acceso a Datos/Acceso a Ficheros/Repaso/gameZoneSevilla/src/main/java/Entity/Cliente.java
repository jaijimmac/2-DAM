package Entity;

import java.util.Objects;

import Exception.ErrorValidacion;

public class Cliente {
	private String id;
	private String nombre;
	private String email;
	private String ciudad;
	private boolean vip;
	
	public Cliente(String id, String nombre, String email, String ciudad, String vip) throws ErrorValidacion {
		if(id == null || id.isBlank()) {
			throw new ErrorValidacion("CLIENTE " + id + " - id: Campo obligatorio vacío");
		}
		if(!id.matches("C\\d{2}")) {
			throw new ErrorValidacion("CLIENTE " + id + " - id: Formato de id no válido (Cnn)");
		}

		if(nombre == null) {
			throw new ErrorValidacion("CLIENTE " + id + " - nombre: Campo obligatorio ausente");
		}
		if(nombre.isBlank()) {
			throw new ErrorValidacion("CLIENTE " + id + " - nombre: Campo obligatorio vacío");
		}

		if(email != null && !email.isBlank() && !email.contains("@")) {
			throw new ErrorValidacion("CLIENTE " + id + " - email: Formato de email no válido");
		}

		if(ciudad == null) {
			throw new ErrorValidacion("CLIENTE " + id + " - ciudad: Campo obligatorio ausente");
		}
		if(ciudad.isBlank()) {
			throw new ErrorValidacion("CLIENTE " + id + " - ciudad: Campo obligatorio vacío");
		}

		if(vip != null && !vip.isBlank() && !vip.equals("true") && !vip.equals("false")) {
			throw new ErrorValidacion("CLIENTE " + id + " - vip: Valor booleano no válido (true/false)");
		}

		this.id = id;
		this.nombre = nombre;
		this.email = email;
		this.ciudad = ciudad;
		this.vip = "true".equals(vip);
	}

	public Cliente(String id, String nombre, String email, String ciudad) throws ErrorValidacion {
		this(id, nombre, email, ciudad, null);  
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public boolean isVip() {
		return vip;
	}

	public void setVip(boolean vip) {
		this.vip = vip;
	}

	@Override
	public int hashCode() {
		return Objects.hash(ciudad, email, id, nombre, Boolean.valueOf(vip));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Cliente other = (Cliente) obj;
		return Objects.equals(ciudad, other.ciudad) && Objects.equals(email, other.email)
				&& Objects.equals(id, other.id) && Objects.equals(nombre, other.nombre) && vip == other.vip;
	}

	@Override
	public String toString() {
		return "Cliente [id=" + id + ", nombre=" + nombre + ", email=" + email + ", ciudad=" + ciudad + ", vip=" + vip
				+ "]";
	}
}
