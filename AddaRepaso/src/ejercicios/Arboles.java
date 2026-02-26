package ejercicios;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.Tree;
import us.lsi.tiposrecursivos.BinaryTree.BEmpty;
import us.lsi.tiposrecursivos.BinaryTree.BLeaf;
import us.lsi.tiposrecursivos.BinaryTree.BTree;
import us.lsi.tiposrecursivos.Tree.TEmpty;
import us.lsi.tiposrecursivos.Tree.TLeaf;
import us.lsi.tiposrecursivos.Tree.TNary;

public class Arboles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	
	public static Map<Integer, List<Integer>> agregaMultiplos (Tree<Integer> t, List<Integer> l){
		Map<Integer, List<Integer>> res= new HashMap<Integer, List<Integer>>();
		agregaMultiplos(t,l,res);
		return res;
	}
	
	public static Map<Integer, List<Integer>> agregaMultiplos (Tree<Integer> t, List<Integer> l,Map<Integer, List<Integer>> res){
		return switch(t) {
		case TEmpty<Integer> tr->new HashMap<Integer, List<Integer>>();
		case TLeaf<Integer> tr->{
			for(Integer n:l) {
				if(tr.label() %n ==0) {
					if(!res.containsKey(n)) {
						res.put(n, new ArrayList<Integer>());
					}
					res.get(n).add(tr.label());
				}
			}
			yield res;
		}
		case TNary<Integer> tr->{
			for(Tree<Integer> tt:tr.children()) {
				agregaMultiplos(tt,l,res);
			}
			yield res;
		}
		};
	}
	
	public static List<Integer> hh(BinaryTree<Integer> tree){
		List<Integer> res= new ArrayList<Integer>();
		hh(tree,0,res);
		return res;
		
	}
	
	public static Integer hh(BinaryTree<Integer> tree,Integer nivel,List<Integer> res){
		if(res.size()<=nivel) res.add(0);
		return switch(tree) {
		case BEmpty<Integer> t->0;
		case BLeaf<Integer> t->{
			if(t.label()> nivel) {
				res.set(nivel, res.get(nivel)+1);
			}
			yield t.label();
		}
		case BTree<Integer> t->{
			Integer rL=hh(t.left(),nivel+1,res);
			Integer rR=hh(t.right(),nivel+1,res);
			
			if(t.label()> nivel && t.label()>rL+rR) {
				res.set(nivel, res.get(nivel)+1);
			}
			yield t.label();
		}
		};
	}
	
	public static record Tupla(Boolean b,Integer i) {
		
		public static Tupla of(Boolean b,Integer i) {
			return new Tupla(b,i);
		}
	}
	
	
	public static Boolean esEquiponderado(BinaryTree<Integer> tree){
		 return esEquiponderadoo(tree).b();
		
	}
	
	public static Tupla esEquiponderadoo(BinaryTree<Integer> tree) {
		
		return switch(tree) {
		case BEmpty<Integer> t->Tupla.of(true, 0);
		case BLeaf<Integer> t->Tupla.of(true, t.label());
		case BTree<Integer> t->{
			
			Tupla izq=esEquiponderadoo(t.left());
			Tupla der=esEquiponderadoo(t.right());
			
			Tupla res= Tupla.of(izq.b() && der.b() && izq.i()==der.i(), izq.i()+der.i()+t.label());
			
			yield res;
		}
		};
	}
	
