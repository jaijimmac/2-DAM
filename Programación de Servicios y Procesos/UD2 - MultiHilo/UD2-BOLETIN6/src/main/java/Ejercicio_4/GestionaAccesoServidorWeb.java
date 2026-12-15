package Ejercicio_4;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class GestionaAccesoServidorWeb {
	public static void main(String[] args) {
		
		Semaphore semaforo = new Semaphore(12);
		
		List<Thread> hilos = new ArrayList<>();
		
		for(int i = 0; i <= 20; i++) {
			hilos.add(new Thread(new PeticiónWeb(semaforo), "Nombre hilo " + (i+1)));
		}
		
		for(Thread t: hilos) {
			t.start();
		}
		
	}
}
