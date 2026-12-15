package ApartadoB;

import java.util.ArrayList;
import java.util.List;

public class Sesion {

	private List<Socio> colaPremium;
	private List<Socio> colaBasica;
	private boolean cerrado;
	private int recaudacionBasica;
	private int recaudacionPremium;

	public Sesion() {
		this.colaPremium = new ArrayList<Socio>();
		this.colaBasica = new ArrayList<Socio>();
		this.cerrado = false;
		this.recaudacionBasica = 0;
		this.recaudacionPremium = 0;
	}

	public synchronized void llegar(Socio socio) {
		if (socio.getTarifa().esPremium()) {
			this.colaPremium.add(socio);
		} else {
			this.colaBasica.add(socio);
		}
		System.out.println(socio.getNombre() + " (" + socio.getTarifa() + ") entra en la cola");
		notifyAll();
	}

	public synchronized Socio siguiente() throws InterruptedException {
		while (this.colaPremium.isEmpty() && this.colaBasica.isEmpty() && !this.cerrado) {
			wait();
		}
		if (!this.colaPremium.isEmpty()) {
			return this.colaPremium.remove(0);
		}
		if (!this.colaBasica.isEmpty()) {
			return this.colaBasica.remove(0);
		}
		return null;
	}

	public synchronized void cobrar(Tarifa tarifa) {
		if (tarifa.esPremium()) {
			this.recaudacionPremium += tarifa.getPrecio();
		} else {
			this.recaudacionBasica += tarifa.getPrecio();
		}
	}

	public synchronized void cerrar() {
		this.cerrado = true;
		notifyAll();
	}

	public synchronized int getRecaudacionBasica() {
		return this.recaudacionBasica;
	}

	public synchronized int getRecaudacionPremium() {
		return this.recaudacionPremium;
	}
}
