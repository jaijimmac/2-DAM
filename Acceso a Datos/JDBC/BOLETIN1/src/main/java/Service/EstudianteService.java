package Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Entity.Estudiante;
import Repository.EstudianteRepository;

public class EstudianteService implements IEstudianteService {
	
    private static final Logger logger = LogManager.getLogger(EstudianteRepository.class);

	private EstudianteRepository repo;
	
	public EstudianteService() {
		this.repo = new EstudianteRepository();
	}

	@Override
	public List<Estudiante> findAll() {
		try {
			return this.repo.findAll();
		} catch (IOException e) {
			logger.error(e.getMessage());
			return new ArrayList<Estudiante>();
		}
	}

	@Override
	public Optional<Estudiante> findById(Long id) {
		try {
			return this.repo.findById(id);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return Optional.empty();
		}
	}

	@Override
	public Optional<Estudiante> findByNombre(String nombre) {
		try {
			return this.repo.findByNombre(nombre);
		} catch (Exception e) {
			logger.error(e.getMessage());
			return Optional.empty();
		}
	}

	@Override
	public List<Estudiante> filtrarPorNotas(double nota) {
		return this.repo.filtrarPorNotas(nota);
	}
}
