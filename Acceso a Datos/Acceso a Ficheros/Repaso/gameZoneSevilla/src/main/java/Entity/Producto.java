package Entity;

import java.util.Objects;

import Entity.Enums.Categoria;
import Entity.Enums.Plataforma;
import Exception.ErrorValidacion;

public class Producto implements Comparable<Producto>{
	
	private String codigo;
	private String titulo;
	private Categoria categoria;
	private Plataforma plataforma;
	private double precio;
	private int stock;
	
	public Producto(String codigo, String categoria, String titulo, String plataforma, String precio, String stock) throws ErrorValidacion {
		if(codigo == null || codigo.isBlank()) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - codigo: Campo obligatorio vacío");
		}
		if(!codigo.matches("P\\d{3}")) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - codigo: Formato de código no válido (Pnnn)");
		}

		if(categoria == null || categoria.isBlank()) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - categoria: Campo obligatorio vacío");
		}
		try {
			this.categoria = Categoria.valueOf(categoria);
		} catch (IllegalArgumentException e) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - categoria: Categoría no permitida");
		}
		if(titulo == null) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - titulo: Campo obligatorio ausente");
		}
		if(titulo.isBlank()) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - titulo: Campo obligatorio vacío");
		}

		if(plataforma == null || plataforma.isBlank()) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - plataforma: Campo obligatorio vacío");
		}
		try {
			this.plataforma = Plataforma.valueOf(plataforma);
		} catch (IllegalArgumentException e) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - plataforma: Plataforma no permitida");
		}

		if(precio == null || precio.isBlank()) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - precio: Campo obligatorio vacío");
		}
		try {
			this.precio = Double.parseDouble(precio);
		} catch (NumberFormatException e) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - precio: Valor numérico no válido");
		}
		if(this.precio <= 0) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - precio: El precio debe ser mayor que 0");
		}
		if(!precio.matches("\\d+(\\.\\d{1,2})?")) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - precio: El precio admite como máximo 2 decimales");
		}
		if(stock == null || stock.isBlank()) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - stock: Campo obligatorio vacío");
		}
		try {
			this.stock = Integer.parseInt(stock);
		} catch (NumberFormatException e) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - stock: Valor entero no válido");
		}
		if(this.stock < 0) {
			throw new ErrorValidacion("PRODUCTO " + codigo + " - stock: El stock no puede ser negativo");
		}

		this.codigo = codigo;
		this.titulo = titulo;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Categoria getCategoria() {
		return categoria;
	}

	public void setCategoria(Categoria categoria) {
		this.categoria = categoria;
	}

	public Plataforma getPlataforma() {
		return plataforma;
	}

	public void setPlataforma(Plataforma plataforma) {
		this.plataforma = plataforma;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	@Override
	public int hashCode() {
		return Objects.hash(categoria, codigo, plataforma, Double.valueOf(precio), Integer.valueOf(stock), titulo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto other = (Producto) obj;
		return categoria == other.categoria && Objects.equals(codigo, other.codigo) && plataforma == other.plataforma
				&& Double.doubleToLongBits(precio) == Double.doubleToLongBits(other.precio) && stock == other.stock
				&& Objects.equals(titulo, other.titulo);
	}

	@Override
	public String toString() {
		return "Producto [codigo=" + codigo + ", titulo=" + titulo + ", categoria=" + categoria + ", plataforma="
				+ plataforma + ", precio=" + precio + ", stock=" + stock + "]";
	}

	@Override
	public int compareTo(Producto o) {
		return this.titulo.compareTo(o.getTitulo());
	}
	
	
	
}
