package Repository;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import Entity.Estudiante;

public interface IEstudianteRepository {

	public List<Estudiante> findAll() throws IOException;
	public Optional<Estudiante> findById(Long id) throws Exception;
	public Optional<Estudiante> findByNombre(String nombre) throws Exception;
	
	public Estudiante addEstudiante(Estudiante estudiante);
	public Estudiante updateEstudiante(Estudiante estudiante);
	public void delUsuario(Long id);
	
	public List<Estudiante> filtrarPorNotas(double nota);
	
}
