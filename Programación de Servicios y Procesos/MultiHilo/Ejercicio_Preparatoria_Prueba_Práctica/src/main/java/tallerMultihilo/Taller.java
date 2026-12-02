package tallerMultihilo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class Taller {
	public static void main(String[] args) {
		Semaphore colaCoches = new Semaphore(0);
		Semaphore mecanico = new Semaphore(0);
		
		long inicio = System.currentTimeMillis();
		
		List<Thread> listadoCoches = new ArrayList<Thread>();
		
		Thread m1 = new Thread(new Mecanico(colaCoches, mecanico, "Pedro", 5));
		Thread m2 = new Thread(new Mecanico(colaCoches, mecanico, "Juan", 8));
		m1.start();
		m2.start();
		
		List<Thread> coches = new ArrayList<>();
		for (int i = 1; i <= 20; i++) {
			Thread t = new Thread(new Coche(colaCoches, mecanico), String.valueOf(i));
			coches.add(t);
			t.start();               
		}
		
		for (Thread t : coches) {
			try {
				t.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}               
		}
		
		try {
			m1.join();
			m2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		long fin = System.currentTimeMillis();
		System.out.println("Tiempo total: " + (fin - inicio) / 1000.0 + " segundos");
		
	}
}
