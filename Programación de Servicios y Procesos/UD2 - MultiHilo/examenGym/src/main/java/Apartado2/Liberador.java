package Apartado2;

public class Liberador implements Runnable {
	private Curso curso;

	public Liberador(Curso curso) {
		this.curso = curso;
	}

	@Override
	public void run() {
		try {
			Thread.sleep(30000);
			int ocupadas = curso.getPlazas() - curso.getSemaforo().availablePermits();
			System.out.println("Se liberan " + ocupadas + " plazas del curso: " + curso.getNombre());
			curso.getSemaforo().release(ocupadas);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}
}