package Repository.Producto;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import Entity.Cliente;
import Entity.Producto;
import Entity.Enums.Categoria;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;
import Utiles.ProductoUtilesXML;

public class ProductoRepository implements IProdcutoRepository {
	
	private List<Producto> listadoProductos;
	private ProductoUtilesXML util;
	private File fichero;
	
	public ProductoRepository(String ruta) {
		if(ruta == null || ruta.isBlank()) {
			throw new IllegalArgumentException("La ruta del fichero no exixte o esta incompleta.");
		}
	
		this.listadoProductos = new ArrayList<Producto>();
		this.util = new ProductoUtilesXML();
		this.fichero = new File(ruta);
	}

	@Override
	public List<Producto> findAll() throws AccesoDatosException {
		if(this.listadoProductos.isEmpty()) {
			this.listadoProductos = leerArchivo();
		} 
		
		return this.listadoProductos;
	}

	@Override
	public Optional<Producto> findById(String id) throws ReferenciaInexistenteException {
		return this.listadoProductos
				.stream()
				.filter(p -> p.getCodigo().equals(id))
				.findFirst();
	}

	@Override
	public Producto addProducto(Producto product) throws ErrorValidacion {
		return null;
	}

	@Override
	public Producto updateProducto(Producto product) throws ReferenciaInexistenteException {
		return null;
	}

	@Override
	public void delProducto(String id) throws ReferenciaInexistenteException {
		
	}
	
	@Override
	public List<Producto> ordenarPorPrecioYNombre() throws AccesoDatosException{
		 List<Producto> listado = this.listadoProductos
					.stream()
					.sorted(Comparator.comparing((Producto p) -> p.getPrecio()).reversed()
							.thenComparing(Producto::getTitulo))
					.toList();
		 
		 escribirArchivo(listado);			
		 return listado;
	}
	
	@Override
	public Map<Categoria, List<Producto>> productosPorCategoria() throws AccesoDatosException {
		
		Map<Categoria, List<Producto>> mapa = new HashMap<Categoria, List<Producto>>();
		
		for(Categoria c: Categoria.values()) {
			List<Producto> listadoPorCategoria = this.listadoProductos
					.stream()
					.filter(p -> p.getCategoria().equals(c))
					.toList();
			
			mapa.put(c, listadoPorCategoria);
		}
		
		escribirProductoPorCategoria(mapa);
		
		return mapa;
	}
	
	private List<Producto> leerArchivo() throws AccesoDatosException {
		return util.leerFicheroProducto(this.fichero);
	}
	
	private void escribirArchivo(List<Producto> listado) throws AccesoDatosException{
		File carpeta = new File("src/main/resources", "salida");
		if(!carpeta.exists()) {
			carpeta.mkdir();
		}
		
		this.util.escribirProducto(listado, carpeta + "/productos_ordenados.xml");
	}
	
	private void escribirProductoPorCategoria(Map<Categoria, List<Producto>> listado) throws AccesoDatosException{
		File carpeta = new File("src/main/resources", "salida");
		if(!carpeta.exists()) {
			carpeta.mkdir();
		}
		
		this.util.escribirProductoPorCategoria(listado, carpeta + "/productos_por_categoria.xml");
	}

	

}
