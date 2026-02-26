package ejemplos;

import java.util.stream.Stream;

public class Ejemplo2 {
	
	
	public static String f(Integer a,Integer b) {// es simple porque en cada iteracion hacemos solo una llamada recursiva, es no final porque cuando se vuelve para atras se va sumando
		
		String res="";
		String ba="";// acumulador
		while(!(a<5||b<5)) {
			ba=ba +String.valueOf(a+b);
			a=a/2;
			b=b-2;
		}
		res=ba+"("+String.valueOf(a*b)+")";
		return res;
		
	}
	
	public static String fRecFinal(Integer a,Integer b) {
		String res="";
		String ba=""; //acumulador!!!!
		res=fRecFinal(a,b,ba);
		return res;
	}
	
	private static String fRecFinal(Integer a, Integer b, String ba) {//hay que darle la vuelta para que sea final,c'(e,b)= acumulador-operacion-e
		String res="";
		if(a<5||b<5) {
			res= ba+"("+ String.valueOf(a*b)+ ")";
		}else {
			ba=ba+ String.valueOf(a+b);
			res=fRecFinal(a/2, b-2, ba);
			
		}
		return res;
	}

	public static String fRecNoFinal(Integer a,Integer b) {//c(e,b)=e-operacion-acumulador
		String res;//String res="";
		if(a<5||b<5) {
			res="("+String.valueOf(a*b)+")";//String.valueOf(a*b)
		}else {
			res=String.valueOf(a+b)+fRecNoFinal(a/2, b-2);//String.valueOf(a+b)
		}
		return res;
	}
	
	/*
	 Otra forma: String.format("(%d)",a*b) el d es para enteros, se puede seguir metiendo variables
	 */

	
	private static record Tupla(Integer a,Integer b,String ba) {
		
		public static Tupla of(Integer a,Integer b,String ba) {
			return new Tupla(a,b,ba);//constructor
		}
		
		public static Tupla first(Integer a ,Integer b) {//valor inicial de la secuencia
			String ba="";
			Tupla t=of(a,b,ba);
			return t;
		}
		
		public Tupla next() {
			return of(a/2,b-2,ba+String.valueOf(a+b));
		}
		//Opcional luego abajo se pondria .filter(t->t.esCasoBase())
		public Boolean esCasoBase() {
			return(a<5||b<5);
		}
	}
	public static String fFuncional(Integer a,Integer b) {
		String r="";
		Tupla tba=Stream.iterate(Tupla.first(a, b), t->t.next())
		.filter(t->t.a()<5||t.b()<5).findFirst().get();// el primero que cumple el caso base
	
		r=tba.ba()+"("+ String.valueOf(tba.a()*tba.b())+ ")";// lo mismo que arriba pero cambiando por tupla
		return r;
	}
	
	

}
