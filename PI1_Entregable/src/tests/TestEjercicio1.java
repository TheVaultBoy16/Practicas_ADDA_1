package tests;

import java.util.function.Function;
import ejercicios.Ejercicio1;
import us.lsi.common.IntPair;
import us.lsi.streams.Stream2;

public class TestEjercicio1 {

	public static void main(String[] args) {
		
		String file="ficheros/PI1Ej1DatosEntrada.txt";
		
		Function<String,IntPair> parseIntPair=s->{
			String[] v=s.split(",");
			return IntPair.of(Integer.valueOf(v[0]), Integer.valueOf(v[1]));
		};
		
		Stream2.file(file).map(parseIntPair).forEach(p->{
			System.out.println("\n Funcional: "+Ejercicio1.ejercicio1Funcional(p.first(), p.second()));
			System.out.println("\n Iterativo: "+Ejercicio1.ejercicio1It(p.first(), p.second()));
			System.out.println("\n Recursivo Final: "+Ejercicio1.ejercicio1RecuFinal(p.first(), p.second()));
		});

	}

}
