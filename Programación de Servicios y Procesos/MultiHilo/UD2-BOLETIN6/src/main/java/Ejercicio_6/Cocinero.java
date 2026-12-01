package Ejercicio_6;

import java.util.concurrent.Semaphore;

public class Cocinero implements Runnable{

	Semaphore plato;
	Semaphore clientes;
	
	
	public Cocinero(Semaphore plato, Semaphore cilientes) {
		this.plato = plato;
		this.clientes = clientes;
	}
	
	void cocina() {
		try {
			while(true) {
				if(this.clientes.hasQueuedThreads()) {
					System.out.println("El cocinero empieza a cocinar un plato");
					Thread.currentThread().sleep(3000);
					this.plato.release(2);
					System.out.println("Ha terminado de cocinar un plato.");
				}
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
