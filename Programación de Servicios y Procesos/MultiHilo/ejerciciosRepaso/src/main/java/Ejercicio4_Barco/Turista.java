package Ejercicio4_Barco;

public class Turista implements Runnable {
	private Barca barca;
	private String nombre;

	public Turista(String nombre, Barca barca) {
		this.nombre = nombre;
		this.barca = barca;
	}

	@Override
	public void run() {
		try {
			Thread.sleep((int) (Math.random() * 2001));
			System.out.println(nombre + " llega al muelle.");
			barca.subirBarca(nombre);
			barca.bajarBarca(nombre);
			System.out.println(nombre + " se marcha.");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}