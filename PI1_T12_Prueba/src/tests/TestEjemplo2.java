package tests;

import java.util.function.Function;

import ejemplos.Ejemplo2;
import us.lsi.common.IntPair;
import us.lsi.streams.Stream2;

public class TestEjemplo2 {

	public static void main(String[] args) {
		
		String file="ficheros/Ejemplo2DatosEntrada.txt";
		
		Function<String,IntPair> parseIntPair= s->{
			String [] v=s.split(",");
			return IntPair.of(Integer.valueOf(v[0]),Integer.valueOf(v[1]));
		};
		
		Stream2.file(file).map(parseIntPair).forEach(p->{
//			System.out.println("\n Recursivo No Final "+Ejemplo2.fRecNoFinal(p.first(), p.second()));//a y b primer y segundo elemento del par
//			System.out.println("\n Iterativo "+Ejemplo2.f(p.first(), p.second()));
//			System.out.println("\n Recursivo Final "+Ejemplo2.fRecFinal(p.first(), p.second()));
			System.out.println("\n Funcional "+Ejemplo2.fFuncional(p.first(), p.second()));
		});//esto o lista y luego recorrerla
		
		
//		Otra forma:
//		List<IntPair> ls=Stream2.file(file).map(parseIntPair).tolist();
		//ls.forEach(p->);
		//for(p:ls)
		
		

			
		

	}

}
