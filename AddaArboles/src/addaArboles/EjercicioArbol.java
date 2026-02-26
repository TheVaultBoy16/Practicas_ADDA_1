package addaArboles;

import java.util.ArrayList;
import java.util.List;


import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.BinaryTree.BEmpty;
import us.lsi.tiposrecursivos.BinaryTree.BLeaf;
import us.lsi.tiposrecursivos.BinaryTree.BTree;

public class EjercicioArbol {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public static Integer Ejercicio(BinaryTree<String> tree, String elem) {
		 return Ejercicio(tree,elem,0);
	}
	
	
	public static Integer Ejercicio(BinaryTree<String> tree, String elem,Integer nivel) {
		return switch(tree) {
		case BEmpty<String>t->-1;
		case BLeaf<String> t->{
			Integer res=nivel;
			if(!t.label().equals(elem)) {
				res=-1;
			}
			yield res;
		}
		case BTree<String>t->{
			Integer res=-1;
			if(t.label().equals(elem)) {
				res=nivel;
			}
			else {
				 res=Ejercicio(t.left(),elem,nivel+1);
				 if(res==-1) {
					 res=Ejercicio(t.right(),elem,nivel+1);
				 }
			}
			yield res;
			
			}
		};
	}
	
	
public static record Caminos(List<Integer> c) {
		
		public static Caminos of(List<Integer> c) {
			return new Caminos(c);
		}
		
		public static void add(Caminos c,List<Integer> l) {
			 c.c().addAll(l);
		}
		
		public static void clear(Caminos c) {
			 c.c().clear();
		}
	}
	
	
	
	public static List<Caminos> Ejercicio4Binario(BinaryTree<Integer> tree) {
		List<Caminos> cc=new ArrayList<Caminos>();
		Caminos c=Ejercicio4Binario(tree, new ArrayList<Integer>());
		cc.add(c);
		return cc;
		 
	}
	

	
	public static Caminos Ejercicio4Binario (BinaryTree<Integer> tree,List<Integer> l){
		List<Caminos> cc=new ArrayList<Caminos>();
		return switch(tree) {
			
		case BEmpty<Integer> t-> Caminos.of(l);
		case BLeaf<Integer> t->{
			List<Integer> resa= new ArrayList<Integer>();
			
			l.add(t.label());
			if(l.stream().mapToInt(x->x.intValue()).sum() %l.size()==0) {
				resa.addAll(l);
			}
			Caminos camm=Caminos.of(resa);
			cc.add(camm);
			yield camm;
		}
		case BTree<Integer> t->{
			l.add(t.label());
			Caminos izq=Ejercicio4Binario(t.left(),l);
			Caminos der=Ejercicio4Binario(t.right(),l);
			if(l.stream().mapToInt(x->x.intValue()).sum() %l.size()==0) {
				l.addAll(izq.c());
			}
			else if(l.stream().mapToInt(x->x.intValue()).sum() %l.size()==0) {
				l.addAll(der.c());
			}
			Caminos cam=Caminos.of(l);
//			cc.add(cam);
			yield cam;
			}		
		};
		
	}

}
