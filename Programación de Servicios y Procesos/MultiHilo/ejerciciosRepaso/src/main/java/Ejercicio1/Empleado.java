package Ejercicio1;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Empleado implements Runnable{
	
	private String nombre;
	private Semaphore s;
	
	public Empleado(String nombre, Semaphore s) {
		this.nombre = nombre;
		this.s = s;
	}
	
	
	public String getNombre() {
		return this.nombre;
	}


	@Override
	public void run() {
	    System.out.println(this.nombre + " espera a la reunión.");
	    try {
	    	long inicio = System.currentTimeMillis();
	    	this.s.acquire();
	    	if (System.currentTimeMillis() - inicio >= 1000) {
    	        System.out.println(this.nombre + " hace la reunión por vídeo.");
    	        return;
    	    }    
	

	    	System.out.println(this.nombre + " entra a la reunión.");
	    	Thread.sleep(300);
	    	this.s.release();
	    	System.out.println(this.nombre + " sale de la reunión.");
	    } catch (InterruptedException e) {
	        e.printStackTrace();
	    }
	}
}
