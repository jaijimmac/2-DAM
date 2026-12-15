package ApartadoA;

public class Entrenador implements Runnable {

	private Sesion sesion;
	private String nombre;

	public Entrenador(Sesion sesion, String nombre) {
		this.sesion = sesion;
		this.nombre = nombre;
	}

	@Override
	public void run() {
		System.out.println(this.nombre + " empieza a trabajar");
		try {
			Socio socio = this.sesion.siguiente();
			while (socio != null) {
				System.out.println(this.nombre + " empieza sesión con " + socio.getNombre() + " (" + socio.getTarifa() + ")");
				Thread.sleep(socio.getTarifa().getDuracion());
				this.sesion.cobrar(socio.getTarifa());
				System.out.println(this.nombre + " termina sesión con " + socio.getNombre() + " (" + socio.getTarifa() + ")");
				socio = this.sesion.siguiente();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
		System.out.println(this.nombre + " termina su jornada");
	}
}
