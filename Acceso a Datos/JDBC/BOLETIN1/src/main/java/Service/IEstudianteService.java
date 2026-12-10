package Service;

import java.util.List;
import java.util.Optional;

import Entity.Estudiante;

public interface IEstudianteService {
	public List<Estudiante> findAll();
	public Optional<Estudiante> findById(Long id);
	public Optional<Estudiante> findByNombre(String nombre);
	
	
	public List<Estudiante> filtrarPorNotas(double nota);

}
