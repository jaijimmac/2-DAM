package Ejercicio4_Barco;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) throws InterruptedException {
		Barca barca = new Barca();
		List<Thread> hilos = new ArrayList<Thread>();

		hilos.add(new Thread(new Barquero("Juan", barca)));
		for (int i = 1; i <= 12; i++) {
			hilos.add(new Thread(new Turista("turista-" + i, barca)));
		}

		for (Thread t : hilos) {
			t.start();
		}
		for (Thread t : hilos) {
			t.join();
		}

		System.out.println("Fin de los paseos.");
	}
}