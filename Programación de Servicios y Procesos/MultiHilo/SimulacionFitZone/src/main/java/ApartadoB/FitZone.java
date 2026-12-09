package ApartadoB;

import java.util.ArrayList;
import java.util.List;

public class FitZone {

	public static void main(String[] args) {
		Sesion sesion = new Sesion();
		Tarifa basica = new Tarifa("BASICA", 20, 4000);
		Tarifa premium = new Tarifa("PREMIUM", 35, 3000);

		long inicio = System.currentTimeMillis();

		Entrenador e1 = new Entrenador(sesion, "Entrenador 1", 0);
		Entrenador e2 = new Entrenador(sesion, "Entrenador 2", 2000);
		Thread h1 = new Thread(e1);
		Thread h2 = new Thread(e2);
		h1.start();
		h2.start();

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
			h1.join();
			h2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		long segundos = (System.currentTimeMillis() - inicio) / 1000;
		int rb = sesion.getRecaudacionBasica();
		int rp = sesion.getRecaudacionPremium();

		System.out.println(e1.getNombre() + ": " + e1.getAtendidos() + " socios, " + e1.getRecaudado() + " €");
		System.out.println(e2.getNombre() + ": " + e2.getAtendidos() + " socios, " + e2.getRecaudado() + " €");
		System.out.println("Tiempo total: " + segundos + " s");
		System.out.println("Recaudación BASICA: " + rb + " € | PREMIUM: " + rp + " € | TOTAL: " + (rb + rp) + " €");
	}
}
