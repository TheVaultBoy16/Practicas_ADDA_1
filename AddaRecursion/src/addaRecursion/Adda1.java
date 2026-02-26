package addaRecursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import org.jgrapht.alg.util.Pair;

import us.lsi.common.IntPair;
import us.lsi.common.List2;
import us.lsi.common.LongPair;
import us.lsi.math.Math2;
import us.lsi.streams.Stream2;

public class Adda1 {
	

	

	
	 public static void main(String[] args) {
		 	
		 System.out.println(busquedaBinaria(List.of(1,2),2));
	    }
	

	


	public static Double sumaLista(List<Double> lista) {
		Integer i = 0;
		Double b=0.;
		
		while(i<lista.size()) {
			b=b+lista.get(i);
			i++;
			
		}
		return b;
		
	}
	


	
	public static Double sumaListaStream(List<Double> lista) {
		
		return lista.stream().mapToDouble(l->l.doubleValue()).sum();
	}
	
	
	public static Double sumaListaStream2(List<Double> lista) {
		
		IntStream s=IntStream.range(0, lista.size());
		DoubleStream d= s.mapToDouble(i->lista.get(i));
		return d.sum();
	}
	
	public static Double sumLista(List<Double> lista) {
		
		return sumLista(0,0.,lista);// se devuelve una como la de abajo
	}
	
	public static Double sumLista(Integer i,Double d,List<Double> lista) {
		if(i<lista.size()) {
			Double e=lista.get(i);
			d=sumLista(i+1,d+e,lista);// se llama a si misma no a la de arriba
			
		}
		return d;
	}
	
	
	public static Boolean impares (List<Integer> lista) {
		
		return lista.stream().allMatch(l->l%2==1);
	}
	
	public static Boolean imparesfor (List<Integer> lista) {
		
		Boolean a=true;
		
		for(Integer n:lista) {
			
			a= n%2==1;
			if(!a) {
				break;
			}
			
		}
		return a;
	}
	
	public static Boolean impareswhile (List<Integer> lista) {
		Integer i=0;
		Boolean a=true;
		while(i< lista.size()&& a) {
			
			a= lista.get(i)%2==1;
			i++;
		}
		return a;
	}
	
	public static Boolean imparesrecu(List<Integer> lista) {
		
		Integer n=0;
		Boolean b= true;
		b= imparesrecu(n,b,lista);
		return b;
		
	}
	
	public static Boolean imparesrecu(Integer n,Boolean b,List<Integer> lista) {
		if(n< lista.size()&& b) {
			
			Integer e=lista.get(n);
			b=imparesrecu(n+1,e%2==1,lista);
		}
		return b;
	}
	
	public static Long siguientePrimo(Long n) {
		
		Long e0=n%2==0 ?n+1 :n+2;
		
		return Stream.iterate(e0,e->e+2).filter(e->Math2.esPrimo(e)).findFirst().get();
		
	}
	private static Boolean esPrimo(Long n) {
		if (n == 0 || n == 1 || n == 2) {
		    return false;
		  }
		  for (int x = 2; x < n / 2; x++) {

		    if (n % x == 0)
		      return false;
		  }
		  
		  return true;
	}
	
	public static Long siguientePrimoWhile(Long n) {
		
		Long e=n%2==0 ?n+1 :n+2;
		Long r=null;
		while(r==null) {
			if(esPrimo(e)) {
				r=e;
			}
			e=e+2;
		}
		return r;
	}
	
	public static Long siguientePrimoRe(Long n) {
		Long e=n%2==0 ?n+1 :n+2;
		Long r=null;
		r=siguientePrimoRe(e,r);
		
		return r;
		
	}
	
	public static Long siguientePrimoRe(Long e,Long b) {
		if(b==null) {
			if(esPrimo(e)) {
				b=e;
			}
			b=siguientePrimoRe(e+2,b);
		}
		return b;
		
	}
	
	
	
	public static List<Integer> primosMenores(Integer n){
		Integer e=2; //primer no primo
		List<Integer> l=new ArrayList<>();
		while(e<n) {
			
			if(Math2.esPrimo(e)) {
				l.add(e);
			}
			e= e%2 ==0 ? e+1 :e+2;//se pasa al siguinte candidato a primo
			//e= e==2 ?3:e+2;
			
		}
		return l;
	}
	
	public static List<Integer> primosMenoresFuncional(Integer n){
		
		return IntStream.range(2, n)// la n no esta inlcuida
				.filter(e->Math2.esPrimo(e))
				.boxed()//coge el int y lo pasa a Integer para poder meterlo en la lista				
				.collect(Collectors.toList());
	}
	
