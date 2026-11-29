package Repository.Cliente;

import java.util.List;
import java.util.Optional;

import Entity.Cliente;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;

public interface IClienteRepository {
	
	List<Cliente> findAll() throws AccesoDatosException;
	Optional<Cliente> findById(String id) throws ReferenciaInexistenteException;
	
	Cliente addCliente(Cliente cliente) throws ErrorValidacion;
	Cliente updateCliente(Cliente cliente) throws ReferenciaInexistenteException;
	void delCliente(String id) throws ReferenciaInexistenteException;
}
