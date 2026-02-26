package ejemplosArboles;

import java.util.List;

import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.BinaryTree.BEmpty;
import us.lsi.tiposrecursivos.BinaryTree.BLeaf;
import us.lsi.tiposrecursivos.BinaryTree.BTree;

public class Ejemplo4 {
	
	// Narios (Tree) TEmpty y TLeaf casos base, TNary casos recursivos, children hijos de un nodo!!!, for bucle para repetir cosas sobre un nodo, recorrer hijos y llamadas recursivas
	
	// Binarios (BinaryTree) BEmpty y BLeaf casos base, BTree casos recursivos(t.left, t.right)
	
	// Longitud del camino= numero de aristas no de nodos(o numero de nodos menos 1)
	
	
	public static Boolean solucion_recursiva (BinaryTree<Character> tree,List<Character> list) {
		return recursivo(tree,list,0);	
	}
	
	public static Boolean recursivo(BinaryTree<Character> tree, List<Character> ls, int i) {
		Integer n = ls.size();
		return switch (tree) {
		case BEmpty<Character> t -> false;
		case BLeaf<Character> t -> n - i == 1 && ls.get(i).equals(t.label());
		case BTree<Character> t -> n - i > 0 && ls.get(i).equals(t.label())
				&& (recursivo(t.left(), ls, i+1) || recursivo(t.right(), ls, i+1));
		};
	}
	


}
