package tests;


import java.util.function.Function;

import ejercicios.Ejercicio4;
import us.lsi.common.IntPair;
import us.lsi.streams.Stream2;

public class TestEjercicio4 {

	public static void main(String[] args) {
		String file="ficheros/PI1Ej4DatosEntrada.txt";
		
		Function<String,IntPair> parseIntPair=s->{
			String[] v=s.split(",");
			return IntPair.of(Integer.valueOf(v[0]), Integer.valueOf(v[1]));
		};
		
		Stream2.file(file).map(parseIntPair).forEach(p->{
			System.out.println("\n Recursivo Sin Memoria "+Ejercicio4.ejercicio4SinMemoria(p.first(), p.second()));
			System.out.println("\n Recursivo Con Memoria "+Ejercicio4.ejercicio4Memoria(p.first(), p.second()));
//			System.out.println("\n Iterativo Imperativo "+Ejercicio4.ejercicio4Imperativo(p.first(), p.second()));
		});
	}

}
