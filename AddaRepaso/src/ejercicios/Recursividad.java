package ejercicios;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;


import us.lsi.math.Math2;

public class Recursividad {

	public static void main(String[] args) {
//		System.out.println(sumaNumericaRecNoFinal(4));
//		System.out.println(sumaNumericaRec(4));
//		System.out.println(sumaNumericaIt(4));
//		System.out.println(func_funcional(5,20));
//		System.out.println(func_iterativa(5,20));
//		System.out.println(func_final(5,20));
//		System.out.println(todosIguales(List.of(4,4)));
//		System.out.println(todosIgualesRec(List.of(4,4)));
//		System.out.println(TRecSinMemoria(2, 10));
//		System.out.println(TRecSinMemoria(2, 10));
//		System.out.println(TImperativo(2, 10));
//		System.out.println(feRecNoFinal(2, 3,"a"));
//		System.out.println(feRecFinal(2, 3,"a"));
//		System.out.println(feIt(2, 3,"a"));
//		System.out.println(feFuncional(2, 3,"a"));
//		System.out.println(fRecNoFinal(1, 2, 3));
//		System.out.println(fRecFinal(1, 2, 3));
//		System.out.println(fIt(1, 2, 3));
//		System.out.println(cadenaRecNoFinal(1, 2, 4));
//		System.out.println(cadenaRecFinal(1, 2, 4));
//		System.out.println(cadenaIt(1, 2, 4));
//		System.out.println(cadenaFuncional(1, 2, 4));
//		System.out.println(faRecNoFinal(1, 5, 3, "a"));
//		System.out.println(faRecFinal(1, 5, 3, "a"));
//		System.out.println(faIt(1, 5, 3, "a"));
//		System.out.println(faFunc(1, 5, 3, "a"));
		System.out.println(mistralIt(4, 20));
		System.out.println(mistralRec(4, 20));
		

	}
	
	
	public static Integer sumaNumericaRecNoFinal(Integer n) {
		if(n==0) {
			n=0;
		}
		if(n!=0) {
			n=n+sumaNumericaRecNoFinal(n-1);
		}
		return n;
	}
	
	public static Integer sumaNumericaRec(Integer n) {
		return sumaNumericaRec(n,0);
	}
	
	
	public static Integer sumaNumericaRec(Integer n,Integer suma) {
		if(n!=0) {
			suma=sumaNumericaRec(n-1,suma+n);
		}
		return suma;
	}
	
	public static Integer sumaNumericaIt(Integer n) {
		Integer suma=0;
		while(n!=0) {
			suma=suma+n;
			n--;
		}
		return suma;
	}
	
	public static Integer func_funcional(Integer a, Integer b) {
		return Stream
		.iterate(a, var-> var < b, var -> Math2.siguientePrimo(var))
		.filter(var -> (var+1)%a == 0)// la primera que sumada con 1 es divisible por a
		.findFirst()
		.orElse(null);
		}
	
	public static Integer func_iterativa(Integer a, Integer b) {
		Integer var=a;
		Integer res=null;
		while(var<b){
			if((var+1)%a==0) {
				res=var;
			}
			var=Math2.siguientePrimo(var);
		}
		return res;
	}
	
	public static Integer func_final(Integer a, Integer b) {
		return func_final(a,b,a,null);
	}
	
	public static Integer func_final(Integer a, Integer b,Integer var,Integer res) {
		if(var<b){
			if((var+1)%a==0) {
				res=var;
			}
			var=Math2.siguientePrimo(var);
			res=func_final(a,b,var,res);
		}
		return res;
	}
	
	public static String fRecNoFinal(Integer a,Integer b,Integer c) {
		String res;
		if(a<3 || b<3 || c<3) {
			res=String.valueOf(a+b+c)+"y";
		}else if(a<5 || (b<a && b<c) || c<5) {
			res=String.valueOf(a*b*c)+"z";
		}else if((a%2==0) && (b%2==0) && (c%2==0)){
			res=fRecNoFinal(a-1,b/2,c-3)+"+";
		}
		else {
			res=fRecNoFinal(a-4,b/3,c-4)+"#";
		}
		return res;
	}
	