	public static List<Integer> primosmenoresR(Integer n){
		Integer e=2; 
		List<Integer> l=new ArrayList<>();
		l=primosMenoresR(e,l,n);
		return l;
	}



	private static List<Integer> primosMenoresR(Integer e, List<Integer> l, Integer n) {//suele ser privado porqe solo se llama desde aqui(devuelve lista opcional)
		if(e<n) {
			if(Math2.esPrimo(e)) {
				l.add(e);
			}
			e= e%2 ==0 ? e+1 :e+2;
			l=primosMenoresR(e,l,n);
			
		}
		return l;
	}
	
	public static Integer sumaPrimos(Integer m,Integer n) {
		Integer suma=0;
		while(m<n) {
			if(Math2.esPrimo(m)) {
				
				suma=suma+m;
			}
			m= m%2 ==0 ? m+1 :m+2;
		}
		return suma;
	}
	
	public static Integer sumaPrimosFuncional(Integer m,Integer n) {
		
		return IntStream.range(m, n).filter(e->Math2.esPrimo(e))
				.boxed()
				.collect(Collectors.toList())
				.stream().mapToInt(i->i.intValue()).sum();
	}
	
	public static Integer sumaPrimosR(Integer m,Integer n) {
		Integer suma=0;
		suma=sumaPrimosR(m, n,suma);
		return suma;
	}
	
	public static Integer sumaPrimosR(Integer m,Integer n,Integer suma) {
		if(m<n) {
			if(Math2.esPrimo(m)) {
				suma=suma+m;
			}
			
			m= m%2 ==0 ? m+1 :m+2;
			suma=sumaPrimosR(m, n,suma);
		}
		return suma;
	}
	
	public static Boolean listaOrdenadaStream(List<Integer> ls,Comparator<Integer> cmp) {
		
		return IntStream.range(0, ls.size()-1).allMatch(i->cmp.compare(ls.get(i), ls.get(i+1))<=0);
		
	}
	