//	public static List<Integer> camino(Tree<Integer> tree){
//		List<Integer> res= new ArrayList<Integer>();
//		return camino(tree,res);
//	}
//	
//	public static List<Integer> camino(Tree<Integer> tree,List<Integer> res){
//		return switch(tree) {
//		case TEmpty->
//		};
//	}
	
	public static Integer nroVeces(Tree<Integer> tree,Integer i) {
		Integer res=0;
		nroVeces(tree,i,res);
		return res;
	}
	
	public static Integer nroVeces(Tree<Integer> tree,Integer i,Integer res) {
		return switch(tree) {
		case TEmpty<Integer> t->0;
		case TLeaf<Integer> t->{
			if(t.label()==i) {
				res++;
			}
			yield res;
		}
		case TNary<Integer> t->{
			if(t.label()==i) {
				res++;
			}
			for(Tree<Integer> tt:tree.children()) {
				nroVeces(tt,i,res);
			}
			yield res;
		}
		};
	}
	
	
	public static List<Integer> listaMasLargo(Tree<Integer> tree) {
		List<Integer> res= new ArrayList<Integer>();
		listaMasLargo(tree,res);
		return res;
	}
	
	public static List<Integer> listaMasLargo(Tree<Integer> tree,List<Integer> caminoAcum) {
		List<Integer> res= new ArrayList<Integer>();
		return switch(tree) {
		case TEmpty<Integer> t->res;
		case TLeaf<Integer> t->{
			caminoAcum.add(t.label());
			res=caminoAcum;
			yield res;
		}
		case TNary<Integer> t->{
			caminoAcum.add(t.label());
			Integer mayor=caminoAcum.size();
			res=caminoAcum;
			for(Tree<Integer> tt:tree.children()) {
				listaMasLargo(tt,new ArrayList<Integer>(res));
				if(res.size()>=mayor) {
					res=caminoAcum;
					mayor=res.size();
				}
			}
			yield res;
		}
		};
	}
	
	public static BinaryTree<Integer> arbolDeSumas(BinaryTree<Integer> tree) {
		return switch(tree) {
		case BEmpty<Integer> t->BinaryTree.empty();
		case BLeaf<Integer>t->{
			yield BinaryTree.leaf(t.label());
		}
		case BTree<Integer> t->{
			Integer sumaIzq=arbolDeSumas(t.left()).optionalLabel().get();
			Integer sumaDer=arbolDeSumas(t.right()).optionalLabel().get();
			
			yield BinaryTree.binary(t.label()+sumaIzq+sumaDer, arbolDeSumas(t.left()),arbolDeSumas(t.right()));
		}
		};
	}
	
	public static List<Integer> caminoMasLargo(Tree<Integer> tree){
		List<Integer> res= new ArrayList<Integer>();
		caminoMasLargo(tree,res);
		return res;
	}
	
	public static List<Integer> caminoMasLargo(Tree<Integer> tree,List<Integer> caminoAcum){
		List<Integer> res= new ArrayList<Integer>();
		return switch(tree) {
		case TEmpty<Integer> t->res;
		case TLeaf<Integer>t->{
			caminoAcum.add(t.label());
			res=caminoAcum;
			yield res;
		}
		case TNary<Integer> t->{
			caminoAcum.add(t.label());
			Integer tam=caminoAcum.size();
			res=caminoAcum;
			for(Tree<Integer> tt:t.children()) {
				List<Integer> caminoTotal=caminoMasLargo(tt,new ArrayList<Integer>(caminoAcum)); 
				if(caminoTotal.size()>tam) {
					res=caminoTotal;
					tam=caminoTotal.size();
				}
			}
			yield res;
		}
		};
	}
	
	public static record Tuplasa(Integer suma,List<Integer> camino) {
		public static Tuplasa of(Integer suma,List<Integer> camino) {
			return new Tuplasa(suma,camino);
		}
	}
	
	public static List<Integer> caminoRaro(Tree<Integer> tree) {
		return caminoRaroo(tree).camino();
	}
	
	
	
	public static Tuplasa caminoRaroo(Tree<Integer> tree) {
		return switch(tree) {
		case TEmpty<Integer> t->null;
		case TLeaf<Integer>t->{
			List<Integer> copia= new ArrayList<Integer>();
			if(t.label()%2==0) {
				copia.add(t.label());
			}
			yield Tuplasa.of(t.label(), copia);
		}
		case TNary<Integer>t->{
			Tuplasa res=null;
			if(t.label()%2==0) {
				Tuplasa minCamino=t.children().stream().map(ch->caminoRaroo(ch)).filter(x->x!=null).min(Comparator.comparing(x->x.suma())).orElse(null);
				if(minCamino!=null) {
					minCamino.camino().add(0,t.label());
					res=Tuplasa.of(minCamino.suma()+t.label(), minCamino.camino());		
				}
			}
			yield res;
		}
		};
	}
	
	
	
	
	
	
	
	

}
