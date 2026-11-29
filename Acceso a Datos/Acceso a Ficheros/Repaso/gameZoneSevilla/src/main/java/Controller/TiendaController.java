package Controller;

import java.time.LocalDate;
import java.util.List;
import Entity.Cliente;
import Entity.Pedido;
import Entity.Producto;
import Entity.Enums.EstadoPedido;
import Service.Cliente.ClienteService;
import Service.Pedido.PedidoService;
import Service.Producto.ProductoService;

public class TiendaController {
	
	private static final String RUTA_CLIENTES = "src/main/resources/clientes.xml";
	private static final String RUTA_PRODUCTOS = "src/main/resources/productos.xml";
	private static final String RUTA_PEDIDOS = "src/main/resources/pedidos.xml";
	
	private static ClienteService clienteService = new ClienteService(RUTA_CLIENTES);
	private static ProductoService productoService = new ProductoService(RUTA_PRODUCTOS);
	private static PedidoService pedidoService = new PedidoService(RUTA_PEDIDOS);
	
	public static void main(String[] args) {
		
		List<Cliente> clientes = clienteService.findAll();
		//clientes.forEach(System.out::println);
		
		List<Producto> productos = productoService.findAll(); 
		//productos.forEach(System.out::println);
		
		List<Pedido> pedidos = pedidoService.findAll();
		//pedidos.forEach(System.out::println);
		
		productoService.ordenarPorPrecioYNombre();
		
		LocalDate desde = LocalDate.of(2026, 10, 1);
		LocalDate hasta = LocalDate.of(2026, 10, 31);
		pedidoService.ordenarPorEstadoYFecha(EstadoPedido.ENTREGADO, desde, hasta);
		
		productoService.productosPorCategoria();
		
		
	}
}
