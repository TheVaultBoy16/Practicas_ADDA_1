package addaRecursion;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ElemRango {

	public static void main(String[] args) {
		System.out.println(elemRango(List.of(10,9,8,7,6,4,3,2), 3, 9));

	}
	
	public static Set<Integer> elemRango(List<Integer>l,Integer a,Integer b){//meter lo de la lista que este en el rango en un set
		Integer i=0;
		Integer j=l.size();
		Set<Integer> res=new HashSet<Integer>();
		res=elemRango(l,a,b,i,j);
		return res;
	}
	
	private static Set<Integer> elemRango(List<Integer>l,Integer a,Integer b,Integer i,Integer j){
		Set<Integer> res=new HashSet<Integer>();
		if(i<j) {
			Integer k=(i+j)/2;
			Integer e=l.get(k);
			if(e>=a&&e<b) {//esta en el rango
				rellenarSet(l,a,b,k,i,j);
			}else if(e<a) {
				j=k;
				elemRango(l,a,b,i,j);
			}else {
				i=k+1;
				elemRango(l,a,b,i,j);
			}
		}
		return res;
	}

	private static void rellenarSet(List<Integer> l, Integer a, Integer b, Integer k,Integer i, Integer j) {
		Set<Integer> res=new HashSet<Integer>();
		Integer p=k;
		while(p>=i && l.get(p)<b) {//porque ordanada al reves
			res.add(l.get(p));
			p--;
		}
		p=k+1;//porque ya la he considerado arriba
		while(p<j && l.get(p)>=a) {
			res.add(l.get(p));
			p++;
		}
		
	}

}
