package Apartado2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class GestionaGimnasio {
	private static final int CLIENTES = 30;

	public static void main(String[] args) throws InterruptedException {
		GestionaGimnasio gestiona = new GestionaGimnasio();
		
		LocalDateTime fechaCrossfit = gestiona.getFecha("2027-12-02 20:30");
		LocalDateTime fechaTonificacion = gestiona.getFecha("2027-12-02 18:30");
		
		Curso crossfit = new Curso("crossfit", 12, fechaCrossfit);
		Curso tonificacion = new Curso("tonificacion", 20, fechaTonificacion);

		List<Curso> cursos = List.of(crossfit, tonificacion);
		List<Thread> reservas = new ArrayList<>();
		List<Thread> liberadores = new ArrayList<>();

		for (Curso curso : cursos) {
			for (int i = 0; i < CLIENTES; i++) {
				reservas.add(new Thread(new Reserva("cliente" + i, curso)));
			}
			
			liberadores.add(new Thread(new Liberador(curso)));
		}

		reservas.forEach(Thread::start);
		liberadores.forEach(Thread::start);

		for (Thread liberador : liberadores) {
			liberador.join();
		}

		Thread.sleep(1000);
		reservas.forEach(Thread::interrupt);

		for (Thread reserva : reservas) {
			reserva.join();
		}
	}

	private LocalDateTime getFecha(String cadenaFecha) {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		return LocalDateTime.parse(cadenaFecha, formato);
	}
}