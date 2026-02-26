package ejemplos;


import java.util.HashMap;
import java.util.Map;

import ejercicios.Tuple2;

public class Ejemplo3 {
	
	
	public static Integer gSinMemoria(Integer a,Integer b) {
		Integer r=null;
		if(a<2 || b<2) {
			r=(a*a)+b;
		}else {
			r=gSinMemoria(a/2, b-1)+gSinMemoria(a/3, b-2);//me quedo con la parte entera de la division(suelo)
		} 
		return r;
	}
	
	public static Integer gMemoria(Integer a,Integer b) {
		return gMemoria(new HashMap<>(),a,b);
	}
	
	private static Integer gMemoria(Map<Tuple2,Integer> m,Integer a,Integer b) {
		Integer r=null;
		if(m.containsKey(Tuple2.of(a, b))) {//se puede usar intpari.of(a,b) en vez de tupla creada mia
			r=m.get(Tuple2.of(a, b));
		}else if(a<2 || b<2) {
			r=(a*a)+b;
			//m.put(Tuple2.of(a, b), r);
		}else {
			r=gMemoria(m,a/2, b-1)+gMemoria(m,a/3, b-2);// la maestra declara el mapa al final creo que no pasa nada
			//m.put(Tuple2.of(a, b), r);
		}
		m.put(Tuple2.of(a, b), r);//se puede hacer esto mejor en vez ponerlo 2 veces y tambien declarar antes la clave
		return r;
	}
	public static Integer gImperativo(Integer a,Integer b) {
		Map<Tuple2,Integer> m= new HashMap<Tuple2,Integer>();
		Integer r=null;
		for(int i=0;i<=a;i++) {
			for(int j=0;j<=b;j++) {
				if(i<2 || j<2) {
					r=(i*i)+j;
				}
				else {
					r=m.get(Tuple2.of(i/2, j-1))+m.get(Tuple2.of(i/3, j-2));
				}
				m.put(Tuple2.of(i, j), r);
			}
		}
		return m.get(Tuple2.of(a, b));
	}
	
	

}
