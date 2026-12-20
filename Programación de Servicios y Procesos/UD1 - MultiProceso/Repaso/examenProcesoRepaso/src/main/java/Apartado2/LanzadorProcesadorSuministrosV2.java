package Apartado2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class LanzadorProcesadorSuministrosV2 {
	
	private final static String directorioGenerarClasses = "target\\classes";
    private final static String rutaSourceJava = "src\\main\\java\\Apartado2\\ProcesadorUSuministrosPorPunto.java";
    private final static String rutaClase = "Apartado2.ProcesadorUSuministrosPorPunto";
    private static final String rutaFichero = "src/main/resources";
	
	public static void main(String[] args) {
		LanzadorProcesadorSuministrosV2 lz = new LanzadorProcesadorSuministrosV2();
		lz.lanzarCompilador();
		List<String> lineas =  lz.leerDocumento(rutaFichero);
		lz.ejecuta(rutaClase, lineas);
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
			FileReader fr = new FileReader(ruta + "/recargas_v2.txt");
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
        
        List<ProcessBuilder> listaPb = new ArrayList<ProcessBuilder>();
        List<Process> listaProcesos = new ArrayList<Process>();
        List<String> lineasSalida = new ArrayList<String>();
        List<String> lineasErrores = new ArrayList<String>();
        
        try {
        	for(String linea: lineas) {
        		
        		String[] lineaPartida = linea.split(";");
        		String[] comando = {"java", "-cp", directorioGenerarClasses, claseCompleta};
        		List<String> listaPrueba = new ArrayList<String>(Arrays.asList(comando));
        		
        		for(int i = 0; i < lineaPartida.length; i++) {
        			listaPrueba.add(lineaPartida[i]);		
        		}
        	    
        		// SE PUEDE CREAR ESTA TABLA ASÍ. O TAMBIÉN SE PUEDE METER UNA LISTA. //
        		String[] comandoBueno = listaPrueba.toArray(new String[0]);
        		
                ProcessBuilder pb = new ProcessBuilder(comandoBueno);
                listaPb.add(pb);
        	}
                
            for (ProcessBuilder p : listaPb) {
               listaProcesos.add(p.start());
            }    
       
            for (Process process : listaProcesos) {
            	 BufferedReader br = new BufferedReader(new InputStreamReader(process.getInputStream()));
            	 String linea;
                 while ((linea = br.readLine()) != null) {
                     lineasSalida.add(linea);
                 }
                 
                 StringBuilder errores = new StringBuilder();
                 BufferedReader brErr = new BufferedReader(new InputStreamReader(process.getErrorStream()));
                 while ((linea = brErr.readLine()) != null) {
                     errores.append(linea).append(System.lineSeparator());
                     lineasErrores.add(linea);
                 }
                 
                 int exit = process.waitFor();
                 if (exit != 0) {
                	 //throw new RuntimeException("El proceso hijo terminó con código " + exit + System.lineSeparator() + errores);
                 }
                 
                 
            }
        } catch (Exception e) {
            System.out.println("Error al lanzar los procesos hijos: " + e.getMessage());
            resultado = -1;
        }
        
        double total = 0;
        
        System.out.println("--- Resumen de Facturación ---");
        for (String l : lineasSalida) {
        	String[] partes = l.split(";");
        	total += Double.parseDouble(partes[2]);
            System.out.println(l);
        }
        
        System.out.println("\nTOTAL facturado: " + total);
        
        System.out.println("\n--- Puntos de recarga con errores: " + lineasErrores.size() + " ---");
        lineasErrores.forEach(System.out::println);
        return resultado;
	}
}
