package ApartadoC;

public class Socio implements Runnable {

	private SalaMaquinas sala;
	private Tarifa tarifa;
	private String nombre;

	public Socio(SalaMaquinas sala, Tarifa tarifa, String nombre) {
		this.sala = sala;
		this.tarifa = tarifa;
		this.nombre = nombre;
	}

	@Override
	public void run() {
		System.out.println(this.nombre + " espera en la puerta");
		try {
			this.sala.entrar(this.nombre, this.tarifa);
			try {
				Thread.sleep(2000 + (long) (Math.random() * 4001));
			} finally {
				this.sala.salir(this.nombre);
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}
