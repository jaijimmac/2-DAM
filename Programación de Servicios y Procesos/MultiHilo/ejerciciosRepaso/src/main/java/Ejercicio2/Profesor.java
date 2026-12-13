package Ejercicio2;

public class Profesor implements Runnable {
	private final String nombre;
	private final Fotocopiadora fotocopiadora;

	public Profesor(String nombre, Fotocopiadora fotocopiadora) {
		this.nombre = nombre;
		this.fotocopiadora = fotocopiadora;
	}

	@Override
	public void run() {
		try {
			fotocopiadora.fotocopiar(nombre);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}