package Ejercicio_5B;

import java.util.concurrent.Semaphore;

public class Cocinero implements Runnable{

	Semaphore semaforo;
	
	public Cocinero(Semaphore s) {
		this.semaforo = s;
	}
	
	void cocina() {
		try {
			while(true) {
				System.out.println("El cocinero empieza a cocinar un plato");
				Thread.currentThread().sleep(3000);
				this.semaforo.release(2);
				System.out.println("Ha terminado de cocinar un plato.");
			}
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void run() {
		this.cocina();
	}
}
