package ApartadoB;

public class Entrenador implements Runnable {

	private Sesion sesion;
	private String nombre;
	private int tiempoExtra;
	private int atendidos;
	private int recaudado;

	public Entrenador(Sesion sesion, String nombre, int tiempoExtra) {
		this.sesion = sesion;
		this.nombre = nombre;
		this.tiempoExtra = tiempoExtra;
		this.atendidos = 0;
		this.recaudado = 0;
	}

	public String getNombre() {
		return this.nombre;
	}

	public int getAtendidos() {
		return this.atendidos;
	}

	public int getRecaudado() {
		return this.recaudado;
	}

	@Override
	public void run() {
		System.out.println(this.nombre + " empieza a trabajar");
		try {
			Socio socio = this.sesion.siguiente();
			while (socio != null) {
				System.out.println(this.nombre + " empieza sesión con " + socio.getNombre() + " (" + socio.getTarifa() + ")");
				Thread.sleep(socio.getTarifa().getDuracion() + this.tiempoExtra);
				this.sesion.cobrar(socio.getTarifa());
				this.atendidos++;
				this.recaudado += socio.getTarifa().getPrecio();
				System.out.println(this.nombre + " termina sesión con " + socio.getNombre() + " (" + socio.getTarifa() + ")");
				socio = this.sesion.siguiente();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		System.out.println(this.nombre + " termina su jornada");
	}
}
