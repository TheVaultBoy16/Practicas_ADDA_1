package ejemplos;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

import ejercicios.Tuple2;

public class Ejemplo3 {
	
	
	public static Integer gSinMemoria(Integer a,Integer b) {
		Integer r=null;
		if(a<2 || b<2) {
			r=(a*a)+b;
		}else {
			r=gSinMemoria(a/2, b-1)+gSinMemoria(a/3, b-2);
		}
		return r;
	}
	
	public static Integer gMemoria(Integer a,Integer b) {
		return gMemoria(new HashMap<>(),a,b);
	}
	
	private static Integer gMemoria(Map<Tuple2,Integer> m,Integer a,Integer b) {
		Integer r=null;
		if(m.containsKey(Tuple2.of(a, b))) {
			r=m.get(Tuple2.of(a, b));
		}else if(a<2 || b<2) {
			r=(a*a)+b;
			m.put(Tuple2.of(a, b), r);
		}else {
			r=gMemoria(a/2, b-1)+gMemoria(a/3, b-2);
			m.put(Tuple2.of(a, b), r);
		}
		return r;
	}
	public static Integer gImperativo(Integer a,Integer b) {
		Integer [][] m= {};
		Integer r=null;
		for(int i=0;i<=a;i++) {
			for(int j=0;j<=b;j++) {
				if(a<2 || b<2) {
					r=(a*a)+b;
				}
				else {
					r=m[a/2][b-1]+
					  m[a/3][b-2];
				}
				m[i][j]=r;
			}
		}
		return m[a][b];
	}
	
	

}
