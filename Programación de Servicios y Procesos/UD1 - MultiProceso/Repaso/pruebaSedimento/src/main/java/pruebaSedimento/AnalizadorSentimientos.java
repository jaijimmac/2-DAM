package pruebaSedimento;

import java.util.List;
import java.util.Arrays;

public class AnalizadorSentimientos {
	public static void main(String[] args) {
		AnalizadorSentimientos as = new AnalizadorSentimientos();
		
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

		 
		 String linea = args[0];
		 as.analizar(listaPositivas, listaNegativas, linea);
	}
	
	private void analizar( List<String> positivas, List<String> negativas,String linea) {
		boolean pos = false;
		boolean neg = false;
		boolean neutral = false;
		
		int nPositivas = 0;
		int nNegativas = 0;
		String[] palabras = linea.split(" ");
		
		for(int i = 0; i < palabras.length; i++) {
			if(positivas.contains(palabras[i])) {
				nPositivas++;
			}
			
			if(negativas.contains(palabras[i])) {
				nNegativas++;
			}
		}
		
		if(nPositivas > nNegativas) {
			pos = true;
		} else if(nPositivas < nNegativas) {
			neg = true;
		} else {
			neutral = true;
		}

		System.out.println(pos + "," + neg + "," + neutral);
		
	}
}
