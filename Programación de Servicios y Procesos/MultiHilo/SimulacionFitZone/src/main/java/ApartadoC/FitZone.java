package ApartadoC;

import java.util.ArrayList;
import java.util.List;

public class FitZone {

	public static void main(String[] args) {
		SalaMaquinas sala = new SalaMaquinas(5);
		Tarifa basica = new Tarifa("BASICA", 3, 0);
		Tarifa premium = new Tarifa("PREMIUM", 0, 0);

		List<Thread> socios = new ArrayList<Thread>();
		for (int i = 1; i <= 20; i++) {
			Tarifa t = Math.random() < 0.5 ? basica : premium;
			Thread h = new Thread(new Socio(sala, t, "Socio " + i));
			socios.add(h);
			h.start();
		}

		for (Thread h : socios) {
			try {
				h.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

		System.out.println("Usos BASICA: " + sala.getUsosBasica());
		System.out.println("Usos PREMIUM: " + sala.getUsosPremium());
		System.out.println("Recaudación sala: " + sala.getRecaudacion() + " €");
	}
}
