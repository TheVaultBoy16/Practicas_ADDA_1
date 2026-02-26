package ejercicios;

import java.util.ArrayList;
import java.util.List;

import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.BinaryTree.BEmpty;
import us.lsi.tiposrecursivos.BinaryTree.BLeaf;
import us.lsi.tiposrecursivos.BinaryTree.BTree;
import us.lsi.tiposrecursivos.Tree;
import us.lsi.tiposrecursivos.Tree.TEmpty;
import us.lsi.tiposrecursivos.Tree.TLeaf;
import us.lsi.tiposrecursivos.Tree.TNary;

public class Ejercicio4 {
	
	public static void main(String[] args) {
		System.out.println(ElementoDelMedio(List.of(1,2,3,4,5,5)));
	}
	
	public static Integer ElementoDelMedio(List<Integer> l) {
		Integer mediaSize=l.size()/2;
		return l.get(mediaSize);
	}
	
	
	
	public static record Camino(List<String> c) {
		
		public static Camino of(List<String> c) {
			return new Camino(c);
		}
	}
	
	public static record Camino2(List<Integer> c) {
		
		public static Camino2 of(List<Integer> c) {
			return new Camino2(c);
		}
	}
	
	
	public static List<Camino> Ejercicio4Binario(BinaryTree<Integer> tree) {
		return Ejercicio4BinarioR(tree, new ArrayList<Integer>(),new ArrayList<String>(),new ArrayList<Camino>());
		 
	}
	
	private static List<Camino> Ejercicio4BinarioR(BinaryTree<Integer> tree,List<Integer> l,List<String> s,List<Camino> cc){
		return switch(tree) {
		case BEmpty<Integer> t->{
			l.add(0);
			s.add("_");
			if(l.stream().mapToInt(x->x.intValue()).sum() %(l.size()-1)==0) {
				Camino cam=Camino.of(s);
				cc.add(cam);
			}
			yield cc;
		}
		case BLeaf<Integer> t->{
			l.add(t.label());
			s.add(t.label().toString());
			if(l.stream().mapToInt(x->x.intValue()).sum() %(l.size()-1)==0) {
				Camino cam=Camino.of(s);
				cc.add(cam);
			}
			yield cc;
		}
		case BTree<Integer> t->{
			l.add(t.label());
			s.add(t.label().toString());
			Ejercicio4BinarioR(t.left(),new ArrayList<Integer>(l),new ArrayList<String>(s),cc);
			Ejercicio4BinarioR(t.right(),new ArrayList<Integer>(l),new ArrayList<String>(s),cc);
			yield cc;
			}		
		};
		
	}
	
	
	public static List<Camino2> Ejercicio4Nary(Tree<Integer> tree){
		return Ejercicio4NaryR(tree, new ArrayList<Integer>(),new ArrayList<Camino2>());
	}
	
	private static List<Camino2> Ejercicio4NaryR(Tree<Integer> tree,List<Integer> l,List<Camino2> cc){
		return switch(tree) {
		case TEmpty<Integer> t->{
			l.add(0);
			if(l.stream().mapToInt(x->x.intValue()).sum() %(l.size()-1)==0) {
				Camino2 cam=Camino2.of(l);
				cc.add(cam);
			}
			yield cc;
		}
		case TLeaf<Integer> t->{
			l.add(t.label());
			if(l.stream().mapToInt(x->x.intValue()).sum() %(l.size()-1)==0) {
				Camino2 cam=Camino2.of(l);
				cc.add(cam);
			}
			yield cc;
		}
		case TNary<Integer>t->{
			l.add(t.label());
			for(Tree<Integer> tt:t.children()) {
				Ejercicio4NaryR(tt,new ArrayList<Integer>(l),cc);
			}
			yield cc;
			}
		};
	}
	


	
}
