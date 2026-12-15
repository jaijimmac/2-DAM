package ApartadoA;

import java.util.ArrayList;
import java.util.List;

public class Sesion {

	private List<Socio> cola;
	private boolean cerrado;
	private int recaudacionBasica;
	private int recaudacionPremium;

	public Sesion() {
		this.cola = new ArrayList<Socio>();
		this.cerrado = false;
		this.recaudacionBasica = 0;
		this.recaudacionPremium = 0;
	}

	public synchronized void llegar(Socio socio) {
		this.cola.add(socio);
		System.out.println(socio.getNombre() + " (" + socio.getTarifa() + ") entra en la cola");
		notifyAll();
	}

	public synchronized Socio siguiente() throws InterruptedException {
		while (this.cola.isEmpty() && !this.cerrado) {
			wait();
		}
		if (this.cola.isEmpty()) {
			return null;
		}
		return this.cola.remove(0);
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
