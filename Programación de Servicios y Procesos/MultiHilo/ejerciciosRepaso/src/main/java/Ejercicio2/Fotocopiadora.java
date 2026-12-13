package Ejercicio2;

import java.util.concurrent.Semaphore;

public class Fotocopiadora {
	private static final int INTENTOS = 3;

	private Semaphore semaforo = new Semaphore(1);
	private int copias;
	private int rendidos;

	public void fotocopiar(String quien) throws InterruptedException {
		for (int intento = 1; intento <= INTENTOS; intento++) {
			if (semaforo.tryAcquire()) {
				try {
					System.out.println(quien + " fotocopia (intento " + intento + ")");
					Thread.sleep(150);
					copias++;
				} finally {
					semaforo.release();
				}
				return;
			}
			
			System.out.println(quien + " la ve ocupada (intento " + intento + ")");
			if (intento < INTENTOS) {
				Thread.sleep(200);
			}
		}
		
		rendidos--;
		System.out.println(quien + " se rinde");
	}

	public int getCopias() {
		return copias;
	}

	public int getRendidos() {
		return rendidos;
	}
}
