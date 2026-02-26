package addaRecursion;

import java.util.Comparator;
import java.util.List;
import java.util.stream.IntStream;

public class ListaOrdenada {

	public static void main(String[] args) {
		
		System.out.println(listaOrdenadaRe(List.of(1,2,3), Comparator.naturalOrder()));

	}
	
public static Boolean listaOrdenadaStream(List<Integer> ls,Comparator<Integer> cmp) {
		
		return IntStream.range(0, ls.size()-1).allMatch(i->cmp.compare(ls.get(i), ls.get(i+1))<=0);
		
	}
	
	public static Boolean listaOrdenada(List<Integer> ls,Comparator<Integer> cmp) {
		
		Integer i=0;
		Boolean res=true;
		while(i<ls.size()-2 && res) {
			
			res=cmp.compare(ls.get(i), ls.get(i+1))<=0;
			i++;
		}
		return res;
	}
	
	public static Boolean listaOrdenadaRe(List<Integer> l,Comparator<Integer> cmp) {
		Integer i=0;
		Boolean res=true;
		res=listaOrdenadaRe(l, cmp,res,i);
		return res;
	}
	
	public static Boolean listaOrdenadaRe(List<Integer> l,Comparator<Integer> cmp,Boolean res,Integer i) {
		if(i<l.size()-2&& res) {
			res=cmp.compare(l.get(i), l.get(i+1))<=0;
			res=listaOrdenadaRe(l,cmp,res,i+1);
		}
		return res;
	}

}