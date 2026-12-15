package Ejercicio_6;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class Restaurante {
	public static void main(String[] args) {
		
		Semaphore plato = new Semaphore(0);
		Semaphore clientes = new Semaphore(3);
		List<Thread> comensales  = new ArrayList<>();
		
		Thread cocinero = new Thread(new Cocinero(plato, clientes));
		comensales.add(new Thread(new Comensal(plato, clientes), "Paco"));
		comensales.add(new Thread(new Comensal(plato, clientes), "Pedro"));
		comensales.add(new Thread(new Comensal(plato, clientes), "Pepe"));
		
		cocinero.start();
		
		for(Thread t: comensales) {
			t.start();
		}
	}
}
