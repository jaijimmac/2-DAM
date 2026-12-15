package ApartadoC;

import java.util.concurrent.Semaphore;

public class SalaMaquinas {

	private Semaphore plazas;
	private int dentro;
	private int recaudacion;
	private int usosBasica;
	private int usosPremium;

	public SalaMaquinas(int aforo) {
		this.plazas = new Semaphore(aforo);
		this.dentro = 0;
		this.recaudacion = 0;
		this.usosBasica = 0;
		this.usosPremium = 0;
	}

	public void entrar(String nombre, Tarifa tarifa) throws InterruptedException {
		this.plazas.acquire();
		registrarEntrada(nombre, tarifa);
	}

	public void salir(String nombre) {
		registrarSalida(nombre);
		this.plazas.release();
	}

	private synchronized void registrarEntrada(String nombre, Tarifa tarifa) {
		this.dentro++;
		this.recaudacion += tarifa.getPrecio();
		if (tarifa.esPremium()) {
			this.usosPremium++;
		} else {
			this.usosBasica++;
		}
		System.out.println(nombre + " (" + tarifa + ") entra. Dentro: " + this.dentro);
	}

	private synchronized void registrarSalida(String nombre) {
		this.dentro--;
		System.out.println(nombre + " sale. Dentro: " + this.dentro);
	}

	public synchronized int getRecaudacion() {
		return this.recaudacion;
	}

	public synchronized int getUsosBasica() {
		return this.usosBasica;
	}

	public synchronized int getUsosPremium() {
		return this.usosPremium;
	}
}
