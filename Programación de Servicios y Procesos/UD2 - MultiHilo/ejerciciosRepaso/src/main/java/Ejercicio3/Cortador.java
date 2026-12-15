package Ejercicio3;

public class Cortador implements Runnable {
	private Mesa mesa;

	public Cortador(Mesa mesa) {
		this.mesa = mesa;
	}

	@Override
	public void run() {
		try {
			for (int i = 1; i <= 100; i++) {
				this.mesa.reservarHueco();
				System.out.println("Cortador: corta silla-" + i);
				Thread.sleep(10);
				mesa.ponerSilla("silla-" + i);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}