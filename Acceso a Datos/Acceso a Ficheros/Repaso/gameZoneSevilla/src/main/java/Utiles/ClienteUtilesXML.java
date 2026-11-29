package Utiles;

import java.io.File;
import java.io.IOException;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import Entity.Cliente;
import Exception.ErrorValidacion;
import Exception.AccesoDatosException; 

public class ClienteUtilesXML {

	private static final Logger LOGGER = LogManager.getLogger(ClienteUtilesXML.class);
	
	public List<Cliente> leerFicheroClientes(File fichero) throws AccesoDatosException{
		List<Cliente> listadoClientes = new ArrayList<Cliente>();
		int clientesDescartados = 0;
		
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(fichero);
            doc.getDocumentElement().normalize();
           
            
            NodeList clientes = doc.getElementsByTagName("cliente");
            Set<String> idsLeidos = new HashSet<>();
            
            for(int i = 0; i < clientes.getLength(); i++) {
            	Element elementoCliente = (Element) clientes.item(i); 
            	String idTexto = elementoCliente.getAttribute("id");
            	
            	try {
            		Cliente cliente = leerCliente(elementoCliente);
            		if (!idsLeidos.add(cliente.getId())) {
                        throw new ErrorValidacion("el id " + cliente.getId() + " está repetido.");
            		}
            		
            		listadoClientes.add(cliente);
            	
            	} catch (ErrorValidacion | NumberFormatException | DateTimeParseException  e) {
            		clientesDescartados++;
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
		
		LOGGER.info("Clientes cargados: " + listadoClientes.size() + ". Clientes descartados: " + clientesDescartados);
		return listadoClientes;
	}
	
	private Cliente leerCliente(Element e) throws ErrorValidacion {
		Cliente nuevo = new Cliente(e.getAttribute("id"), 
				getTexto(e, "nombre"), 
				getTexto(e, "email"), 
				getTexto(e, "ciudad"),
				e.getAttribute("vip"));
		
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
}
