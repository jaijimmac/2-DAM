package Repository.Pedido;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import Entity.Pedido;
import Entity.Producto;
import Entity.Enums.EstadoPedido;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;
import Utiles.PedidoUtilesXML;

public class PedidoRepository implements IPedidoRepository{
	
	private List<Pedido> listadoPedidos;
	private PedidoUtilesXML utiles;
	private File fichero;
	private Object filtrado;
	
	
	public PedidoRepository(String ruta) {
		if(ruta == null || ruta.isBlank()) {
			throw new IllegalArgumentException("La ruta del fichero no exixte o esta incompleta.");
		}
		
		this.listadoPedidos = new ArrayList<Pedido>();
		this.utiles = new PedidoUtilesXML();
		this.fichero = new File(ruta);
	}

	@Override
	public List<Pedido> findAll() throws AccesoDatosException {
		if(this.listadoPedidos.isEmpty()) {
			this.listadoPedidos = leerArchivo();
		}
		
		return this.listadoPedidos;
	}

	@Override
	public Optional<Pedido> findById(String id) throws ReferenciaInexistenteException {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public Pedido addPedido(Pedido pedido) throws ErrorValidacion {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Pedido updatePedido(Pedido pedido) throws ReferenciaInexistenteException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delPedido(String id) throws ReferenciaInexistenteException {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public List<Pedido> ordenarPorEstadoYFecha(EstadoPedido estado, LocalDate desde, LocalDate hasta) throws AccesoDatosException {
		List<Pedido> listado = this.listadoPedidos
				.stream()
				.filter(p -> p.getEstado() == estado)
				.filter(p -> !p.getFecha().isBefore(desde) && !p.getFecha().isAfter(hasta))
				.sorted(Comparator.comparing(Pedido::getFecha))
				.toList();
		escribirArchivo(listado, estado, desde, hasta);
		
		return listado;
	}
	

	
	private List<Pedido> leerArchivo() throws AccesoDatosException {
		return utiles.leerFicheropedidos(this.fichero);
	}
	
	private void escribirArchivo(List<Pedido> listado, EstadoPedido estado, LocalDate desde, LocalDate hasta) throws AccesoDatosException {
		File carpeta = new File("src/main/resources", "salida");
		if(!carpeta.exists()) {
			carpeta.mkdir();
		}
		
		this.utiles.escribirPedidos(listado, carpeta + "/pedidos_filtrados.xml" , estado, desde, hasta);
	}
	
}
