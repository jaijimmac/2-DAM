package Repository;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Entity.Estudiante;
import Settings.ConexionDB;

public class EstudianteRepository implements IEstudianteRepository{
	
    private static final Logger logger = LogManager.getLogger(EstudianteRepository.class);
	
	private List<Estudiante> listadoEstudiantes;
	
	public EstudianteRepository() {
		this.listadoEstudiantes = new ArrayList<Estudiante>();
	}

	@Override
	public List<Estudiante> findAll() throws IOException {
		if(listadoEstudiantes.isEmpty()) {
			try (Connection connection = ConexionDB.abrir()) {
				 Statement statement = connection.createStatement();
				 ResultSet resultset = statement.executeQuery("SELECT * FROM estudiantes");
				 
				 while (resultset.next()) {
		                Long id = resultset.getLong("id");
		                String nombre = resultset.getString("nombre");
		                int edad = resultset.getInt("edad");
		                String email = resultset.getString("email");
		                double nota_media = resultset.getDouble("nota_media"); 
		                
		                Estudiante estudiante = new Estudiante(id, nombre, edad, email, nota_media);
		                this.listadoEstudiantes.add(estudiante);
		            }
				 
				 return this.listadoEstudiantes;
			}catch (SQLException e) {
	            logger.error("Error en la conexión de la base de datos");
	        }
		}
		
		return this.listadoEstudiantes;
	}

	@Override
	public Optional<Estudiante> findById(Long id) throws Exception {
		Optional<Estudiante> encontrado = this.listadoEstudiantes
				.stream()
				.filter(e -> e.getId().equals(id))
				.findFirst();
		
		if(!encontrado.isPresent()) {
			throw new Exception("No se encuentra el estudiante con id: " + id);
		}
		
		return encontrado;
	}

	@Override
	public Optional<Estudiante> findByNombre(String nombre) throws Exception {
		Optional<Estudiante> encontrado = this.listadoEstudiantes
				.stream()
				.filter(e -> e.getNombre().equals(nombre))
				.findFirst();
		
		if(!encontrado.isPresent()) {
			throw new Exception("No se encuentra el estudiante con nombre: " + nombre);
		}
		
		return encontrado;
	}

	@Override
	public Estudiante addEstudiante(Estudiante estudiante) {
		return null;
	}

	@Override
	public Estudiante updateEstudiante(Estudiante estudiante) {
		return null;
	}

	@Override
	public void delUsuario(Long id) {
		
	}

	@Override
	public List<Estudiante> filtrarPorNotas(double nota) {
		return this.listadoEstudiantes
	            .stream()
	            .filter(e -> e.getNota_media() < nota)
	            .toList();
	}

}
