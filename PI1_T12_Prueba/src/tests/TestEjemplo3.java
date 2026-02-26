package tests;

import java.util.List;
import java.util.function.Function;

import ejemplos.Ejemplo2;
import ejemplos.Ejemplo3;
import us.lsi.common.IntPair;
import us.lsi.common.Pair;
import us.lsi.streams.Stream2;

public class TestEjemplo3 {

	public static void main(String[] args) {
		String file="ficheros/Ejemplo3DatosEntrada.txt";
		
		Function<String,IntPair> parseIntPair= s->{
			String [] v=s.split(",");
			return IntPair.of(Integer.valueOf(v[0]),Integer.valueOf(v[1]));
		};
		
		Stream2.file(file).map(parseIntPair).forEach(p->{
			System.out.println("\n SinMemoria "+Ejemplo3.gSinMemoria(p.first(), p.second()));//a y b primer y segundo elemento del par
			System.out.println("\n Memoria "+Ejemplo3.gMemoria(p.first(), p.second()));
			System.out.println("\n Iterativo "+Ejemplo3.gImperativo(p.first(), p.second()));
		});//esto o lista y luego recorrerla
		
		String filee = "ficheros/Ejemplo3DatosEntrada.txt";
		List<Pair<Integer,Integer>> ls = Stream2.file(filee)
				.map(s -> Pair.parse(s,",",s1->Integer.parseInt(s1),s2->Integer.parseInt(s2)))
				.toList();
		// Explicar diferencia entre Stream2.file(_) y Files2.streamFromFile(_)

		ls.forEach(p -> {
			System.out.println("1) Solucion R. Sin Mem.: " + Ejemplo3.gSinMemoria(p.first(), p.second()));
			System.out.println("2) Solucion R. Con Mem.: " + Ejemplo3.gMemoria(p.first(), p.second()));
			System.out.println("3) Solucion Iterativa:   " + Ejemplo3.gImperativo(p.first(), p.second()));
			System.out.println("________________________________");
		});
		System.out.println(".............................................................................................................................");

	}

}
