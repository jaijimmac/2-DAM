package examenSentimiento;

import java.util.Arrays;
import java.util.List;

public class AnalizadorSentimientos {
	public static void main(String[] args) {
		AnalizadorSentimientos an = new AnalizadorSentimientos();
		
		String[] positivas = { 
				 "excelente", "contento", "contenta", "encanta", "encantado", "encantada",
				 "recomiendo", "rapido", "amable", "fantastica", "fantastico",
				 "satisfecho", "satisfecha", "perfectamente", "genial", "estupendo",
				 "estupenda", "bueno", "buena", "maravilloso", "maravillosa",
				 "comodo", "comoda", "util", "eficaz", "impecable", "agradable",
				 "feliz", "encantador", "encantadora", "increible", "facil", "ideal"
				 };
		String[] negativas = {
				 "horrible", "problema", "lenta", "lento", "decepcion", "abusivo",
				 "malo", "mala", "roto", "rota", "defectuoso", "defectuosa",
				 "pesimo", "pesima", "terrible", "desastre", "fatal", "caro",
				 "incomodo", "incomoda", "inutil", "estafa", "queja", "molesto"
				 };
	
		List<String> listaPositivas = Arrays.asList(positivas);
		List<String> listaNegativas = Arrays.asList(negativas);
		
		String texto = args[0];
		
		an.analizar(texto, listaPositivas, listaNegativas);
	}
	
	private void analizar(String texto, List<String> palabrasPositivas, List<String> palabrasNegativas) {
	    int numeroPositivas = 0;
	    int numeroNegativas = 0;
	    
	    if(texto == null || texto.isBlank()) {
	    	System.err.println("La linea de texto no puede ser null o estar vacía");
	    	System.exit(2);
	    }

	    String[] palabrasSeparadas = texto.split(" ");

	    for (String palabra : palabrasSeparadas) {
	        if (palabrasPositivas.contains(palabra)) {
	            numeroPositivas++;
	        }
	        
	        if (palabrasNegativas.contains(palabra)) {
	            numeroNegativas++;
	        }
	    }

	    String resultado;

	    if (numeroPositivas > numeroNegativas) {
	        resultado = "POSITIVO";
	    } else if (numeroNegativas > numeroPositivas) {
	        resultado = "NEGATIVO";
	    } else {
	        resultado = "NEUTRAL";
	    }

	    System.out.println(resultado);
	}
}
