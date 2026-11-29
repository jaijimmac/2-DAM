package Utiles;

import java.io.File;
import java.io.IOException;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import Entity.Producto;
import Entity.Enums.Categoria;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;

public class ProductoUtilesXML {
	private static final Logger LOGGER = LogManager.getLogger(ProductoUtilesXML.class);
	
	public List<Producto> leerFicheroProducto(File fichero) throws AccesoDatosException{
		List<Producto> listadoProductos = new ArrayList<Producto>();
		int productosDescartados = 0;
		
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(fichero);
            doc.getDocumentElement().normalize();
           
            
            NodeList productos = doc.getElementsByTagName("producto");
            Set<String> idsLeidos = new HashSet<>();
            
            for(int i = 0; i < productos.getLength(); i++) {
            	Element elementoProducto = (Element) productos.item(i); 
            	
            	try {
            		Producto producto = leerProducto(elementoProducto);
            		if (!idsLeidos.add(producto.getCodigo())) {
                        throw new ErrorValidacion("el id " + producto.getCodigo() + " está repetido.");
            		}
            		
            		listadoProductos.add(producto);
            	
            	} catch (ErrorValidacion e) {
            		productosDescartados++;
            		LOGGER.error(e.getMessage());
            	}
            }
            
		} catch (ParserConfigurationException e) {
            throw new AccesoDatosException("Error al configurar el lector XML: " + e.getMessage(), e);
        } catch (SAXException e) {
            throw new AccesoDatosException("El fichero XML está mal formado: " + e.getMessage(), e);
        } catch (IOException e) {
            throw new AccesoDatosException("Error al leer el fichero XML: " + e.getMessage(), e);
        }
		
		LOGGER.info("Productos cargados: " + listadoProductos.size() + ". Productos descartados: " + productosDescartados);
		return listadoProductos;
	}
	
	public void escribirProducto(List<Producto> listado, String ruta) throws AccesoDatosException {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            doc.setXmlStandalone(true);
            
            Element raiz = doc.createElement("productos");
            raiz.setAttribute("orden", "precio-des");
            raiz.setAttribute("total", String.valueOf(listado.size()));
            doc.appendChild(raiz);
            
            for(Producto p : listado) {
            	raiz.appendChild(crearProducto(doc, p));
            }
            
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.DOCTYPE_PUBLIC, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            
            transformer.transform(new DOMSource(doc), new StreamResult(ruta));
			
		} catch (ParserConfigurationException e) {
            throw new AccesoDatosException("Error al crear el documento XML: " + e.getMessage());
        } catch (TransformerException e) {
            throw new AccesoDatosException("Error al escribir el fichero XML: " + e.getMessage());
        }
	}
	
	public void escribirProductoPorCategoria(Map<Categoria, List<Producto>> mapa, String ruta) throws AccesoDatosException{
		
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            doc.setXmlStandalone(true);
            
            Element raiz = doc.createElement("catalogo");
            doc.appendChild(raiz);
            
            for (Entry<Categoria, List<Producto>> m : mapa.entrySet()) {
               raiz.appendChild(crearCategoria(doc, m.getKey(), m.getValue())); 
            }
            
            
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.DOCTYPE_PUBLIC, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            
            transformer.transform(new DOMSource(doc), new StreamResult(ruta));
			
		} catch (ParserConfigurationException e) {
            throw new AccesoDatosException("Error al crear el documento XML: " + e.getMessage());
        } catch (TransformerException e) {
            throw new AccesoDatosException("Error al escribir el fichero XML: " + e.getMessage());
        }
	}
	
	private Element crearCategoria(Document doc,Categoria c,  List<Producto> listado) {
		Element categoria = doc.createElement("categoria");
		categoria.setAttribute("nombre", c.name());
		categoria.setAttribute("numProductos", String.valueOf(listado.size()));
		
		for(Producto p: listado) {
			Element producto = doc.createElement("producto");
			producto.setAttribute("codigo", p.getCodigo());
			producto.setTextContent(p.getTitulo());
			
			categoria.appendChild(producto);
		}
		
		return categoria;
	}
	
 	private Producto leerProducto(Element e) throws ErrorValidacion {
		Producto nuevo = new Producto(e.getAttribute("codigo"), 
				e.getAttribute("categoria"), 
				getTexto(e, "titulo"), 
				getTexto(e, "plataforma"),
				getTexto(e, "precio"),
				getTexto(e, "stock"));
		
		return nuevo;
	}
	
	private String getTexto(Element padre, String etiqueta) {
        NodeList nodos = padre.getElementsByTagName(etiqueta);
        if (nodos.getLength() == 0) {
            return null;
        }
        String texto = nodos.item(0).getTextContent().trim();
        return texto.isEmpty() ? null : texto;
    }
	
	private Element crearProducto(Document doc, Producto p) {
		Element producto = doc.createElement("producto");
		producto.setAttribute("codigo", p.getCodigo());
		producto.setAttribute("categoria", String.valueOf(p.getCategoria().name()));
		crearHijo(doc, producto, "titulo", p.getTitulo());
		crearHijo(doc, producto, "precio", String.format(Locale.US, "%.2f", p.getPrecio()));
		
		return producto;
	}
	
	private void crearHijo(Document doc, Element padre, String etiqueta, String valor) {
        Element hijo = doc.createElement(etiqueta);
        hijo.setTextContent(valor != null ? valor : "");
        padre.appendChild(hijo);
    }
}
