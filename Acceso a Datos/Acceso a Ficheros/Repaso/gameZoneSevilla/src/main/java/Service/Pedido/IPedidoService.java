package Service.Pedido;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import Entity.Pedido;
import Entity.Enums.EstadoPedido;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;

public interface IPedidoService {
	List<Pedido> findAll();
	Optional<Pedido> findById(String id);
	
	Pedido addPedido(Pedido pedido);
	Pedido updatePedido(Pedido pedido);
	void delPedido(String id);
	
	List<Pedido> ordenarPorEstadoYFecha(EstadoPedido estado, LocalDate desde, LocalDate hasta);

}
