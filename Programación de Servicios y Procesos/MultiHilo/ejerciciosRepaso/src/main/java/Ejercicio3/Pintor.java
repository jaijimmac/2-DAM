package Ejercicio3;

public class Pintor implements Runnable {
	private Mesa mesa;
	private int nSillas;

	public Pintor(Mesa mesa) {
		this.mesa = mesa;
	}

	@Override
	public void run() {
		try {
			while (nSillas < 100) {
				String silla = mesa.recogerSilla();
				this.mesa.liberarHueco();
				System.out.println("Pintor: pinta " + silla);
				Thread.sleep(20);
				nSillas++;
			}
			System.out.println("Pintor: he pintado " + nSillas + " sillas");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
