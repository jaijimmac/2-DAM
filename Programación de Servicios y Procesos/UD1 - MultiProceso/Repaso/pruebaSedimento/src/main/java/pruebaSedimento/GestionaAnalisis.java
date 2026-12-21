package pruebaSedimento;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import java.lang.ProcessHandle.Info;;

public class GestionaAnalisis {
	
	private final static String directorioGenerarClasses = "target\\classes";
    private final static String rutaSourceJava = "src\\main\\java\\pruebaSedimento\\AnalizadorSentimientos.java";
    private final static String rutaClase = "pruebaSedimento.AnalizadorSentimientos";
    private static final String rutaFichero = "src/main/resources";
	
	 public static void main(String[] args) { 
		 
		 GestionaAnalisis ga = new GestionaAnalisis();
		 
		 ga.lanzarCompilador();
		 List<String> lineas =  ga.leerDocumento(rutaFichero);
		 ga.ejecuta(rutaClase, lineas);
	 }
	 
	 public int lanzarCompilador() {
	        ProcessBuilder pb;
	        int exit = 0;
	        try {
	            String[] command = {"javac", "-d", directorioGenerarClasses, rutaSourceJava};
	            pb = new ProcessBuilder(command);
	            Process process = pb.start();
	            exit = process.waitFor();

	        } catch (Exception e) {
	            System.out.println("Error al ejecutar el programa: " + e.getMessage());
	        }

	        return exit;
	    }

	 public List<String> leerDocumento(String ruta) {
			List<String> lineas = new ArrayList<String>();
			Scanner sc = null;
			try {
				FileReader fr = new FileReader(ruta + "/opiniones.txt");
				sc = new Scanner(fr);
				while(sc.hasNext()) {
					lineas.add(sc.nextLine());
				}
			 } catch (Exception e) {
				System.err.println("Erorr al leer el documento. Motivo: " +  e.getMessage());
			 } finally {
				sc.close();
			 }
			
			return lineas;
		}

	 public int ejecuta(String clase, List<String> lineas) {
		 int resultado = 0;
	     String claseCompleta = clase;
	     
	     long inicio = System.currentTimeMillis();
	        
	     List<ProcessBuilder> listaPb = new ArrayList<ProcessBuilder>();
	     List<Process> listaProcesos = new ArrayList<Process>();
	     
	     int positivas = 0;
	     int negativas = 0;
	     int neutral = 0; 
	     
	     try {
	    	for(String linea: lineas) {
	    		String[] comando = {"java", "-cp", directorioGenerarClasses, claseCompleta, linea};
	    		ProcessBuilder pb = new ProcessBuilder(comando);
		        listaPb.add(pb);
	    	} 
	
	    	for (ProcessBuilder p : listaPb) {
	           listaProcesos.add(p.start());
	        } 	
	                
	    	for (Process process : listaProcesos) {
	    		BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
           	 
           	 	String linea;
                while ((linea = br.readLine()) != null) {
                    String[] lineaPartida = linea.split(",");
                    if(Boolean.parseBoolean(lineaPartida[0])) {
                		positivas++;
                	} else if(Boolean.parseBoolean(lineaPartida[1])) {
                		negativas++;
                	} else {
                		neutral++;
                	}
                }
                
                int exit = process.waitFor();
                if (exit != 0) {
                    throw new RuntimeException("El proceso hijo terminó con código " + exit + System.lineSeparator());
                } 
            }      
	    		long fin = System.currentTimeMillis();
	    		imprimirResumen(lineas.size(), positivas, negativas, neutral, (fin-inicio));
	            
	        } catch (Exception e) {
	            System.out.println("Error al lanzar los procesos hijos: " + e.getMessage());
	            resultado = -1;
	        }
	    
	     
	     return resultado;
	 } 
	 
	 
	 private void imprimirResumen(int frases, int positivas, int negativas, int neutrales, long tiempo) {
	    System.out.println("Se han analizado " + frases + ": Positivas: " + positivas + " Negativas: " + negativas + " Neutrales: " + neutrales);
	    System.out.println("Tiempo total: " + tiempo + " ms.");
	 }
}
