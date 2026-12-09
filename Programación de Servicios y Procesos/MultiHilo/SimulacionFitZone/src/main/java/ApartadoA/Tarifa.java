package ApartadoA;

public class Tarifa {

	private String nombre;
	private int precio;
	private int duracion;

	public Tarifa(String nombre, int precio, int duracion) {
		this.nombre = nombre;
		this.precio = precio;
		this.duracion = duracion;
	}

	public String getNombre() {
		return this.nombre;
	}

	public int getPrecio() {
		return this.precio;
	}

	public int getDuracion() {
		return this.duracion;
	}

	public boolean esPremium() {
		return this.nombre.equals("PREMIUM");
	}

	@Override
	public String toString() {
		return this.nombre;
	}
}
