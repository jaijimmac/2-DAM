package Ejercicio4_Barco;

import java.util.ArrayList;
import java.util.List;

public class Barca {
	private List<String> barca = new ArrayList<String>();
	private int capacidad = 4;
	private int bajados = 0;
	private boolean puedenBajar = false;

	public synchronized void subirBarca(String turista) throws InterruptedException {
		while (barca.size() == capacidad) {
			System.out.println(turista + " espera en el muelle.");
			wait();
		}
		barca.add(turista);
		System.out.println(turista + " sube a la barca (" + barca.size() + "/" + capacidad + ").");
		notifyAll();
	}

	public synchronized void bajarBarca(String turista) throws InterruptedException {
		while (!puedenBajar) {
			wait();
		}
		bajados++;
		System.out.println(turista + " baja de la barca.");
		notifyAll();
	}

	public synchronized void iniciarTrayecto() throws InterruptedException {
		while (barca.size() < capacidad) {
			wait();
		}
		System.out.println("Se inicia el viaje con " + barca);
	}

	public synchronized void finalizarTrayecto() throws InterruptedException {
		puedenBajar = true;
		System.out.println("El barquero avisa de que pueden bajar.");
		notifyAll();
		while (bajados < capacidad) {
			wait();
		}
		barca.clear();
		bajados = 0;
		puedenBajar = false;
		System.out.println("La barca queda libre.");
		notifyAll();
	}
}