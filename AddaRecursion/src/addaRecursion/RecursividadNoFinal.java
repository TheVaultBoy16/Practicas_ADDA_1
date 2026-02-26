package addaRecursion;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.IntStream;

public class RecursividadNoFinal {

	public static void main(String[] args) {
		Integer[][]m= {
				{1, 2, 3, 3},
	            {4, 5, 6, 1},
	            {7, 8, 9, 2},
	            {1, 8, 1, 2}
		};
//		System.out.println(nMenor(m, 3,3, 1));
//		System.out.println(listaOrdenadaStream(List.of(1,2,3), Comparator.naturalOrder()));
//		System.out.println(factorial(3L));
//		System.out.println(fibSinMemoria(3));
//		System.out.println(fibMemoria(3));
//		System.out.println(binom(4L, 2L));
//		System.out.println(binomMemoria(4L, 2L));
//		System.out.println(cercanoA(List.of(1,2,3,4,5), 5));
//		System.out.println(cercanoARecu(List.of(1,2,3,4,5), 5));
//		System.out.println(palindromo("salas"));
//		System.out.println(elemRango(List.of(1,2,3,4,7,8),2 , 8));
//		System.out.println(fusionDeListasOrdenada(List.of(1,2,4,6,7), List.of(3,5,8,9), Comparator.naturalOrder()));
//		System.out.println(fusionDeListasOrdenadaRecu(List.of(1,2,4,6,7), List.of(3,5,8,9), Comparator.naturalOrder()));
//		System.out.println(g(10,20));

	}
	
	public static Boolean nMenor(Integer [][] m,Integer i,Integer j,Integer l) {//el m es la matriz, la l es el lado, la i y a j son los ejes x e y
		Boolean r=null;// da igual porque siempre se le asigna un valor
		if(l==2){//matriz 2x2 si l=2, si l fura 1 se asigna r a true
			r=m[i][j]<m[i+1][j+1];// i j es la esquina inferior izquierda de la submatriz
			
		}else {
			r=m[i][j]<m[i+(l-1)][j+(l-1)]&&
					nMenor(m,i,j,l/2)&&//Submatriz 1
					nMenor(m,i,j+l/2,l/2)&&//Submatriz 2
					nMenor(m,i+l/2,j,l/2)&&//Submatriz 3
					nMenor(m,i+l/2,j+l/2,l/2);//Submatriz 4
		}
		return r;
	}
	
	public static Long factorial(Long n) {
		Long r;
		if(n==0) {
			r=1l;
		}else {
			r=n*factorial(n-1);
		}
		return r;
	}
	
	public static BigInteger factorialB(BigInteger n) {
		BigInteger r;
		if(n==BigInteger.ZERO) {
			r=BigInteger.ONE;
		}else {
			r=n.multiply(factorialB(n.subtract(BigInteger.ONE)));
		}
		return r;
	}
	
	public static List<Integer> inversa(List<Integer> l){
		Integer i=0;
		List<Integer> r=new ArrayList<Integer>();
		while(i<l.size()) {
			r.add(0,l.get(i));
			i++;
		}
		return r;
	}
	
	public static List<Integer> inversaRecNoFinal(List<Integer> l){
		return inversaRecNoFinal(l,0);
	}
	
	private static List<Integer> inversaRecNoFinal(List<Integer> l,Integer i){
		List<Integer> r=new ArrayList<Integer>();
		if(i<l.size()) {
			r=inversaRecNoFinal(l,i+1);
			r.add(l.get(i));
		}else {
			r= new ArrayList<Integer>();
		}
		return r;
	}
	
	private static Boolean menorOIgual(List<Integer> l,Comparator <Integer> cmp,Integer i) {
		return cmp.compare(l.get(i),l.get(i+1))<=0;
	}
	
	public static Boolean listaOrdenada(List<Integer> l,Comparator<Integer> cmp) {
		return listaOrdenada(l,0,cmp);
	}
	
	private static Boolean listaOrdenada(List<Integer> l,Integer i,Comparator<Integer> cmp) {
		Boolean r=true;
		Integer n=l.size();
		if(n-i>=2) {
			r=menorOIgual(l, cmp, i)&&
					listaOrdenada(l, i+1, cmp);
		}
		return r;
	}
	
	public static Boolean listaOrdenada2(List<Integer> l,Comparator<Integer> cmp) {
		return listaOrdenada2(l,true,0,cmp);
	}
	
	private static Boolean listaOrdenada2(List<Integer> l,Boolean b,Integer i,Comparator<Integer> cmp) {
		Boolean r;
		Integer n=l.size();
		if(n-i>=2&&b) {
			b=menorOIgual(l, cmp, i);
			r=listaOrdenada2(l, b,i+1, cmp);
		}else {
			r=b;
		}
		return r;
	}
	
