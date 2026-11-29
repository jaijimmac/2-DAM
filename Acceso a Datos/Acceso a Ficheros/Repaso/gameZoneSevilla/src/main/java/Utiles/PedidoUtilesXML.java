package Utiles;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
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

import Entity.LineaPedido;
import Entity.Pedido;
import Entity.Enums.EstadoPedido;
import Exception.AccesoDatosException;
import Exception.ErrorValidacion;

public class PedidoUtilesXML {

	private static final Logger LOGGER = LogManager.getLogger(PedidoUtilesXML.class);
	
	public List<Pedido> leerFicheropedidos(File fichero) throws AccesoDatosException{
		List<Pedido> listadoPedidos = new ArrayList<Pedido>();
		int pedidosDescartados = 0;
		
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(fichero);
            doc.getDocumentElement().normalize();
            
            NodeList pedidos = doc.getElementsByTagName("pedido");
            Set<String> idsLeidos = new HashSet<>();
            
            for(int i = 0; i<pedidos.getLength(); i++) {
            	Element elementoPedido = (Element) pedidos.item(i);
            	
            	try {
            		Pedido pedido = leerPedido(elementoPedido);
            		if (!idsLeidos.add(pedido.getId())) {
                        throw new ErrorValidacion("El id " + pedido.getId() + " está repetido.");
            		}

            		listadoPedidos.add(pedido);
                } catch (ErrorValidacion e) {
                	pedidosDescartados++;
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
		
		LOGGER.info("Pedidos cargados: " + listadoPedidos.size() + ". Pedidos descartados: " + pedidosDescartados);
		return listadoPedidos;
	}
	
	public void escribirPedidos(List<Pedido> listadoPedidos, String ruta, EstadoPedido estado, LocalDate desde, LocalDate hasta) throws AccesoDatosException {
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();
            doc.setXmlStandalone(true);
            
            Element raiz = doc.createElement("pedidos");
            raiz.setAttribute("estado", String.valueOf(estado));
            raiz.setAttribute("desde", String.valueOf(desde));
            raiz.setAttribute("hasta", String.valueOf(hasta));
            raiz.setAttribute("total", String.valueOf(listadoPedidos.size()));
            
            doc.appendChild(raiz);
            for(Pedido p : listadoPedidos) {
            	raiz.appendChild(crearPedido(doc, p));
            }
            
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.DOCTYPE_PUBLIC, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
            
            transformer.transform(new DOMSource(doc), new StreamResult(ruta));
            
		}  catch (ParserConfigurationException e) {
            throw new AccesoDatosException("Error al crear el documento XML: " + e.getMessage());
        } catch (TransformerException e) {
            throw new AccesoDatosException("Error al escribir el fichero XML: " + e.getMessage());
        }
	}
	
	private LineaPedido leerLinea(Element elementoLinea, String idPedido) throws ErrorValidacion {
		LineaPedido nueva = new LineaPedido(idPedido, 
				elementoLinea.getAttribute("producto"), 
				elementoLinea.getAttribute("cantidad"));
		
		return nueva;
	}
	
	private Pedido leerPedido(Element elementoPedido) throws ErrorValidacion {
		List<LineaPedido> lineaPedidos = new ArrayList<LineaPedido>();
		NodeList lineas = elementoPedido.getElementsByTagName("linea");
		 
		for(int i = 0; i<lineas.getLength(); i++) {
			LineaPedido nueva = leerLinea((Element) lineas.item(i), elementoPedido.getAttribute("id"));
			lineaPedidos.add(nueva);
		}
		
		Pedido nuevo = new Pedido(elementoPedido.getAttribute("id"),
				elementoPedido.getAttribute("cliente"), 
				elementoPedido.getAttribute("fecha"), 
				elementoPedido.getAttribute("estado"), 
				lineaPedidos);
		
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
	
	private void crearHijo(Document doc, Element padre, String etiqueta, String valor) {
        Element hijo = doc.createElement(etiqueta);
        hijo.setTextContent(valor != null ? valor : "");
        padre.appendChild(hijo);
    }

	private Element crearPedido(Document doc, Pedido p) {
		Element pedido = doc.createElement("pedido");
		pedido.setAttribute("id", p.getId());
		pedido.setAttribute("cliente", p.getIdCliente());
		pedido.setAttribute("fecha", String.valueOf(p.getFecha()));
		
		for(LineaPedido li: p.getLineas()){
			Element lineaPedido = doc.createElement("linea");
			lineaPedido.setAttribute("producto", li.getCodigoProducto());
			lineaPedido.setAttribute("cantidad", String.valueOf(li.getCantidad()));
			
			pedido.appendChild(lineaPedido);
		};
		
		return pedido;
	}
}
