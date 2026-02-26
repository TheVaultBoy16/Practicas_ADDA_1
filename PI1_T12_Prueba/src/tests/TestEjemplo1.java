package tests;

import java.util.List;
import java.util.function.Function;

import ejemplos.Ejemplo1;
import us.lsi.geometria.Punto2D;
import us.lsi.streams.Stream2;

public class TestEjemplo1 {

	public static void main(String[] args) {
		
		String file="ficheros/Ejemplo1DatosEntrada.txt";
		
		Function<String,Punto2D> parsePunto=s->{//a partir de string devuelvo puntos
			String[] v=s.split(",");
			Punto2D p=Punto2D.of(Double.valueOf(v[0]),//parseo punto
					Double.valueOf(v[1]));
			return p;
		};
		
		List<Punto2D> ls=
				Stream2.file(file).map(parsePunto).toList();//Files2.streamFromFile(file)
		
		System.out.println("Datos de entrada:\n"+ls);
		System.out.println("Funcional:\n "+Ejemplo1.ejemplo1Funcional(ls));
		System.out.println("Iterativo:\n "+Ejemplo1.ejemplo1(ls));
		System.out.println("RecursivoFinal:\n "+Ejemplo1.ejemplo1Recu(ls));

	}
	

}