	public static String fRecFinal(Integer a,Integer b,Integer c) {
		return fRecFinal(a,b,c,"");
	}
	
	public static String fRecFinal(Integer a,Integer b,Integer c,String res) {
		if(a<3 || b<3 || c<3) {
			res=String.valueOf(a+b+c)+"y";
		}else if(a<5 || (b<a && b<c) || c<5) {
			res=String.valueOf(a*b*c)+"z";
		}else if((a%2==0) && (b%2==0) && (c%2==0)){
			res=fRecNoFinal(a-1,b/2,c-3)+"+";
		}
		else {
			res=fRecNoFinal(a-4,b/3,c-4)+"#";
		}
		return res;
	}
	
	
	public static String fIt(Integer a,Integer b,Integer c) {
		String res="";
		while(!(a<3 || b<3 || c<3)) {
		 if(a<5 || (b<a && b<c) || c<5) {
			res=String.valueOf(a*b*c)+"z";
		}else if((a%2==0) && (b%2==0) && (c%2==0)){
			res=fRecNoFinal(a-1,b/2,c-3)+"+";
		}
		else {
			res=fRecNoFinal(a-4,b/3,c-4)+"#";
			}
		}
		
		return res;
	}
	
	public static Boolean todosIguales(List<Integer> lista) {
		Boolean res=true;
		Integer i=0;
		while(i<lista.size()-1) {
			if(lista.get(i)!=lista.get(i+1)) {
				res=false;
			}
			i++;
		}
		return res;
	}
	public static Boolean todosIgualesRec(List<Integer> lista) {
		return todosIgualesRec(lista,true,0);
	}
	
	public static Boolean todosIgualesRec(List<Integer> lista,Boolean res,Integer i) {
		if(i<lista.size()-1) {
			if(lista.get(i)!=lista.get(i+1)) {
				res=false;
			}
			res=todosIgualesRec(lista,res,i+1);
		}
		return res;
	}
	
//	public static Boolean todosIgualesFunc(List<Integer> lista) {
//		return Stream
//				.iterate(lista, i-> i < (lista.size()-1), i -> i+1)
//				.allMatch(i -> lista.get(i)==lista.get(i+1));// la primera que sumada con 1 es divisible por a
//
//	}
	
	public static Integer TRecSinMemoria(Integer n,Integer m) {
		Integer res=null;
		if(n<4 && m<2) {
			res=n+(m*m);
		}else if(n<4 || m<2) {
			res=(n*n)+m;
		}else if(n%2==0 && n>=4 && m>=2) {
			res=3*(TRecSinMemoria(n-1,m-1) +2);
		}else {
			res=TRecSinMemoria(n-1,m-2)+TRecSinMemoria(n-2,m-2);
		}
		return res;
	}
	
	public static Integer TRecConMemoria(Integer n,Integer m) {
		return TRecConMemoria(n,m, new HashMap<>());
	}
	
	public static Integer TRecConMemoria(Integer n,Integer m,Map<Tuple,Integer> mapa) {
		Integer res=null;
		if(mapa.containsKey(Tuple.of(n, m))) {
			res=mapa.get(Tuple.of(n, m));
		}else if(n<4 && m<2) {
			res=n+(m*m);
			mapa.put(Tuple.of(n, m), res);
		}else if(n<4 || m<2) {
			res=(n*n)+m;
			mapa.put(Tuple.of(n, m), res);
		}else if(n%2==0 && n>=4 && m>=2) {
			res=3*(TRecConMemoria(n-1,m-1) +2);
			mapa.put(Tuple.of(n, m), res);
		}else {
			res=TRecConMemoria(n-1,m-2)+TRecConMemoria(n-2,m-2);
			mapa.put(Tuple.of(n, m), res);
		}
		return res;
	}
	
