package examenSentimiento;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestionaAnalisis {
	
	private final static String directorioGenerarClasses = "target\\classes";
    private final static String rutaSourceJava = "src\\main\\java\\examenSentimiento\\AnalizadorSentimientos.java";
    private final static String rutaClase = "examenSentimiento.AnalizadorSentimientos";
    private static final String rutaFichero = "src/main/resources";
	
	public static void main(String[] args) {
		GestionaAnalisis g = new GestionaAnalisis();
		
		if (g.lanzarCompilador() != 0) {
			System.err.println("No se ha podido compilar AnalizadorSentimientos");
			return;
		}
		
		List<String> lineas = g.leerArchivo(rutaFichero + "/opinionesError.txt");
		g.ejecuta(rutaClase, lineas);
		
	}
	
	
	private List<String> leerArchivo(String ruta){
		List<String> lineas = new ArrayList<String>();
		try (Scanner sc = new Scanner(new File(ruta), "UTF-8")) {
			while (sc.hasNextLine()) {
				lineas.add(sc.nextLine());
			}
		} catch (IOException e) {
			System.err.println("Error al leer el documento. Motivo: " + e.getMessage());
		}
		
		return lineas;
	}

	private int ejecuta(String clase, List<String> lineas) {
		int resultado = 0;
		 String claseCompleta = clase;
		 List<ProcessBuilder> listaPb = new ArrayList<ProcessBuilder>();
	     List<Process> listaProcesos = new ArrayList<Process>();
	     List<String> lineasSalida = new ArrayList<String>();
	     List<String> lineasErrores = new ArrayList<String>();
	     
	     try {
	    	 long inicio = System.currentTimeMillis();
	    	    for (String linea : lineas) {
	    	        String[] comando = {"java", "-cp", directorioGenerarClasses, claseCompleta, linea};
	    	        ProcessBuilder pb = new ProcessBuilder(comando);
	    	        listaPb.add(pb);
	    	    }
	    	    List<ProcessHandle> handles = new ArrayList<>();
	    	    for (ProcessBuilder pb : listaPb) {
	    	        Process process = pb.start();
	    	        listaProcesos.add(process);
	    	        handles.add(process.toHandle());
	    	    }
	    	    boolean hayVivos = true;
	    	    while (hayVivos) {
	    	        hayVivos = false;
	    	        for (ProcessHandle handle : handles) {
	    	            if (handle.isAlive()) {
	    	                //System.out.println("PID " + handle.pid() + " sigue en ejecución");
	    	                hayVivos = true;
	    	            } else {
	    	                //System.out.println("PID " + handle.pid() + " ha terminado");
	    	            }
	    	        }
	    	        
	    	        if (hayVivos) {
	    	            Thread.sleep(500);
	    	        }
	    	    }
	    	    
	    	    int numeroPositivas = 0;
	    	    int numeroNegativas = 0;
	    	    int numeroNeutrales = 0;
				int numeroErrores = 0;

	    	    for (int i = 0; i < listaProcesos.size(); i++) {
	    	    	Process process = listaProcesos.get(i);
					int numeroLinea = i + 1;
					
	    	    	BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
	    	    	
	    	    	StringBuilder errores = new StringBuilder();
	                BufferedReader brErr = new BufferedReader(new InputStreamReader(process.getErrorStream()));
	    	        int exit = process.waitFor();
	                String lineaError;

	    	        //System.out.println("PID " + process.pid() + " código de salida: " + exit);
	                 while ((lineaError = brErr.readLine()) != null) {
	                     errores.append(lineaError).append(System.lineSeparator());
	                     lineasErrores.add(lineaError);
	                 }
	                 
	                 if (exit != 0) {
	 					resultado = -1;
	 					numeroErrores++;
	 					System.err.println("Error en el proceso " + process.pid() + ". Codigo de salida: " + exit);
	 					System.err.println("Ha fallado la linea " + numeroLinea + ": " + lineaError);
	 					continue;
	 				}
	    	        
	                 String linea;
	                 while ((linea = br.readLine()) != null) {
	                     lineasSalida.add(linea);
	                     
	                     switch (linea) {
							case "POSITIVO":
								numeroPositivas++;
								break;
								
							case "NEGATIVO":
								numeroNegativas++;
								break;
							case "NEUTRAL":
								numeroNeutrales++;
								break;
								
							default:
								break;
							}
	                 }
	    	    }
	    	    
	    	    long fin = System.currentTimeMillis();
	    	    
				imprimirResumen(numeroPositivas, numeroNegativas, numeroNeutrales, numeroErrores, fin - inicio);


	     	} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				System.err.println("Ejecucion interrumpida");
				resultado = -1;
			} catch (IOException e) {
				System.err.println("Error al lanzar los procesos hijos: " + e.getMessage());
				resultado = -1;
			}
		
		return resultado;
	}
	
	private void imprimirResumen(int positivas, int negativas, int neutrales, int errores, long tiempoTotal) {
		System.out.println("Se han analizado correctamente " + (positivas + negativas + neutrales) + " frases:");
		System.out.println("Positivas: " + positivas + " opiniones");
		System.out.println("Negativas: " + negativas + " opiniones");
		System.out.println("Neutrales: " + neutrales + " opiniones");
		System.out.println("Lineas con error: " + errores);
		System.out.println("Tiempo total: " + tiempoTotal + " ms");
	}
	
 	private int lanzarCompilador() {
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
}
