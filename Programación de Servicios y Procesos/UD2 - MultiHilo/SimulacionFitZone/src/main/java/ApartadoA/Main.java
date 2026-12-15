package ApartadoA;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		Sesion sesion = new Sesion();
		Tarifa basica = new Tarifa("BASICA", 20, 4000);
		Tarifa premium = new Tarifa("PREMIUM", 35, 3000);

		long inicio = System.currentTimeMillis();

		Thread entrenador = new Thread(new Entrenador(sesion, "Entrenador 1"));
		entrenador.start();

		List<Thread> socios = new ArrayList<Thread>();
		for (int i = 1; i <= 15; i++) {
			Tarifa t = Math.random() < 0.5 ? basica : premium;
			Thread h = new Thread(new Socio(sesion, t, "Socio " + i));
			socios.add(h);
			h.start();
		}

		try {
			for (Thread h : socios) {
				h.join();
			}
			sesion.cerrar();
			entrenador.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		long segundos = (System.currentTimeMillis() - inicio) / 1000;
		int rb = sesion.getRecaudacionBasica();
		int rp = sesion.getRecaudacionPremium();

		System.out.println("Tiempo total: " + segundos + " s");
		System.out.println("Recaudación BASICA: " + rb + " € | PREMIUM: " + rp + " € | TOTAL: " + (rb + rp) + " €");
	}
}
