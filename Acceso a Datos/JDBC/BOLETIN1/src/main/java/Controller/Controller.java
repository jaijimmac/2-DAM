package Controller;

import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Entity.Estudiante;
import Service.EstudianteService;


public class Controller {
    private static final Logger logger = LogManager.getLogger(Controller.class);
    
	public static void main(String[] args) {
		
		EstudianteService servicio = new EstudianteService();
		
		List<Estudiante> estudiantes = servicio.findAll();
		estudiantes.forEach(e -> {
			//logger.info(e.toString());
		});
	
		Optional<Estudiante> estudianteId = servicio.findById(1L);
		//logger.info(estudianteId);
		
		Optional<Estudiante> estudianteNombre = servicio.findByNombre("Luis Pérez");
		//logger.info(estudianteNombre);
		
		List<Estudiante> estudiantesNotas = servicio.filtrarPorNotas(8);
		estudiantesNotas.forEach(e -> {
			//logger.info(e.toString());
		});
	}
}
