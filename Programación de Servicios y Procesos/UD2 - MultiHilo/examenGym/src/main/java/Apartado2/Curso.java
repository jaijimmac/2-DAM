package Apartado2;

import java.time.LocalDateTime;
import java.util.concurrent.Semaphore;

public class Curso {
	private String nombre;
	private int plazas;
	private LocalDateTime fecha;
	private Semaphore semaforo;

	public Curso(String nombre, int plazas, LocalDateTime fecha) {
		this.nombre = nombre;
		this.plazas = plazas;
		this.fecha = fecha;
		this.semaforo = new Semaphore(plazas, true);
	}

	public String getNombre() {
		return nombre;
	}

	public int getPlazas() {
		return plazas;
	}

	public LocalDateTime getFecha() {
		return fecha;
	}

	public Semaphore getSemaforo() {
		return semaforo;
	}
}