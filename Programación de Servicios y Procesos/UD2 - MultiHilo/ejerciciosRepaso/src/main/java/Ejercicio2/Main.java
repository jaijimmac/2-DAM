package Ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) throws InterruptedException {
		Fotocopiadora fotocopiadora = new Fotocopiadora();
		List<Thread> hilos = new ArrayList<>();

		for (int i = 1; i <= 6; i++) {
			hilos.add(new Thread(new Profesor("Profesor " + i, fotocopiadora)));
		}
		hilos.forEach(Thread::start);
		for (Thread hilo : hilos) {
			hilo.join();
		}

		System.out.println("Fotocopias hechas: " + fotocopiadora.getCopias());
		System.out.println("Se rinden: " + fotocopiadora.getRendidos());
	}
}
