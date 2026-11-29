package Service.Cliente;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Entity.Cliente;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;
import Repository.Cliente.ClienteRepository;

public class ClienteService implements IClienteService {
	
	private static final Logger LOGGER = LogManager.getLogger(ClienteService.class);
	
	private ClienteRepository repo;
	
	public ClienteService(String ruta) {
		try {
			
			this.repo = new ClienteRepository(ruta);
		} catch (IllegalArgumentException e) {
			LOGGER.error(e.getMessage());
		} 
	}


	@Override
	public List<Cliente> findAll() {
		try {
			return repo.findAll();
		} catch (AccesoDatosException e) {
			LOGGER.error(e.getMessage(), e);
			return new ArrayList<>();
		}
	}

	@Override
	public Optional<Cliente> findById(String id){
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public Cliente addCliente(Cliente cliente){
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Cliente updateCliente(Cliente cliente){
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delCliente(String id) {
		// TODO Auto-generated method stub
		
	}

}