	public static Integer TImperativo(Integer n,Integer m) {
		Map<Tuple,Integer> mapa= new HashMap<Tuple,Integer>();
		Integer res=null;
		for(int i=0;i<=n;i++) {
			for(int j=0;j<=m;j++) {
				if(i<4 && j<2) {
					res=i+(j*j);
				}else if(i<4 || j<2) {
					res=(i*i)+j;
				}
				else if(i%2==0 && i>=4 && j>=2) {
					res=3*(mapa.get(Tuple.of(i-1,j-1)) +2);
				}else {
					res=mapa.get(Tuple.of(i-1,j-2))+mapa.get(Tuple.of(i-2,j-2));
				}
				mapa.put(Tuple.of(i, j), res);
			}
		}
		return mapa.get(Tuple.of(n, m));
	}
	
	
	public record Tuple(Integer n,Integer k) {
		
		public static Tuple of(Integer n,Integer k) {
			return new Tuple (n,k);
		}
		
	}
	
	public static String faRecNoFinal(Integer a,Integer b,Integer c,String d) {
		String res;
		if(a<3 && b<3) {
			res=c.toString();
		}else if(a<3 && b<=3) {
			res="~"+c+"-"+faRecNoFinal(a-1,b-1,c+4,d);
		}else if(a>=3 && b<3) {
			res="-"+c+"-"+faRecNoFinal(a-2,b-1,c,d+"x");
		}else{
			res="/" +d+ "/" + faRecNoFinal(a-1,b-2,c+1,d);
		}
		return res;
	}
	
	public static String faRecFinal(Integer a,Integer b,Integer c,String d) {
		return faRecFinal(a,b,c,d,"");
	}
	
	public static String faRecFinal(Integer a,Integer b,Integer c,String d,String acum) {
		String res;
		if(a<3 && b<3) {
			res= acum+c.toString();
		}else if(a<3 && b<=3) {
			res="~"+c+"-"+faRecFinal(a-1,b-1,c+4,d,acum);
		}else if(a>=3 && b<3) {
			res="-"+c+"-"+faRecFinal(a-2,b-1,c,d+"x",acum);
		}else{
			res="/" +d+ "/" + faRecFinal(a-1,b-2,c+1,d,acum);
		}
		return res;
	}
	
	public static String faIt(Integer a,Integer b,Integer c,String d) {
		String res="";
		while(!(a<3 && b<3)) {
		 if(a<3 && b<=3) {
			res+="~"+c+"-";
			a=a-1;
			b=b-1;
			c=c+4;
		}else if(a>=3 && b<3) {
			res+="-"+c+"-";
			a=a-2;
			b=b-1;
			d=d+"x";
		}else{
			res+="/" +d+ "/";
			a=a-1;
			b=b-2;
			c=c+1;
				}
		}
		res+=c.toString();
		return res;
		}
	
	public record Tupla(Integer a, Integer b, Integer c, String d,
			String res) {
			public static Tupla of(Integer a, Integer b, Integer c, String
			d, String res) {
			return new Tupla(a, b, c, d, res);
			}
	
	
	
			public static Tupla first(Integer a, Integer b, Integer c, String
					d) {
				return Tupla.of(a, b, c, d,"");
			}
			public Tupla next() {
				Tupla t=null;
				if(a<3 && b<=3) {
					t=of(a-1,b-1,c+4,d,res+"~"+c+"-");
				}else if(a>=3 && b<3) {
					t=of(a-2,b-1,c,d+"x",res+"-"+c+"-");
				}else{
					t=of(a-1,b-2,c+1,d,res+"/" +d+ "/");
					}
				return t;
			}
	
	}
	
	public static String faFunc(Integer a,Integer b,Integer c,String d) {
		Tupla t=Stream.iterate(Tupla.first(a,b,c,d),tu->tu.next()).filter(tu->tu.a()<3 && tu.b()<3).findFirst().get();
		
		return t.res()+t.c().toString();
	}
	
//	public static Map<Integer, List<String>> exam(Integer a, Integer b) {
//		return Stream.iterate(a, c -> c <= b, d -> d + a + d%b)
//		.filter(c -> c%10 != b%10).map(d -> "(" + d + ")")
//		.collect(Collectors.groupingBy(c -> c.length()-2));
//		}
//	
//	public static Map<Integer, List<String>> examIt(Integer a, Integer b) {
//		
//	}
	
