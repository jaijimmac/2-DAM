package Ejercicio_5;

import java.util.concurrent.Semaphore;

public class Comensal implements Runnable {
	
	Semaphore semaforo;
	
	public Comensal(Semaphore s) {
		this.semaforo = s;
	}
	
	void come(String nombre) {
		try {
			this.semaforo.acquire();
			System.out.println(nombre + " ha cogido plato y ha empezado a comer.");
			Thread.currentThread().sleep(2000);
			System.out.println(nombre + " ha acabado de comer.");
			this.semaforo.release();
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void run() {
		this.come(Thread.currentThread().getName());
	}

}
