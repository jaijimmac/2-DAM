package Repository.Producto;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import Entity.Producto;
import Entity.Enums.Categoria;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;
import Exception.ReferenciaInexistenteException;

public interface IProdcutoRepository {
	List<Producto> findAll() throws AccesoDatosException;
	Optional<Producto> findById(String id) throws ReferenciaInexistenteException;
	
	Producto addProducto(Producto product) throws ErrorValidacion;
	Producto updateProducto(Producto product) throws ReferenciaInexistenteException;
	void delProducto(String id) throws ReferenciaInexistenteException;
	
	List<Producto> ordenarPorPrecioYNombre() throws AccesoDatosException;
	Map<Categoria, List<Producto>> productosPorCategoria() throws AccesoDatosException;
}
