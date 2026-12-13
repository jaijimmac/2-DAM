package Ejercicio4_Barco;

public class Barquero implements Runnable {
	private Barca barca;
	private String nombre;

	public Barquero(String nombre, Barca barca) {
		this.nombre = nombre;
		this.barca = barca;
	}

	@Override
	public void run() {
		System.out.println(nombre + " empieza a trabajar.");
		try {
			for (int viaje = 1; viaje <= 3; viaje++) {
				barca.iniciarTrayecto();
				Thread.sleep(1000);
				System.out.println("Finaliza el viaje nº " + viaje);
				barca.finalizarTrayecto();
			}
			System.out.println(nombre + " termina de trabajar.");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}