package Ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class Mesa {
	private List<String> sillas = new ArrayList<String>();
	private int capacidad = 0;

	public synchronized void reservarHueco() throws InterruptedException {
		while (capacidad == 2) {
			System.out.println("Cortador: no hay hueco, espero");
			wait();
			System.out.println("Cortador: me despierto y miro si hay hueco");
		}
		
		capacidad++;
	}

	public synchronized void liberarHueco() {
		capacidad--;
		notifyAll();
	}

	public synchronized void ponerSilla(String silla) {
		sillas.add(silla);
		System.out.println("Cortador: deja " + silla);
		notifyAll();
	}

	public synchronized String recogerSilla() throws InterruptedException {
		while (sillas.isEmpty()) {
			System.out.println("Pintor: no hay sillas, espero");
			wait();
			System.out.println("Pintor: me despierto y miro si hay sillas");
		}
		
		String silla = sillas.remove(0);
		System.out.println("Pintor: coge " + silla);
		return silla;
	}
}