package Service.Cliente;

import java.util.List;
import java.util.Optional;

import Entity.Cliente;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;

public interface IClienteService {
	List<Cliente> findAll();
	Optional<Cliente> findById(String id);
	
	Cliente addCliente(Cliente cliente);
	Cliente updateCliente(Cliente cliente);
	void delCliente(String id);
}
