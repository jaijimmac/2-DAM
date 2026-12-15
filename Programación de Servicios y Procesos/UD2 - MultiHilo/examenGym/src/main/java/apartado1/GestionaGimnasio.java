package apartado1;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Semaphore;

public class GestionaGimnasio {
	
	
	
	public static void main(String[] args) {
		GestionaGimnasio gestiona = new GestionaGimnasio();
		
		LocalDateTime fechaCrossfit = gestiona.getFecha("2024-12-02 20:30");
		LocalDateTime fechaTonificacion = gestiona.getFecha("2024-12-02 18:30");
		
		Curso crossfit = new Curso("crossfit", 12, fechaCrossfit);
		Curso tonificacion = new Curso("tonificacion", 20, fechaTonificacion);
		
		Semaphore sCurso1 = new Semaphore(crossfit.getPlazas());
		Semaphore sCurso2 = new Semaphore(tonificacion.getPlazas());
		
		List<Thread> listaHilos = new ArrayList<Thread>();
		for (int i = 0; i < 60; i++) {
		    if (i % 2 == 0) {
		    	Thread t = new Thread(new Reserva((long) (i + 1), crossfit, sCurso1));
		        listaHilos.add(t);
		    } else {
		        Thread t = new Thread(new Reserva((long) (i + 1), tonificacion, sCurso2));
		        listaHilos.add(t);
		    }
		}
		
		for(Thread t: listaHilos) {
			t.start();
		}
		
		for(Thread t: listaHilos) {
			try {
				t.join();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
	
	private LocalDateTime getFecha(String cadenaFecha){
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		LocalDateTime fechaHora = LocalDateTime.parse(cadenaFecha, formato);
		return fechaHora;
    }
}
