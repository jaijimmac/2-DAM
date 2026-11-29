package Service.Pedido;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Entity.Pedido;
import Entity.Enums.EstadoPedido;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;
import Repository.Pedido.PedidoRepository;
import Service.Cliente.ClienteService;

public class PedidoService implements IPedidoService {
	
	private static final Logger LOGGER = LogManager.getLogger(PedidoService.class);
	private PedidoRepository repo;

	public PedidoService(String ruta) {
		try {
			this.repo = new PedidoRepository(ruta);
		} catch (IllegalArgumentException e) {
			LOGGER.error(e.getMessage());
		}
	}

	@Override
	public List<Pedido> findAll(){
		try {
			return this.repo.findAll();
		} catch (AccesoDatosException e) {
			LOGGER.error(e.getMessage(), e);
			return new ArrayList<Pedido>();
		}
	}

	@Override
	public Optional<Pedido> findById(String id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public Pedido addPedido(Pedido pedido) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Pedido updatePedido(Pedido pedido) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delPedido(String id) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Pedido> ordenarPorEstadoYFecha(EstadoPedido estado, LocalDate desde, LocalDate hasta) {
		try {
			return this.repo.ordenarPorEstadoYFecha(estado, desde, hasta);
		} catch (AccesoDatosException e) {
			LOGGER.error(e.getMessage());
			return new ArrayList<Pedido>();
		}
		
	}

}
