package Service.Producto;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import Entity.Producto;
import Entity.Enums.Categoria;

public interface IProductoService {
	List<Producto> findAll();
	Optional<Producto> findById(String id);
	
	Producto addProducto(Producto product);
	Producto updateProducto(Producto product);
	void delProducto(String id);
	
	List<Producto> ordenarPorPrecioYNombre();
	Map<Categoria, List<Producto>> productosPorCategoria();
}