	public static Boolean listaOrdenadaStream(List<Integer> l,Comparator<Integer> comparador) {
		return IntStream.range(0, l.size()-1).allMatch(i->menorOIgual(l, comparador, i));
	}
	
	public static Boolean listaOrdenadaBucles(List<Integer> l,Comparator<Integer> comparador) {
		Integer i=0;
		Boolean b=true;
		Integer n=l.size();
		while(n-i>=2 &&b) {
			b=menorOIgual(l, comparador, i);
			i++;
		}
		return b;
	}
	
	public static BigInteger fibSinMemoria(Integer n) {
		BigInteger r=null;
		if(n==0) {
			r=BigInteger.ZERO;
		}else if(n==1) {
			r=BigInteger.ONE;
		}else {
			r=fibSinMemoria(n-1).add(fibSinMemoria(n-2));//.add es sumar
		}
		return r;
	}
	
	public static BigInteger fibMemoria(Integer n) {
		return fibMemoria(n,new HashMap<>());
	}
	
	private static BigInteger fibMemoria(Integer n,Map<Integer,BigInteger> m) {
		BigInteger r=null;
		if(m.containsKey(n)) {
			r=m.get(n);
		}else if(n==0) {
			r=BigInteger.ZERO;
			m.put(n, r);
		}else if(n==1) {
			r=BigInteger.ONE;
			m.put(n, r);
		}else {
			r=fibMemoria(n-1,m).add(fibMemoria(n-2,m));
			m.put(n, r);
		}
		return r;
	}
	
	
	public static Integer g(Integer a,Integer b) {
		Integer [][] m= {};
		Integer v=null;
		for(Integer i=0;i<=a;i++) {
			for(Integer j=0;j<=b;j++) {
				if(i<2 && j<2) {
					v=i+(j*j);	
				}else if(i<2 || j<2) {
					v=(i*i)+j;
				}else {
					v=m[i/2][j-1]+
					  m[i/3][j-2]+
					  m[i-2][j/4];
				}
				m[i][j]=v;
			}
		}
		return m[a][b];
	}
	
	public static BigInteger propiedadesSinMemoria(Long n,Long k) {
		BigInteger r=null;
		if(n>=0) {
			r=BigInteger.ONE;
		}else if(n>=1) {
			r= new BigInteger(n.toString());
		}else if(n>=k) {
			r=propiedadesSinMemoria(n,n-k);
		}else {
			r=propiedadesSinMemoria(n+1,k+1);
		}
		return r;
	}
	
	
	
	
	
	public static BigInteger binom(Long n ,Long k) {
		BigInteger r;
		if(k==0 || n-k==0) {
			r=BigInteger.ONE;
		}else if(k==1 || n-k==1) {
			r= new BigInteger(n.toString());
		}else {
			r=binom(n-1,k-1).add(binom(n-1,k));
		}
		return r;
	}
	
	public static BigInteger binomMemoria(Long n ,Long k) {
		return binomMemoria(n,k, new HashMap<>());
	}
	
	private static BigInteger binomMemoria(Long n ,Long k,Map<Tuple,BigInteger> m) {
		BigInteger r=null;
		if(m.containsKey(Tuple.of(n, k))) {
			r=m.get(Tuple.of(n, k));
		}else if(k==0 || n-k==0) {
			r=BigInteger.ONE;
			m.put(Tuple.of(n, k), r);
		}else if(k==1 || n-k==1) {
			r= new BigInteger(n.toString());
			m.put(Tuple.of(n, k), r);
		}else {
			r=binomMemoria(n-1,k-1,m).add(binomMemoria(n-1,k,m));
			m.put(Tuple.of(n, k), r);
		}
		return r;
	}
	
	private static Boolean listaOrdenadaa(List<Integer> ls,Comparator<Integer> cmp) {
		
		Integer i=0;
		Boolean res=true;
		while(i<ls.size()-2&& res) {
			
			res=cmp.compare(ls.get(i), ls.get(i+1))<=0;
			i++;
		}
		return res;
	}
	
	public static Integer cercanoA(List<Integer> l,Integer n) {
		Integer i=0;
		Integer j=l.size();
		Integer pos=-1;
		Integer res=0;
		if(listaOrdenadaa(l, Comparator.naturalOrder())) {
			while(i<j  && pos==-1){
				Integer k=(i+j)/2;
				if(l.get(k)>n) {
					j=k;
				
				}else if(l.get(k)<n) {
					i=k+1;
				
				}else {
					pos=k;
				}	
			}
			if(pos==0) {
				res=l.get(pos+1);
			}else {
				res=l.get(pos-1);
			}
		}
		
		return res;
	}
//	public static Boolean listaOrdenadaStreamm(List<Integer> ls,Comparator<Integer> cmp) {
//		
//		return IntStream.range(0, ls.size()-1).allMatch(i->cmp.compare(ls.get(i), ls.get(i+1))<=0);
//		
//	}
//	
//	public static Integer cercanoAStream(List<Integer> l,Integer n) {
//		
//	}
	
