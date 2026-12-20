package simulacionRepaso;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GeneradorHacienda {
	
	private static final String rutaFicheros = "src/main/resources";
	
	 public static void main(String[] args) {
		 GeneradorHacienda GA = new GeneradorHacienda();
		 
		 //System.out.println("Introduce la ruta del archivo: \n");
		 //Scanner teclado = new Scanner(System.in);
		 //String RUTA = teclado.nextLine();
		 
		 GA.escribirNSS(rutaFicheros);

	}
	 
	 
	 private void escribirNSS(String ruta) {
		 Scanner sc = null;
		 List<String> nss = new ArrayList<String>();
		 int numLineas = 0;
		 try {
			FileReader fr = new FileReader(ruta + "/datos.txt");
			sc = new Scanner(fr);
			while(sc.hasNext()) {
				String[] lineasPartidas = sc.nextLine().split(",");
				numLineas++;
				if(lineasPartidas[0].startsWith("AN") && lineasPartidas[0].length() == 12) {
					nss.add(lineasPartidas[0] + "," + lineasPartidas[1]);
				}
			}
		 } catch (Exception e) {
			System.err.println("Error: El proceso ha fallado. Motivo: " +  e.getMessage());
		 } finally {
			sc.close();
		 }	
		 
		 escribirFicheroNss(nss, ruta, "NSSs.txt", numLineas);
	 }

	 private void escribirFicheroNss(List<String> nss, String ruta, String nombreFichero, int numLineas) {
		 PrintWriter out = null;
		 File file = new File(ruta, nombreFichero);
		 try {

            FileWriter ficheroEscritura = new FileWriter(file, StandardCharsets.UTF_8);
            out = new PrintWriter(ficheroEscritura);
            for(String n: nss) {
            	out.println(n);
            	System.out.println(n);
            };
            
            System.out.println(numLineas);
         } catch (Exception e) {

             throw new RuntimeException(e);
         } finally {

             if (out != null)
                 out.close();
         }
	 }

}
