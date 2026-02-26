package tests;


import java.util.function.Function;


import ejercicios.Ejercicio2;
import us.lsi.common.IntPair;
import us.lsi.streams.Stream2;

public class TestEjercicio2 {

	public static void main(String[] args) {
		
		String file="ficheros/PI1Ej2DatosEntrada.txt";
		
		Function<String,IntPair> parseIntPair=s->{
			String[] v=s.split(",");
			return IntPair.of(Integer.valueOf(v[0]), Integer.valueOf(v[1]));
		};
		
		Stream2.file(file).map(parseIntPair).forEach(p->{
			System.out.println("\n Recursivo No Final "+Ejercicio2.ejercicio2RecNoFinal(p.first(), p.second()));
			System.out.println("\n Iterativo "+Ejercicio2.ejercicio2It(p.first(), p.second()));
			System.out.println("\n Recursivo Final "+Ejercicio2.ejercicio2RecFinal(p.first(), p.second()));
			System.out.println("\n Funcional "+Ejercicio2.ejercicio2Funcional(p.first(), p.second()));
		});

	}

}
