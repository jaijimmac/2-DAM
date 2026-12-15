package tallerMultihilo;

import java.util.concurrent.Semaphore;

public class Mecanico implements Runnable {

	private Semaphore colaCoches;
	private Semaphore mecanico;
	
	private String nombre;
	private int duracion;

	public Mecanico(Semaphore colaCoches, Semaphore mecanico, String nombre, int duracion) {
		this.colaCoches = colaCoches;
		this.mecanico = mecanico;
		this.nombre = nombre;
		this.duracion = duracion * 1000;
	}

	
	@Override
	public void run() {
		System.out.println(nombre + " empieza a trabajar.");
		try {
			while(!Thread.currentThread().isInterrupted()) {
				colaCoches.acquire();
				Thread.sleep(1);
				System.out.println(nombre + " está reparando un coche.");
				Thread.sleep(duracion);
				System.out.println(nombre + " acabó de reparar.");
				mecanico.release();		
			} 
			
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		
		System.out.println(nombre + " acaba su jornada.");
	}

}
