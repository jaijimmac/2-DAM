package Ejercicio_6;

import java.util.concurrent.Semaphore;

public class Comensal implements Runnable {
	
	Semaphore plato;
	Semaphore clientes;
	
	public Comensal(Semaphore plato, Semaphore clientes) {
		this.plato = plato;
		this.clientes = clientes;
	}
	
	void come(String nombre) {
		try {
			this.plato.acquire();
			System.out.println(nombre + " ha cogido plato y ha empezado a comer.");
			Thread.currentThread().sleep(2000);
			
			this.clientes.release(1);
			System.out.println(nombre + " ha acabado de comer.");

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void run() {
		this.come(Thread.currentThread().getName());
	}

}
