package Repository.Pedido;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import Entity.Pedido;
import Entity.Enums.EstadoPedido;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;

public interface  IPedidoRepository {
	List<Pedido> findAll() throws AccesoDatosException;
	Optional<Pedido> findById(String id) throws ReferenciaInexistenteException;
	
	Pedido addPedido(Pedido pedido) throws ErrorValidacion;
	Pedido updatePedido(Pedido pedido) throws ReferenciaInexistenteException;
	void delPedido(String id) throws ReferenciaInexistenteException;
	
	List<Pedido> ordenarPorEstadoYFecha(EstadoPedido estado, LocalDate desde, LocalDate hasta) throws AccesoDatosException;
}