	public static Boolean listaOrdenada(List<Integer> ls,Comparator<Integer> cmp) {
		
		Integer i=0;
		Boolean res=true;
		while(i<ls.size()-2&& res) {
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
	
	
	
	
	public static List<LongPair> pares(Long m,Long n,Integer k){ // devolver todos los pares de primos de entre 2 numeros
			Long e1=Math2.siguientePrimo(m-1);
			List<LongPair> l= new ArrayList<LongPair>();
			Long e2=Math2.siguientePrimo(e1);
			while(e2<n) {
				if(e2-e1==k) {
					l.add(LongPair.of(e1,e2));
				}
				e1=e2;
				e2=Math2.siguientePrimo(e1);
			}
			return l;
			
		}
	
	public static List<LongPair> paresStream(Long m,Long n,Integer k){
		
		var r=Stream.iterate(Math2.siguientePrimo(m-1),x-> x < n, x->Math2.siguientePrimo(x));
		var r2=Stream2.consecutivePairs(r);
		var r3=r2.filter(t->t.v2-t.v1==k).collect(Collectors.toList());
		return r3;
		
	}
	
	public static List<LongPair> paresRe(Long m,Long n,Integer k) {
		Long e1=Math2.siguientePrimo(m-1);
		List<LongPair> l= new ArrayList<LongPair>();
		Long e2=Math2.siguientePrimo(e1);
		l=paresRe(m,n,k,e1,l,e2);
		return l;
		
	}
	
	public static List<LongPair> paresRe(Long m,Long n,Integer k,Long e1,List<LongPair> l,Long e2) {
		if(e2<n) {
			if(e2-e1==k) {
				l.add(LongPair.of(e1,e2));
			}
			e1=e2;
			e2=Math2.siguientePrimo(e1);
			l=paresRe(m,n,k,e1,l,e2);
			
		}
		return l;
	}
	
	public static Integer busquedaBinaria (List<Integer> l,Integer e) {//suponemos lista ordenada
		Integer i=0;
		Integer j=l.size();//suele salir aqui solo el size 
		Integer pos=-1;
		while(i<j  && pos==-1){//si no se me acaba la lista y no lo encuentro y si ya lo he encontrado (pos!=-1)
			Integer k=(i+j)/2;//elemento del medio
			if(l.get(k)>e) {
				j=k;//poner extremo superior en k porque el numero en la posicion k es mayor(mirar a la izquierda)
			
			}else if(l.get(k)<e) {
				i=k+1;//si pongo la i en k no pasa nada pero considero el mismo que he valorado al principio
			
			}else {
				pos=k;
			}	
		}
		return pos;
	}
	
	
	
	
//	private static void intercambia(List<Integer>l,Integer a,Integer b) {
//		Integer posA=l.indexOf(a);
//		Integer posB=l.indexOf(b);
//		l.remove(posA);
//		l.add(posA, b);
//		l.remove(posB);
//		l.add(posB, a);
//	}
//	
	private static void intercambia(List<Integer> l,Integer a ,Integer b) {
		
		Collections.swap(l, a, b);
	}

	public static Pair banderaHolandesa(List<Integer> l,Integer p) {//suponemos lista ordenada (seria desordenada a ordenar)
		Integer a=0;
		Integer b=0;
		Integer c=l.size();
		while(b<c) {
			if(l.get(b)<p) {
				intercambia(l,a,b);//intercambia lo de la lista l los elementos rn las posiciones a y b
				a++;
				b++;	
			}else if(l.get(b)==p) {
				b++;
			}else {
				intercambia(l,b,c-1);
				c--;
			}
		}
		return Pair.of(a,b);
	}
	
	public static Pair banderaHolandesaRecu(List<Integer> l,Integer p) {
		Integer a=0;
		Integer b=0;
		Integer c=l.size();
		Pair res=Pair.of(a,b);
		res=banderaHolandesaRecu(l,p,a,b,c,res);
		return res;
	}
	
	private static Pair banderaHolandesaRecu(List<Integer> l,Integer p,Integer a,Integer b,Integer c,Pair res) {
		if(b<c) {
			if(l.get(b)<p) {
				intercambia(l,a,b);//intercambia lo de la lista l los elementos rn las posiciones a y b
				a++;
				b++;	
			}else if(l.get(b)==p) {
				b++;
			}else {
				intercambia(l,b,c-1);
				c--;
			}
			res=banderaHolandesaRecu(l,p,a,b,c,Pair.of(a,b));//imprtar de nose que util la tercera opcion
		}
		return res;
	}
	
	
	public static record Rbh<E>(Integer a, Integer b, Integer c, List<E> ls, E pivote, Comparator<? super E> cmp) {
		public static <E> Rbh<E> of(Integer a, Integer b, Integer c, List<E> ls, E pivote, Comparator<? super E> cmp){
			return new Rbh<>(a, b, c, ls, pivote, cmp);
		}
		public static <E> Rbh<E> of(List<E> ls, E pivote, Comparator<? super E> cmp){
			return new Rbh<>(0, 0, ls.size(), ls, pivote, cmp);
		}
		public Rbh<E> next(){
			Integer a1 = a(),b1 = b(),c1 = c();
			E elem =  ls.get(b1);
		    if (cmp.compare(elem, pivote)<0) {
		    	List2.intercambia(ls,a1,b1);
				a1++;
				b1++;
		    } else if (cmp.compare(elem, pivote)>0) {
		    	List2.intercambia(ls,b1,c1-1);
				c1--;	
		    } else {
		    	b1++;
		    }
		    return Rbh.of(a1, b1, c1, ls, pivote, cmp);
		}
	}
	
	public static <E> IntPair banderaHolandesaF(List<E> ls, E pivote, Comparator<? super E> cmp){
		Rbh<E> s = Stream.iterate(Rbh.of(ls, pivote, cmp),Rbh::next)
				.filter(r->r.b()-r.c()==0)
				.findFirst()
				.get();
		return 	IntPair.of(s.a(),s.b());
	}
	
	public static <E> IntPair banderaHolandesa(List<E> ls, E pivote, Comparator<? super E> cmp){
		Integer n = ls.size();
		return banderaHolandesa(ls,pivote,0,n,cmp);
	}
	
	public static <E> IntPair banderaHolandesa(List<E> ls, E pivote, Integer i, Integer j,  Comparator<? super E> cmp){
		Integer a=i, b=i, c=j;
		while (c-b>0) {
		    E elem =  ls.get(b);
		    if (cmp.compare(elem, pivote)<0) {
		    	List2.intercambia(ls,a,b);
				a++;
				b++;
		    } else if (cmp.compare(elem, pivote)>0) {
		    	List2.intercambia(ls,b,c-1);
				c--;	
		    } else {
		    	b++;
		    }
		}
		return IntPair.of(a, b);
	}
	
	
	public static Long factorial(Integer n) {
		return factorial(n,1l);
	}
	
	private static Long factorial(Integer n,Long a) {
		Long r=a;
		if(n>0) {
			r=factorial(n-1,n*a);
		}
		return r;
	}
	
	
	

	
	
}
