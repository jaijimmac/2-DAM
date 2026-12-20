package Apartado2;

import java.util.ArrayList;
import java.util.List;

public class ProcesadorUSuministrosPorPunto {
	public static void main(String[] args) {
		ProcesadorUSuministrosPorPunto p = new ProcesadorUSuministrosPorPunto();
		
		String identificador = args[0];
		int numRecargas = Integer.parseInt(args[1]);
		
		List<Integer> recargas = new ArrayList<Integer>();
		for(int i = 2; i < args.length; i++) {
			recargas.add(Integer.parseInt(args[i]));
		}
		
		p.validarAntes(identificador,numRecargas, recargas);
		
	}
	
	private void validarAntes(String identificador, int numValido, List<Integer> recargas) {
		if(numValido != recargas.size()) {
			System.err.println("Para el punto: " + identificador + " el nº de lecturas recibidas no se corresponde conm el total.");
			System.exit(2);
		} 	
		calcularkWh(identificador, recargas);
	}
	
	private void calcularkWh(String identificador, List<Integer> recargas) {
		int total = 0;
		for(int carga: recargas) {
			total += carga;
		}
		double importe = total * 0.30;
		
		System.out.println(identificador + ";" + total + ";" + importe);
	}
}