	public static Integer feRecNoFinal(Integer a,Integer b,String c) {
		Integer res;
		if(a<5 && b<5) {
			res=c.length()+b;
		}else if(a<5 &&b>=5) {
			res=a*b+feRecNoFinal(a/2,b-3,"("+c+")");
		}else if(a>=5 &&b<=10) {
			res=a+b+feRecNoFinal(a/2,b-1,c+"a");
		}else{
			res=a+b+feRecNoFinal(a/2,b-2,c+"b");
		}
		return res;
	}
	
	public static Integer feRecFinal(Integer a,Integer b,String c) {
		return feRecFinal(a,b,c,0);
	}
	
	public static Integer feRecFinal(Integer a,Integer b,String c,Integer acum) {
		Integer res;
		if(a<5 && b<5) {
			res= acum+c.length()+b;
		}else if(a<5 &&b>=5) {
			res=feRecFinal(a/2,b-3,"("+c+")",acum+(a*b));
		}else if(a>=5 &&b<=10) {
			res=feRecFinal(a/2,b-1,c+"a",acum+(a+b));
		}else{
			res=feRecFinal(a/2,b-2,c+"b",acum+(a+b));
		}
		return res;
	}
	
	public static Integer feIt(Integer a,Integer b,String c) {
		Integer res=0;
		while(!((a<5 && b<5)))	{
			if(a<5 &&b>=5) {
				res=res+(a*b);
				a=a/2;
				b=b-3;
				c="("+c+")";
			}else if(a>=5 &&b<=10) {
				res=res+(a+b);
				a=a/2;
				b=b-1;
				c=c+"a";
			}else {
				res=res+(a+b);
				a=a/2;
				b=b-2;
				c=c+"b";
			}
		}
		res=res+c.length()+b;
		return res;
	}
	
	public static record Tuplasa(Integer a, Integer b, String c,Integer res) {
		
			public static Tuplasa of(Integer a, Integer b, String c,Integer res) {
			return new Tuplasa(a, b, c,res);
			}
			
			public static Tuplasa primer(Integer a, Integer b, String c) {
				 Tuplasa t=of(a,b,c,0);
				 return t;
				}
			
			public Tuplasa siguiente() {
				Tuplasa t=null;
				if(a<5 &&b>=5) {
					t=of(a/2,b-3,"("+c+")",res+(a*b));
				}else if(a>=5 &&b<=10) {
					t=of(a/2,b-1,c+"a",res+a+b);
				}else {
					t=of(a/2,b-2,c+"b",res+a+b);
				}
				return t;
				
			}	
	}
	
	public static Integer feFuncional(Integer a,Integer b,String c) {
		Tuplasa tupla=Stream.iterate(Tuplasa.primer(a,b,c), t->t.siguiente()).filter(t->t.a()<5 &&t.b()<5).findFirst().get();
		
		return tupla.res() + tupla.c().length() +tupla.b();
		
	}
	
	public static Map<Integer, Long> funcional(Integer a, Integer b, String c){
		return Stream.iterate(2*b, e -> e<a*c.length(), e -> e+b)
		.filter(e -> e%10!=0)
		.map(e -> c + "-" + e)
		.collect(Collectors.groupingBy(s -> s.length(),
		Collectors.counting()));
		}
	
	public static Map<Integer, Long> itera(Integer a, Integer b, String c){
		Map<Integer, Long> res= new HashMap<Integer, Long>();
		Integer e=2*b;
		while(e<a*(c.length())) {
			if(e%10!=0) {
				String s=c+"-"+e;
				if(res.containsKey(s.length())) { // esa wea de la s es la clave del mapa xd y el counting el valor porque es long y sale en lo del grouping by a la derecha
					res.put(s.length(), res.get(s.length()+1)); // actualizacion del valor si el mapa contiene a la clave
				}else {
					res.put(s.length(), 1L);// si no contiene a la clave o lo que sea se pone por defecto con el valor a 1
				}
			}
			e=e+b;
		}
		return res;
	}
	
	
	public static Map<String, Long> funcional(Integer a, Integer b, Integer c) {
		return Stream.iterate(a+b, e -> e<c, e -> e+a*b)
		.filter(e-> e%2==0).map(e -> "[" + e%10 + "]")
		.collect(Collectors.groupingBy(s -> s, Collectors.counting()));
		}
	
