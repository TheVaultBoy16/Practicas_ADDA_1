package ejercicios;

import java.util.HashMap;
import java.util.Map;


public class Ejercicio4 {
	
	public static String ejercicio4SinMemoria(Integer a,Integer b) {
		String r=null;
		if(a<=4) {
			r=a.toString()+"."+b.toString();		
		}else if(b<=4) {
			r=b.toString()+"-"+a.toString();
		}else {
			r= ejercicio4SinMemoria(a/2,b-2)+","+ejercicio4SinMemoria(a-2,b/2) +","+ejercicio4SinMemoria(a-1,b-1);
		}
		return r;
	}
	
	public static String ejercicio4Memoria(Integer a,Integer b) {
		return ejercicio4Memoria(a, b, new HashMap<>());
	}
	
	private static String ejercicio4Memoria(Integer a,Integer b,Map<Tuple,String> m) {
		String r =null;
		if(m.containsKey(Tuple.of(a, b))) {
			r=m.get(Tuple.of(a, b));
		}else if(a<=4) {
			r=a.toString()+"."+b.toString();
			m.put(Tuple.of(a, b), r);
		}else if(b<=4) {
			r=b.toString()+"-"+a.toString();
			m.put(Tuple.of(a, b), r);
		}else {
			r= ejercicio4Memoria(a/2,b-2)+","+ejercicio4Memoria(a-2,b/2) +","+ejercicio4Memoria(a-1,b-1);
			m.put(Tuple.of(a, b), r);
		}
		return r;
	}
	
	public static String ejercicio4Imperativo(Integer a,Integer b) {
		String [][] m= {};
		String r=null;
		for(int i=0;i<=a;i++) {
			for(int j=0;j<=b;j++) {
				if(a<=4) {
					r=a.toString()+"."+b.toString();
				}else if(b<=4) {
					r=b.toString()+"-"+a.toString();
				}else {
					r=m[a/2][b-2]+
					  m[a-2][b/2]+
					  m[a-1][b-1];
				}
				m[i][j]=r;
			}
		}
		return m[a][b];
	}
	
	public record Tuple(Integer n,Integer k) {
		
		public static Tuple of(Integer n,Integer k) {
			return new Tuple (n,k);
		}
		

}

}
