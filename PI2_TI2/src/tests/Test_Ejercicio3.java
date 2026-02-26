package tests;


import java.util.List;
import ejercicios.Ejercicio3;
import us.lsi.common.Files2;
import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.Tree;

public class Test_Ejercicio3 {


	public static void main(String[] args) {
		System.out.println("Ejercicio 3 Binario: ");
		testEjercicio3Binario();
		System.out.println("");
		System.out.println("Ejercicio 3 N-Ario: ");
		testEjercicio3Nario();
	}
	

	public static void testEjercicio3Binario() {
	
		String file = "ficheros/PI2Ej3DatosEntradaBinary.txt";
		
		List<BinaryTree<Character>> inputs = Files2
				.streamFromFile(file)
				.map(linea -> BinaryTree.parse(linea,s->s.charAt(0)))
				.toList();
	
		inputs.stream()
		.forEach(x->System.out.println("Arbol de entrada: "+x+" ¿Es equilibrado? "+Ejercicio3.Ejercicio3Binario(x)));
	
	}
	
	
	public static void testEjercicio3Nario() {
		
		String file2 = "ficheros/PI2Ej3DatosEntradaNary.txt";
		
		List<Tree<Character>> inputs2 = Files2
				.streamFromFile(file2)
				.map(linea -> Tree.parse(linea,s->s.charAt(0)))
				.toList();
	
		inputs2.stream()
		.forEach(x->System.out.println("Arbol de entrada: "+x+" ¿Es equilibrado? "+Ejercicio3.Ejercicio3Nario(x)));



	}

}
