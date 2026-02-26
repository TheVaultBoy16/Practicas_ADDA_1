package tests;

import java.util.List;
import java.util.function.Function;

import ejercicios.Ejercicio3;
import us.lsi.common.IntPair;
import us.lsi.common.Pair;
import us.lsi.streams.Stream2;

public class TestEjercicio3 {

	public static void main(String[] args) {
		
		String file="ficheros/PI1Ej3DatosEntrada.txt";
		
		Function<String,Pair<String,String>> parseStringPair=s->{
			String[] v=s.split(",");
			return Pair.of(v[0],v[1]);
		};
		
		Stream2.file(file).map(parseStringPair).forEach(p->{
			System.out.println("\n Iterativo "+Ejercicio3.intercala(p.first(), p.second()));
			System.out.println("\n Recursivo final "+Ejercicio3.intercalaRecu(p.first(), p.second()));
			System.out.println("\n Funcional "+Ejercicio3.intercalaFuncional(p.first(), p.second()));
		});
		
	}
		

}
