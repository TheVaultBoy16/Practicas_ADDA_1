package tests;

import java.util.List;
import java.util.function.Function;

import org.apache.commons.math3.fitting.WeightedObservedPoint;


import ejercicios.Ejercicio1;
import us.lsi.common.Pair;
import us.lsi.curvefitting.DataFile;
import us.lsi.curvefitting.Fit;
import us.lsi.curvefitting.GenData;
import us.lsi.curvefitting.PowerLog;
import us.lsi.graphics.MatPlotLib;

public class Test_Ejercicio1 {
	
	// Datos para los ejercicios con Double
	
	private static Integer nMin = 0; 
	private static Integer nMax = 50000; 
	private static Integer nIncr = 10000; 
	private static Integer nIter = 500; 
	private static Integer nIterWarmup = 1500;
	
	
	// Datos para los ejercicios con BigInteger
	
	private static Integer nMin2 = 0; 
	private static Integer nMax2 = 2500; 
	private static Integer nIncr2 = 100; 
	private static Integer nIter2 = 50; 
	private static Integer nIterWarmup2 = 1500;
	

	


	
	public static void genDataRecD() {
		String file = "ficheros_generados/ej1_r.txt";
		Function<Integer,Long> f1 = GenData.time(t -> Ejercicio1.Ejercicio1R(t));
		GenData.tiemposEjecucionAritmetica(f1,file,nMin,nMax,nIncr,nIter,nIterWarmup);
	}
	
	
	public static void genDataItD() {
		String file = "ficheros_generados/ej1_it.txt";
		Function<Integer,Long> f1 = GenData.time(t ->  Ejercicio1.Ejercicio1It(t));
		GenData.tiemposEjecucionAritmetica(f1,file,nMin,nMax,nIncr,nIter,nIterWarmup);
	}
	
	
	public static void genDataRecB() {
		String file = "ficheros_generados/ej1_r_b.txt";
		Function<Integer,Long> f1 = GenData.time(t -> Ejercicio1.Ejercicio1RB(t));
		GenData.tiemposEjecucionAritmetica(f1,file,nMin2,nMax2,nIncr2,nIter2,nIterWarmup2);
	}
	
	
	public static void genDataItB() {
		String file = "ficheros_generados/ej1_it_b.txt";
		Function<Integer,Long> f1 = GenData.time(t ->  Ejercicio1.Ejercicio1ItB(t));
		GenData.tiemposEjecucionAritmetica(f1,file,nMin2,nMax2,nIncr2,nIter2,nIterWarmup2);
	}
	
	
	
	public static void showRecD() {
		String file = "ficheros_generados/ej1_r.txt";
		List<WeightedObservedPoint> data = DataFile.points(file);
		Fit pl = PowerLog.of(List.of(Pair.of(1, 1.),Pair.of(2, 0.),Pair.of(3, 0.)));
		pl.fit(data);
		System.out.println(pl.getExpression());
		System.out.println(pl.getEvaluation().getRMS());
		MatPlotLib.show(file, pl.getFunction(), pl.getExpression());
	}
	
	public static void showItD() {
		String file = "ficheros_generados/ej1_it.txt";
		List<WeightedObservedPoint> data = DataFile.points(file);
		Fit pl = PowerLog.of(List.of(Pair.of(1, 1.),Pair.of(2, 0.),Pair.of(3, 0.)));
		pl.fit(data);
		System.out.println(pl.getExpression());
		System.out.println(pl.getEvaluation().getRMS());
		MatPlotLib.show(file, pl.getFunction(), pl.getExpression());
	}
	
	public static void showRecB() {
		String file = "ficheros_generados/ej1_r_b.txt";
		List<WeightedObservedPoint> data = DataFile.points(file);
		Fit pl = PowerLog.of(List.of(Pair.of(1, 2.),Pair.of(2, 0.),Pair.of(3, 0.)));
		pl.fit(data);
		System.out.println(pl.getExpression());
		System.out.println(pl.getEvaluation().getRMS());
		MatPlotLib.show(file, pl.getFunction(), pl.getExpression());
	}
	
	public static void showItB() {
		String file = "ficheros_generados/ej1_it_b.txt";
		List<WeightedObservedPoint> data = DataFile.points(file);
		Fit pl = PowerLog.of(List.of(Pair.of(1, 2.),Pair.of(2, 0.),Pair.of(3, 0.)));
		pl.fit(data);
		System.out.println(pl.getExpression());
		System.out.println(pl.getEvaluation().getRMS());
		MatPlotLib.show(file, pl.getFunction(), pl.getExpression());
	}
	
	
	
	public static void showCombined() {
		MatPlotLib.showCombined("Tiempos",
				List.of("ficheros_generados/ej1_r.txt","ficheros_generados/ej1_it.txt","ficheros_generados/ej1_r_b.txt","ficheros_generados/ej1_it_b.txt"), 
				List.of("Recursiva-Double","Iterativa-Double","Recursiva-BigInteger","Iterativa-BigInteger"));
	}
	
	public static void showCombined2() {
		MatPlotLib.showCombined("Tiempos",
				List.of("ficheros_generados/ej1_r.txt","ficheros_generados/ej1_it.txt"), 
				List.of("Recursiva-Double","Iterativa-Double"));
	}
	
	public static void showCombined3() {
		MatPlotLib.showCombined("Tiempos",
				List.of("ficheros_generados/ej1_r.txt","ficheros_generados/ej1_r_b.txt"), 
				List.of("Recursiva-Double","Recursiva-BigInteger"));
	}
	
	public static void showCombined4() {
		MatPlotLib.showCombined("Tiempos",
				List.of("ficheros_generados/ej1_it.txt","ficheros_generados/ej1_it_b.txt"), 
				List.of("Iterativa-Double","Iterativa-BigInteger"));
	}
	

	public static void main(String[] args) {
		genDataRecD();
		genDataItD();
		genDataRecB();
		genDataItB();
		
		showRecD();
		showItD();
		showRecB();
		showItB();

		
		showCombined();
		showCombined2();
		showCombined3();
		showCombined4();
	}

}