	public static Map<String, Long> iterativo(Integer a, Integer b, Integer c) {
		 Map<String, Long> res= new HashMap<String, Long>();
		 Integer e=a+b;
		 while(e<c) {
			 if(e%2==0) {
				 String s="[" + e%10 + "]";
				 if(res.containsKey(s)) {
					 res.put(s, res.get(s)+1);
				 }else {
					 res.put(s, 1L);
				 }
			 }
			 e=e+(a*b);
		 }
		 return res;
	}
	
	public static Map<String, Long> recFinal(Integer a, Integer b, Integer c) {
		 Map<String, Long> res= new HashMap<String, Long>();
		 Integer e=a+b;
		return recFinal(a,b,c,res,e);
	}
	
	public static Map<String, Long> recFinal(Integer a, Integer b, Integer c, Map<String, Long> res,Integer e) {
		if(e<c) {
			 if(e%2==0) {
				 String s="[" + e%10 + "]";
				 if(res.containsKey(s)) {
					 res.put(s, res.get(s)+1);
				 }else {
					 res.put(s, 1L);
				 }
			 }
			 res=recFinal(a,b,c,res,e+(a*b));
		 }
		 return res;
	}
	
	
	// divide y venceras
	
	public static Integer posMaxBitonica(List<Integer> dt) {
		Integer i=0;
		Integer j=dt.size();
		return posMaxBitonica(dt,i,j);
	}
	
	public static Integer posMaxBitonica(List<Integer> dt,Integer i,Integer j) {
		Integer res=0;
		if(j==i+1) {
			res=i;
		}else {
			Integer m=(i+j)/2;
			if(dt.get(m-1)<dt.get(m)) {
				res=posMaxBitonica(dt,m,j);
			}else {
				posMaxBitonica(dt,i,m);
			}
		}
		return res;
	}
	
	public static Boolean esEspCrecienteRecNoFinal(List<Integer> l,Integer i) {
		Boolean res;
		if(l.size()==i-1) {
			res=true;
		}else {
			res=l.get(i)< l.get(i+1) && (((l.get(i))%2==0) || (l.get((i+1))%2==0)) && esEspCrecienteRecNoFinal(l,i+1);
		}
		return res;
	}
	
	public static Boolean esEspCrecienteRecFinal(List<Integer> l,Integer i) {
		return esEspCrecienteRecFinal(l,i,true);
	}
	
	public static Boolean esEspCrecienteRecFinal(List<Integer> l,Integer i,Boolean res) {
		if(l.size()==i-1) {
			res=true;
		}else {
			res=l.get(i)< l.get(i+1) && (((l.get(i))%2==0) || (l.get((i+1))%2==0)) && esEspCrecienteRecNoFinal(l,i+1);
		}
		return res;
	}
	
	public static List<Integer> eliminaPar(List<Integer> l,Integer x ,Integer y){
		return eliminaPar(l,x,y,0);
	}
	
	public static List<Integer> eliminaPar(List<Integer> l,Integer x ,Integer y,Integer i){
		if(i<l.size()-1) {
			if(l.get(i)==x && l.get(i+1)==y) {
				l.remove(i);
				l.remove(i+1);
			}
			eliminaPar(l,x,y,i+1);
		}
		return l;
	}
	
	public static Integer productoExtraño(Integer a,Integer b) {
		return productoExtraño(a,b,0);
	}
	
	
	public static Integer productoExtraño(Integer a,Integer b,Integer acum) {
		if(a!=1) {
			if(b%2!=0) {
				acum=acum+b;
			}
			productoExtraño(a/2,b*2,acum);
		}
		return acum;
	}
	// fin divide y venceras
	
	public static Boolean cadenaCasoBase(Integer a,Integer b,Integer c) {
		Boolean caso1=a<3 || b<3 || c<3;
		Boolean caso2=(a<5 || (b<a && b<c) || c<5);
		return caso1 || caso2;
	}
	public static String resultadoCasoBase(Integer a,Integer b,Integer c) {
		String r="";
		if(a<3 || b<3 || c<3) {
			r=String.valueOf(a+b+c)+"y";
		}else if(a<5 || (b<a && b<c) || c<5) {
			r=String.valueOf(a*b*c)+"z";
	}
		return r;
	}
	
