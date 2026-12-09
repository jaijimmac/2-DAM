package ApartadoA;

public class Socio implements Runnable {

	private Sesion sesion;
	private Tarifa tarifa;
	private String nombre;

	public Socio(Sesion sesion, Tarifa tarifa, String nombre) {
		this.sesion = sesion;
		this.tarifa = tarifa;
		this.nombre = nombre;
	}

	public Tarifa getTarifa() {
		return this.tarifa;
	}

	public String getNombre() {
		return this.nombre;
	}

	@Override
	public void run() {
		this.sesion.llegar(this);
	}
}
