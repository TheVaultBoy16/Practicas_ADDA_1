package tests;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Function;

import org.apache.commons.math3.fitting.WeightedObservedPoint;

import ejercicios.Ejercicio2;
import us.lsi.common.Pair;
import us.lsi.curvefitting.DataFile;
import us.lsi.curvefitting.Fit;
import us.lsi.curvefitting.GenData;
import us.lsi.curvefitting.PowerLog;
import us.lsi.graphics.MatPlotLib;

public class Test_Ejercicio2 {


	private static Random rr = new Random(System.nanoTime());
	private static List<Integer> list = List.of();
	private static List<String> ficheros = new ArrayList<String>();
	private static List<Fit> curvas = new ArrayList<Fit>();
	


	public static void generaListaEnteros(Integer t, Boolean ord) {
		List <Integer> ls = new ArrayList<Integer>();
		for (int i=0;i<t;i++) {
			ls.add(rr.nextInt(t*1000));
		}
		if (ord)
			ls.sort(Comparator.naturalOrder());
		list = ls;
	}
	
	private static Integer e;
	
	private static Consumer<Integer> pre_noord = t -> {
		e = rr.nextInt(t*1000);
		if (t != list.size())
			generaListaEnteros(t,false);
	};



	
	public static void genDatos() {
		String file = "ficheros_generados/mergeSort_umbral1.txt";
		ficheros.add(file);
		Function<Integer,Long> f1 = GenData.time(pre_noord,t ->Ejercicio2.mergeSort(list, 1));
		GenData.tiemposEjecucionAritmetica(f1,file,10,10000,500,100,1000);
		file = "ficheros_generados/mergeSort_umbral4.txt";
		ficheros.add(file);
		f1 = GenData.time(pre_noord,t ->Ejercicio2.mergeSort(list, 4));
		GenData.tiemposEjecucionAritmetica(f1,file,10,10000,500,100,1000);
		file = "ficheros_generados/mergeSort_umbral16.txt";
		ficheros.add(file);
		f1 = GenData.time(pre_noord,t ->Ejercicio2.mergeSort(list, 16));
		GenData.tiemposEjecucionAritmetica(f1,file,10,10000,500,100,1000);
		file = "ficheros_generados/mergeSort_umbral64.txt";
		ficheros.add(file);
		f1 = GenData.time(pre_noord,t ->Ejercicio2.mergeSort(list, 64));
		GenData.tiemposEjecucionAritmetica(f1,file,10,10000,500,100,1000);
		file = "ficheros_generados/mergeSort_umbral256.txt";
		ficheros.add(file);
		f1 = GenData.time(pre_noord,t ->Ejercicio2.mergeSort(list, 256));
		GenData.tiemposEjecucionAritmetica(f1,file,10,10000,500,100,1000);
	}

	
	public static Fit show(String file, String busqueda, List<Pair<Integer,Double>> lp) {
		List<WeightedObservedPoint> data = DataFile.points(file);
		Fit pl = PowerLog.of(lp);
		pl.fit(data);
		System.out.println(pl.getExpression());
		System.out.println(pl.getEvaluation().getRMS());
		MatPlotLib.show(file, pl.getFunction(), busqueda+ " = " + pl.getExpression());
		return pl;
	}
	
	public static void show() {
		curvas.add(show(ficheros.get(0),"Umbral 1",List.of(Pair.of(1, 1.),Pair.of(3, 0.))));
		curvas.add(show(ficheros.get(1),"Umbral 4",List.of(Pair.of(1, 1.),Pair.of(3, 0.))));
		curvas.add(show(ficheros.get(2),"Umbral 16",List.of(Pair.of(1, 1.),Pair.of(3, 0.))));
		curvas.add(show(ficheros.get(3),"Umbral 64",List.of(Pair.of(1, 1.),Pair.of(3, 0.))));
		curvas.add(show(ficheros.get(4),"Umbral 256",List.of(Pair.of(1, 1.),Pair.of(3, 0.))));
	}
	
	public static void combined(List<Fit> pls) {
		MatPlotLib.showCombined("Tiempos",
				ficheros,				
				pls.stream().map(pl->pl.getFunction()).toList(),
				List.of("Umbral 1","Umbral 4","Umbral 16","Umbral 64","Umbral 256"));
	}

	
	public static void combined() {
		MatPlotLib.showCombined("Tiempos",
				ficheros, 
				List.of("Umbral 1","Umbral 4","Umbral 16","Umbral 64","Umbral 256"));
	}
	

	public static void main(String[] args) {
		genDatos();
		show();
		combined();
		combined(curvas);
	}

}
