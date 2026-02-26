package tests;

import java.util.List;

import ejercicios.Ejercicio4;
import us.lsi.common.Files2;
import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.Tree;

public class Test_Ejercicio4 {

	public static void main(String[] args) {
		
		System.out.println("Ejercicio 4 Binario: ");
		testEjercicio4();
		System.out.println("");
		System.out.println("Ejercicio 4 N-Ario: ");
		testEjercicio4Nario();
	}
	

	public static void testEjercicio4() {
	
		String file = "ficheros/PI2Ej4DatosEntradaBinary.txt";
		
		List<BinaryTree<Integer>> inputs = Files2
				.streamFromFile(file)
				.map(linea -> BinaryTree.parse(linea,s->Integer.parseInt(s)))
				.toList();
	
		inputs.stream()
		.forEach(x->System.out.println("Arbol de entrada: "+x+"\n Caminos: "+Ejercicio4.Ejercicio4Binario(x)+"\n"));
	
	}
	
	
	public static void testEjercicio4Nario() {
		
		String file2 = "ficheros/PI2Ej4DatosEntradaNary.txt";
		
		List<Tree<Integer>> inputs2 = Files2
				.streamFromFile(file2)
				.map(linea -> Tree.parse(linea,s->Integer.parseInt(s)))
				.toList();
	
		inputs2.stream()
		.forEach(x->System.out.println("Arbol de entrada: "+x+"\n Caminos: "+Ejercicio4.Ejercicio4Nary(x)+"\n"));



	}
}