	public static String cadenaRecNoFinal(Integer a,Integer b,Integer c) {
		String res;
		if(a<3 || b<3 || c<3) {
			res=String.valueOf(a+b+c)+"y";
		}else if(a<5 || (b<a && b<c) || c<5) {
			res=String.valueOf(a*b*c)+"z";
		}else if(a%2==0 && b%2==0  && c%2==0 ) {
			res=cadenaRecNoFinal(a-1,b/2,c-3)+"+";
		}else {
			res=cadenaRecNoFinal(a-4,b/3,c-4)+"#";
		}
		return res;
	}
	
	public static String cadenaRecFinal(Integer a,Integer b,Integer c) {
		return cadenaRecFinal(a,b,c,"");
	}
	
	public static String cadenaRecFinal(Integer a,Integer b,Integer c,String acum) {
		if(a<3 || b<3 || c<3) {
			acum=String.valueOf(a+b+c)+"y";
		}else if(a<5 || (b<a && b<c) || c<5) {
			acum=String.valueOf(a*b*c)+"z";
		}else if(a%2==0 && b%2==0  && c%2==0 ) {
			acum=cadenaRecFinal(a-1,b/2,c-3,acum+"+");
		}else {
			acum=cadenaRecFinal(a-4,b/3,c-4,acum+"#");
		}
		return acum;
	}
	
	public static String cadenaIt(Integer a,Integer b,Integer c) {
		String res="";
		while(!(cadenaCasoBase(a,b,c))) {
			if(a%2==0 && b%2==0  && c%2==0) {
				a=a-1;
				b=b/2;
				c=c-3;
				res=res+"+";
			}else {
				a=a-4;
				b=b/3;
				c=c-4;
				res=res+"#";
			}
			
		}
		res=resultadoCasoBase(a, b, c)+res;
		return res;
	}
	
	
	public static record Tuple2(Integer a, Integer b, Integer c,String res) {
		
		public static Tuple2 of(Integer a, Integer b, Integer c,String res) {
		return new Tuple2(a, b, c,res);
		}
		public Boolean esCasoBase(){
			return Recursividad.cadenaCasoBase(a, b, c);
		}
		
		public static Tuple2 primer(Integer a, Integer b, Integer c) {
			Tuple2 t=of(a,b,c,"");
			 return t;
			}
		
		public Tuple2 siguiente() {
			Tuple2 t=null;
			if(a%2==0 && b%2==0  && c%2==0) {
				t=of(a-1,b/2,c-3,res+"+");
			}
			else {
				t=of(a-4,b/3,c-4,res+"#");
			}
			return t;
			
		}	
}
	
	public static String cadenaFuncional(Integer a,Integer b,Integer c) {
		Tuple2 tupla=Stream.iterate(Tuple2.primer(a, b, c), t->t.siguiente()).filter(p->p.esCasoBase()).findFirst().get();
		
		return resultadoCasoBase(tupla.a(), tupla.b(), tupla.c());
	}
	
	public static Boolean esProgGeomL(List<Integer> l) {
		Boolean res;
		if(l.size()<2) {
			res=false;
		}else {
			res=pg(l,l.get(1)/l.get(0));
		}
		return res;
	}
	
	public static Boolean pg(List<Integer> l,Integer r) {
		return pgi(l,r,l.size()-1);
	}
	