	public static Integer cercanoARecu(List<Integer> l,Integer n) {
		Integer i=0;
		Integer j=l.size();
		Integer pos=-1;
		Integer res=0;
		res=cercanoARecu(l,n,i,j,pos,res);
		return res;
	}
	
	private static Integer cercanoARecu(List<Integer> l,Integer n,Integer i,Integer j,Integer pos,Integer res) {
		if(i<j  && pos==-1 &&listaOrdenada2(l, Comparator.naturalOrder())){
			Integer k=(i+j)/2;
			if(l.get(k)>n) {
				j=k;
			
			}else if(l.get(k)<n) {
				i=k+1;
			
			}else {
				pos=k;
			}
		
		if(pos<=0) {
			res=l.get(pos+1);
		}else {
			res=l.get(pos-1);
		}
		res=cercanoARecu(l,n,i,j,pos,res);
	}
		return res;
		
	}
	
	public static Boolean palindromo(String p) {//palindromo= palabra que se lee igual de izq a derecha que de derecha a izq (salas)
		Integer i= 0;
		Integer j=p.length()-1; 
		Boolean b=true;
		while(i<j && b) {
			b=p.charAt(i)==p.charAt(j);//charAt se puede == del tiron no hace falta el equals
			i++;
			j--;
		}
		return b;
	}
	
	public static Boolean palindromoRecu(String p) {
		Integer i= 0;
		Integer j=p.length()-1; 
		Boolean b=true;
		return palindromoRecu(p,i,j,b);
	}
	
	private static Boolean palindromoRecu(String p,Integer i,Integer j,Boolean b) {
		if(i<j && b) {
			b=palindromoRecu(p, i+1, j-1,p.charAt(i)==p.charAt(j));
		}
		return b;
	}
	
	public static Boolean palindromoRecuNoFinal(String p) {
		Integer i= 0;
		Integer j=p.length()-1; 
		return palindromoRecuNoFinal(p,i,j);
	}
	
	private static Boolean palindromoRecuNoFinal(String p,Integer i,Integer j) {
		Boolean b=true;
		if(i<j) {
			b=p.charAt(i)==p.charAt(j)&& palindromoRecuNoFinal(p, i+1, j-1);// si lo primero es falso la llamada recursiva no se hace que es lo segundo
		}
		return b;
	}
	
	public static <E> List<E> fusionDeListasOrdenada(List<E> l1,List<E>l2,Comparator<E>cmp){//las listas estan ordenadas hay que fusionarlas y meterlas en una ordenada
		List<E> l3=new ArrayList<E>();
		int i1=0,i2=0;
		 while(i1<l1.size() || i2<l2.size()) {
			 if(i1<l1.size()&&
					 (i2>=l2.size()|| cmp.compare(l1.get(i1), l2.get(i2))<=0)) {//l1<l2
				 l3.add(l1.get(i1));
				 i1++;
			 }else {
				 l3.add(l2.get(i2));
				 i2++;
			 }
		 }
//		 while(i1<l1.size()) { esto no hace falta ya
//			 l3.add(l1.get(i1));
//			 i1++;
//		 }
//		 while(i2<l2.size()) {
//			 l3.add(l2.get(i2));
//			 i2++;
//		 }
		 return l3;
	}
	
	public static <E> List<E> fusionDeListasOrdenadaRecu(List<E> l1,List<E>l2,Comparator<E>cmp){
		List<E> l3=new ArrayList<E>();
		int i1=0,i2=0;
		return fusionDeListasOrdenadaRecu(l1, l2, cmp,l3,i1,i2);
	}
	
	private static <E> List<E> fusionDeListasOrdenadaRecu(List<E> l1,List<E>l2,Comparator<E>cmp,List<E> l3,int i1,int i2){
		 if(i1<l1.size() || i2<l2.size()) {
			 if(i1<l1.size()&&
					 (i2>=l2.size()|| cmp.compare(l1.get(i1), l2.get(i2))<=0)) {//l1<l2
				 l3.add(l1.get(i1));
				 fusionDeListasOrdenadaRecu(l1, l2, cmp, l3, i1+1, i2);
			 }else {
				 l3.add(l2.get(i2));
				 fusionDeListasOrdenadaRecu(l1, l2, cmp, l3, i1, i2+1);
			 }
			 
		 }
		 return l3;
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
