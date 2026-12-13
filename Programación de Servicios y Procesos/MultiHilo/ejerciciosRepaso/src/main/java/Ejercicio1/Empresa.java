package Ejercicio1;

import java.util.concurrent.Semaphore;

public class Empresa {
	public static void main(String[] args) {
		
		Semaphore s = new Semaphore(1);
		
		Thread e1 = new Thread(new Empleado("Ana", s));
		Thread e2 = new Thread(new Empleado("Luis", s));
		Thread e3 = new Thread(new Empleado("Marta", s));
		Thread e4 = new Thread(new Empleado("Pepe", s));
		Thread e5 = new Thread(new Empleado("Sara", s));
		e1.start();
		e2.start();
		e3.start();
		e4.start();
		e5.start();
		
		
	}
}
