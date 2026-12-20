package simulacionRepaso;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.xml.parsers.ParserConfigurationException;

public class Padre {

	private final static String directorioGenerarClasses = "target\\classes";
    private final static String rutaSourceJava = "src\\main\\java\\simulacionRepaso\\GeneradorHacienda.java";
    private final static String rutaClase = "simulacionRepaso.GeneradorHacienda";
    private static final String rutaFichero = "src/main/resources";
	
	public static void main(String[] args) {
		Padre p = new Padre();
		
		p.lanzarCompilador();
		try {
			p.ejecuta(rutaClase, rutaFichero);
			
		} catch (Exception e) {
           System.out.println("ERROR propagado desde un proceso hijo:");
           System.out.println(e.getMessage());
        }
	}
	
	
	public int lanzarCompilador() {
        ProcessBuilder pb;
        int exit = 0;

        try {
            String[] command = {"javac", "-d", directorioGenerarClasses, rutaSourceJava};
            pb = new ProcessBuilder(command);
            pb.inheritIO();
            Process process = pb.start();
            exit = process.waitFor();

        } catch (Exception e) {
            System.out.println("Error al ejecutar el programa: " + e.getMessage());
        }

        return exit;
    }
	
	public int ejecuta(String clase, String ruta) {
        int resultado = 0;
        String claseCompleta = clase;

        List<ProcessBuilder> listaPb = new ArrayList<ProcessBuilder>();
        List<Process> listaProcesos = new ArrayList<Process>();
        
        try {
        	String[] comando = {"java", "-cp", directorioGenerarClasses, claseCompleta, ruta};
            ProcessBuilder pb = new ProcessBuilder(comando);
            listaPb.add(pb);
                
            for (ProcessBuilder p : listaPb) {
               listaProcesos.add(p.start());
            }    
       
            for (Process process : listaProcesos) {
            	 List<String> lineasSalida = new ArrayList<String>();
            	 BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
            	 String linea;
                 while ((linea = br.readLine()) != null) {
                     lineasSalida.add(linea);
                 }
                 
                 StringBuilder errores = new StringBuilder();
                 BufferedReader brErr = new BufferedReader(new InputStreamReader(process.getErrorStream()));
                 while ((linea = brErr.readLine()) != null) {
                     errores.append(linea).append(System.lineSeparator());
                 }
                 
                 int exit = process.waitFor();
                 if (exit != 0) {
                     throw new RuntimeException("El proceso hijo terminó con código " + exit + System.lineSeparator() + errores);
                 }
                 
                 int error = 0;
                 int numTotal = 0;
                 for (String l : lineasSalida) {
                	 String[] partes = l.split(",");
                     try {
                         numTotal = Integer.parseInt(partes[0]);
                     } catch (Exception e){
                    	 error++;
                     }
                 }
                 
                 System.out.println(error + " de " + numTotal + " están identificados por NSS");
                 System.out.println("El " + (error * 100.0 / numTotal) + "% de " + numTotal + " están identificados por NSS");
            }
            
        } catch (Exception e) {
            System.out.println("Error al lanzar los procesos hijos: " + e.getMessage());
            resultado = -1;
        }

        return resultado;
    }
}
