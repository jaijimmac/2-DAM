package Apartado2;

import java.time.LocalDateTime;

public class Reserva implements Runnable {
	private String idCliente;
	private Curso curso;
	private LocalDateTime fechaReserva;

	public Reserva(String idCliente, Curso curso) {
		this.idCliente = idCliente;
		this.curso = curso;
	}

	@Override
	public void run() {
		try {
			reservaCursoAFuturo();
		} catch (InterruptedException e) {
			System.out.println("El cliente " + idCliente + " sigue en lista de espera para el curso: " + curso.getNombre());
		}
	}

	private void reservaCursoAFuturo() throws InterruptedException {
		if (!LocalDateTime.now().isBefore(curso.getFecha())) {
			System.out.println("El curso " + curso.getNombre() + " ya ha pasado para el cliente " + idCliente);
			return;
		}
		curso.getSemaforo().acquire();
		fechaReserva = LocalDateTime.now();
		System.out.println("El cliente " + idCliente + " tiene reserva para el curso: " + curso.getNombre());
	}

	public LocalDateTime getFechaReserva() {
		return fechaReserva;
	}
}