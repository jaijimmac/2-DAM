package examenProcesos;

import java.util.ArrayList;
import java.util.List;

public class ProcesadorUSuministrosPorPunto {
	public static void main(String[] args) {
		ProcesadorUSuministrosPorPunto p = new ProcesadorUSuministrosPorPunto();
		
		String identificador = args[0];
		List<Integer> recargas = new ArrayList<Integer>();
		for(int i = 1; i < args.length; i++) {
			recargas.add(Integer.parseInt(args[i]));
		}
		
		p.calcularkWh(identificador, recargas);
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
