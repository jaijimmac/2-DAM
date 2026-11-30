package boletin6;

import java.util.concurrent.Semaphore;

public class Coche implements Runnable{
	
	private Semaphore semaforo;
	
	public Coche(Semaphore s) {
		semaforo = s;
	}

	@Override
	public void run() {
		try {
			semaforo.acquire();
			System.out.println("El coche empieza a repostar");
		}catch (Exception e) {
			
		}
		
	}
}
