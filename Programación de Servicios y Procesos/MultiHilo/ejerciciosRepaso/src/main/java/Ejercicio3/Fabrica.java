package Ejercicio3;

public class Fabrica {
	public static void main(String[] args) {
		Mesa mesa = new Mesa();
		Thread cortador = new Thread(new Cortador(mesa));
		Thread pintor = new Thread(new Pintor(mesa));

		cortador.start();
		pintor.start();

		try {
			cortador.join();
			pintor.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		

		System.out.println("Cadena de montaje parada");
	}
}