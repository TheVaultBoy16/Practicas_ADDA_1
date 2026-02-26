package ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;


public class Ejercicio2 {
	
	public static List<Integer> ejercicio2RecNoFinal(Integer a,Integer b) {
			List<Integer> res;
			if(a<2 || b<2) {
				res= new ArrayList<Integer>();
				res.add(a*b);
			}else if(a>b) {
				res=ejercicio2RecNoFinal(a%b, b-1);
				res.add(a);
			}else {
				res=ejercicio2RecNoFinal(a-2, b/2);
				res.add(b);
			}
			
			return res;
		}
		
	public static List<Integer> ejercicio2It(Integer a,Integer b){
			List<Integer> res= new ArrayList<Integer>();
			while(!(a<2|| b<2)) {
				if(a>b) {
					res.add(0,a);
					a=a%b;
					b=b-1;
				}else {
					res.add(0,b);
					a=a-2;
					b=b/2;
				}
			}
			res.add(0,a*b);
			return res;
		}
	
	public static List<Integer> ejercicio2RecFinal(Integer a,Integer b){
			List<Integer> res= new ArrayList<Integer>();
			return ejercicio2RecFinal(a,b,res);
		}
		
	private static List<Integer> ejercicio2RecFinal(Integer a,Integer b,List<Integer> res){
			if(a<2 || b<2) {
				res.add(0,a*b);
			}else if(a>b) {
				res.add(0,a);
				res=ejercicio2RecFinal(a%b, b-1,res);
			}else {
				res.add(0,b);
				res=ejercicio2RecFinal(a-2, b/2,res);
			}
			return res;
		}
		
	private static record Tupla(Integer a,Integer b,List<Integer> res) {
			
			public static Tupla of(Integer a,Integer b,List<Integer> res) {
				return new Tupla(a,b,res);
			}
			
			public static Tupla primera(Integer a ,Integer b) {
				List<Integer> res = new ArrayList<Integer>();
				Tupla t=of(a,b,res);
				return t;
			}
			
			public Tupla siguiente() {
				Tupla t=null;
				if(a>b) {
					res.add(0,a);
					t= of(a%b,b-1,res);
				}else {
					res.add(0,b);
					t= of(a-2,b/2,res);
				}
				return t;

			}
			
		}
	
	public static List<Integer> ejercicio2Funcional(Integer a,Integer b) {
		List<Integer> rese = new ArrayList<Integer>();
		Tupla tu=Stream.iterate(Tupla.primera(a, b), t->t.siguiente())
				.filter(t->t.a()<2 ||t.b()<2)
				.findFirst().get();
		
		rese.addAll(tu.res());
		rese.add(0,tu.a()*tu.b());
		return rese;
	}

}
