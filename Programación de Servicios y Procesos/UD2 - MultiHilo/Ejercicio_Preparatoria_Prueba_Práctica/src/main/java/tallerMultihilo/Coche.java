package tallerMultihilo;

import java.util.concurrent.Semaphore;

public class Coche implements Runnable{
	
	Semaphore colaCoches;
	Semaphore mecanico;
	
	public Coche(Semaphore colaCoches, Semaphore mecanico) {
		this.colaCoches = colaCoches;
		this.mecanico = mecanico;
	}
	

	@Override
	public void run() {
		 String nombre = Thread.currentThread().getName();
		 try {
			 System.out.println("El coche " + nombre + " esta en cola.");
			 mecanico.acquire();
			 System.out.println("El coche " + nombre + " sale del taller.");
			 colaCoches.release();
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
	
}
