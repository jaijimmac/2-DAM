package apartado1;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.Semaphore;

public class Reserva implements Runnable{
	private Long idCliente;
	private Curso curso;
	private LocalDateTime fechaReserva;
	
	private Semaphore semaphore;
	
	public Reserva(Long idCliente,Curso curso, Semaphore semaphore) {
		
		this.idCliente = idCliente;
		this.curso = curso;
		this.fechaReserva = LocalDateTime.now();
		this.semaphore = semaphore;
	}


	@Override
	public void run() {
		try {
			this.semaphore.acquire();
			System.out.println("El cliente " + idCliente + " tiene reserva para el curso: " + curso.getNombre());
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
	}
	
	
}