	public static Boolean pgi(List<Integer> l,Integer r,Integer i) {
		Boolean res;
		if(i==1) {
			res=true;
		}else {
			res=pgi(l,r,i-1) && (l.get(i)==(l.get(i-1)*r));
		}
		return res;
	}
	
//	public static Tuple monedaFalsa(List<Integer> mn) {
//		return mf(mn,0,mn.size());
//		}
//	
//		public static Tuple mf(List<Integer> mn, Integer i, Integer j) {
//		Tuple res = null;
//		if (j-i <= 3) {
//		res = casoBase(mn,i,j);
//		} else {
//			int k = (j-i)/3;
//			int p1 = pesada(mn,i,i+k,i+k,i+2*k);
//			int p2 = pesada(mn,i,i+k,i+2*k,i+3*k);
//		if (p1==0) {
//			res = mf(mn,i+2*k,j); // se busca peso distinto por la derecha
//		} else if (p2==0) {
//			res = mf(mn,i+k,i+2*k); // se busca peso distinto por la izqueirda
//		} else {
//			res = mf(mn,i,i+k); // se repite
//			}
//		}
//		return res;
//		}
		
		
	public static Long mistralIt(Integer n,Integer k) {
		Long acum=0L;
		Integer e= 1;
		while (e<k) {
			if(e%2==0) {
				Long t=(long) (n-e+1)/e;
				acum=acum+t;
			}
			e++;
		}
		return acum;
	}
	
	public static Long mistralRec(Integer n,Integer k) {
		Long acum=0L;
		Integer e= 1;
		return mistralRec(n,k,acum,e);
	}
	
	public static Long mistralRec(Integer n,Integer k,Long acum,Integer e) {
		if(e<k) {
			if(e%2==0) {
				Long t=(long) (n-e+1)/e;
				acum=mistralRec(n,k,acum+t,e+1);
			}else {
				acum=mistralRec(n,k,acum,e+1);
			}
		}
		return acum;
	}
	
	public static Boolean esAritmeticaIt(List<Integer> l) {
		Boolean res=true;
		if(l.size()>2) {
			Integer dif=l.get(1)-l.get(0);
			Integer i=2;
			while(i<l.size()-1 && res) {
				res=l.get(i+1)-l.get(i)==dif;
				i++;
			}
		}
		return res;
	}
	
	public static Boolean esAritmeticaRec(List<Integer> l) {
		return esAritmeticaRec(l,true);
	}
	
	public static Boolean esAritmeticaRec(List<Integer> l,Boolean res) {
		if(l.size()>2) {
			Integer dif=l.get(1)-l.get(0);
			Integer i=2;
			if(i<l.size()-1 && res) {
				res=l.get(i+1)-l.get(i)==dif;
				esAritmeticaRec(l,res);
			}
		}
		return res;
	}
	
	public static Map<Integer,List<String>> examIt(Integer a,Integer b){
		Integer e=a;
		Map<Integer,List<String>> res= new HashMap<Integer, List<String>>();
		while(e<=b) {
			if(e%10!=b%10) {
				String s="("+e+")";
				Integer k=s.length()-2;
				if(!res.containsKey(k)) {// si no esta actualiza, si esta pon una nueva!!!!!!!!
					res.get(k).add(s);
				}else {
					res.put(k, List.of(s));
				}
				
			}
			e+=a+e%b;
		}
		return res;
	}
	
	public static Map<Integer,List<String>> examRece(Integer a,Integer b){
		return examRece(a,b,a,new HashMap<>());
	}
	
	public static Map<Integer,List<String>> examRece(Integer a,Integer b,Integer e,Map<Integer,List<String>> res){
		if(e<=b) {
			if(e%10!=b%10) {
				String s="("+e+")";
				Integer k=s.length()-2;
				if(!res.containsKey(k)) {
					res.get(k).add(s);
				}else {
					res.put(k, List.of(s));
				}
				
			}
			e=e+a+e%b;
			examRece(a,b,e,res);
		}
		return res;
	}
	
	public static List<Integer> elPar(List<Integer> l,Integer x,Integer y){
		return elPar(l,x,y,0,l.size());
	}
	
	public static List<Integer> elPar(List<Integer> l,Integer x,Integer y,Integer i,Integer j){
		List<Integer> ac=l;
		if(j-1>=1) {
			Integer k= j-1/2;
			if(x==l.get(k)) {
				if(k+1<l.size() && y==l.get(k+1)) {
					ac.remove(k+1);
					ac.remove(k);
				}
			}else if(x<l.get(k)) {
				ac=elPar(l,x,y,i,k);
			}else {
				ac=elPar(l,x,y,k+1,j);
			}
		}
		return ac;
	}
	

	
	
	
	
	
	
	
	
	
}
	
	
	
	

