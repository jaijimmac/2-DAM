package Service.Producto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import Entity.Cliente;
import Entity.Producto;
import Entity.Enums.Categoria;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;
import Repository.Producto.ProductoRepository;

public class ProductoService implements IProductoService{
	
	private static final Logger LOGGER = LogManager.getLogger(ProductoService.class);
	
	private ProductoRepository repo;
	
	public ProductoService(String ruta) {
		try {
			
			this.repo = new ProductoRepository(ruta);
		} catch (IllegalArgumentException e) {
			LOGGER.error(e.getMessage());
		} 
	}

	@Override
	public List<Producto> findAll() {
		try {
			return repo.findAll();
		} catch (AccesoDatosException e) {
			LOGGER.error(e.getMessage(), e);
			return new ArrayList<>();
		}
	}


	@Override
	public Optional<Producto> findById(String id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public Producto addProducto(Producto product) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Producto updateProducto(Producto product)  {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delProducto(String id)  {
		
		
	}

	@Override
	public List<Producto> ordenarPorPrecioYNombre(){
		try {
			return repo.ordenarPorPrecioYNombre();
			
		} catch (AccesoDatosException e) {
			LOGGER.error(e.getMessage());
			return new ArrayList<Producto>();
		}
	}

	@Override
	public Map<Categoria, List<Producto>> productosPorCategoria() {
		try {
			return this.repo.productosPorCategoria();
		} catch (Exception e) {
			return new HashMap<Categoria, List<Producto>>();
		}
	}

}
