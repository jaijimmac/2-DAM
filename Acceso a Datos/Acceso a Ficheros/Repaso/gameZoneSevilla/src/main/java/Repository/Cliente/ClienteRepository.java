package Repository.Cliente;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Entity.Cliente;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;
import Utiles.ClienteUtilesXML;

public class ClienteRepository implements IClienteRepository{
	
	private List<Cliente> listadoClientes;
	private ClienteUtilesXML util;
	private File fichero;
	
	
	public ClienteRepository(String ruta) {
		if(ruta == null || ruta.isBlank()) {
			throw new IllegalArgumentException("La ruta del fichero no exixte o esta incompleta.");
		}
	
		this.listadoClientes = new ArrayList<Cliente>();
		this.util = new ClienteUtilesXML();
		this.fichero = new File(ruta);
	}

	@Override
	public List<Cliente> findAll() throws AccesoDatosException {
		if(this.listadoClientes.isEmpty()) {
			this.listadoClientes = leerArchivo();
		} 
		
		return this.listadoClientes;
	}

	@Override
	public Optional<Cliente> findById(String id) throws ReferenciaInexistenteException {
		Optional<Cliente> cliente = this.listadoClientes
											.stream()
											.filter(c -> c.getId().equals(id))
											.findFirst();
		if(!cliente.isPresent()) {
			throw new ReferenciaInexistenteException("El cliente con id " + id + " no existe.");
		}
		
		return cliente;
	}

	@Override
	public Cliente addCliente(Cliente cliente) throws ErrorValidacion {
		Cliente nuevo = new Cliente(cliente.getId(), cliente.getNombre(), cliente.getEmail(), cliente.getCiudad());
		nuevo.setVip(cliente.isVip());
		
		this.listadoClientes.add(nuevo);
		return nuevo;
	}

	@Override
	public Cliente updateCliente(Cliente cliente) throws ReferenciaInexistenteException {
		Optional<Cliente> antiguo = findById(cliente.getId());
		if(!antiguo.isPresent()) {
			throw new ReferenciaInexistenteException("El cliente con id " + cliente.getId() + " no existe.");
		}	
		
		antiguo.get().setId(cliente.getId());
		antiguo.get().setNombre(cliente.getNombre());
		antiguo.get().setCiudad(cliente.getCiudad());
		antiguo.get().setEmail(cliente.getEmail());
		antiguo.get().setVip(cliente.isVip());
		
		return antiguo.get();
	}

	@Override
	public void delCliente(String id) throws ReferenciaInexistenteException {
		Optional<Cliente> borrar = findById(id);
		if(!borrar.isPresent()) {
			throw new ReferenciaInexistenteException("El cliente con id " +id + " no existe.");
		}
		
		this.listadoClientes.remove(borrar.get());
	
	}
	
	private List<Cliente> leerArchivo() throws AccesoDatosException {
		return util.leerFicheroClientes(fichero);
	}
	
	
}
