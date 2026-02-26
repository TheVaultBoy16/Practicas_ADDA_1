package ejercicios;





import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.BinaryTree.BEmpty;
import us.lsi.tiposrecursivos.BinaryTree.BLeaf;
import us.lsi.tiposrecursivos.BinaryTree.BTree;
import us.lsi.tiposrecursivos.Tree;
import us.lsi.tiposrecursivos.Tree.TEmpty;
import us.lsi.tiposrecursivos.Tree.TLeaf;
import us.lsi.tiposrecursivos.Tree.TNary;

public class Ejercicio3 { 

	
	public static record Tupla(Boolean b,Integer i) {
		
		public static Tupla of(Boolean b,Integer i) {
			return new Tupla(b,i);
		}
	}
	
	public static Boolean Ejercicio3Binario(BinaryTree<Character> tree) {
		return Ejercicio3BinarioR(tree,0).b();
	}
	
	private static Tupla Ejercicio3BinarioR(BinaryTree<Character> tree,Integer i) {

		return switch(tree) {
		
		case BEmpty<Character> t->Tupla.of(true,0);		
		case BLeaf<Character> t->Tupla.of(true,0);
		
		case BTree<Character> t->{
			
			Tupla izq= Ejercicio3BinarioR(t.left(),i+1);
			Tupla der= Ejercicio3BinarioR(t.right(),i+1);
			
			yield Tupla.of(izq.b()&& der.b() && ((izq.i()-der.i()<=1) &&(der.i()-izq.i()<=1)), izq.i()+der.i()+1);
			}
		};


	}
	
	public static Boolean Ejercicio3Nario(Tree<Character> tree) { 
		
		return switch(tree) {
		
		case TEmpty<Character> t->true;
		
		case TLeaf<Character> t->true;
			
		case TNary<Character> t->{
			Integer maximo=t.children().stream().mapToInt(x->x.height()).max().getAsInt();
			Integer minimo=t.children().stream().mapToInt(x->x.height()).min().getAsInt();
			Boolean r= (maximo-minimo<=1) && (minimo-maximo<=1);
			t.children().forEach(x->Ejercicio3Nario(x));
			yield r;
			}
		};
	}
	
}
