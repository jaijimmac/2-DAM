package Ejercicio_5B;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class Restaurante {
	public static void main(String[] args) {
		
		Semaphore semaforo = new Semaphore(0);
		List<Thread> comensales  = new ArrayList<>();
		
		Thread cocinero = new Thread(new Cocinero(semaforo));
		comensales.add(new Thread(new Comensal(semaforo), "Paco"));
		comensales.add(new Thread(new Comensal(semaforo), "Pedro"));
		comensales.add(new Thread(new Comensal(semaforo), "Pepe"));
		
		cocinero.start();
		
		for(Thread t: comensales) {
			t.start();
		}
		
	}
}
