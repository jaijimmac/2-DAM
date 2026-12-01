package Ejercicio_4;

import java.util.concurrent.Semaphore;

public class PeticiónWeb implements Runnable{
	
	private Semaphore semaforo;
	
	public PeticiónWeb(Semaphore s) {
		this.semaforo = s;
	}

	public void realizarRequest(String numero) {
		try {
			this.semaforo.acquire();
			System.out.println("Hilo número " + numero + " empezando.");
			Thread.currentThread().sleep(2000);
			System.out.println("Hilo número " + numero + " termina.");
			this.semaforo.release();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void run() {
		this.realizarRequest(Thread.currentThread().getName());
	}

}
