package ejercicios;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import us.lsi.streams.Stream2;
public class Ejercicio3 {
	
	
	public static List<String> ejercicio3Iterativo(String fileA,String fileB){
		List<String> res= new ArrayList<String>();
		Iterator<String> lineasA=Stream2.file(fileA).iterator();
		Iterator<String> lineasB=Stream2.file(fileB).iterator();
		Integer cont=0;
		while(lineasA.hasNext()||lineasB.hasNext()) {
			if(cont%2==0&&lineasA.hasNext()) {
				res.add(lineasA.next());
				if(lineasA.hasNext()) {
					res.add(lineasA.next());
				}
			}else if(lineasB.hasNext()) {
				res.add(lineasB.next());
				if(lineasB.hasNext()) {
					res.add(lineasB.next());
				}
			}
			cont++;
		}
		return res;
	}
	
	

	public static List<String> ejercicio3RecursivoFinal(String fileA,String fileB){
		List<String> res= new ArrayList<String>();
		Iterator<String> lineasA=Stream2.file(fileA).iterator();
		Iterator<String> lineasB=Stream2.file(fileB).iterator();
		Integer cont=0;
		return ejercicio3RecursivoFinal(fileA,fileB,res,lineasA,lineasB,cont);
	}
	private static List<String> ejercicio3RecursivoFinal(String fileA,String fileB,List<String> res,Iterator<String> lineasA,Iterator<String> lineasB,Integer cont){
		if(lineasA.hasNext()||lineasB.hasNext()) {
			if(cont%2==0&&lineasA.hasNext()) {
				res.add(lineasA.next());
				if(lineasA.hasNext()) {
					res.add(lineasA.next());
				}
			}else if(lineasB.hasNext()) {
				res.add(lineasB.next());
				if(lineasB.hasNext()) {
					res.add(lineasB.next());
				}
			}
			res=ejercicio3RecursivoFinal(fileA,fileB,res,lineasA,lineasB, cont+1);
			
		}
		return res;
	}
	
	private static record Tupla (Iterator<String> lineasA,Iterator<String> lineasB,List<String> res,Integer cont) {
		
		public static Tupla of(Iterator<String> lineasA,Iterator<String> lineasB,List<String> res,Integer cont) {
			return new Tupla(lineasA,lineasB,res,cont);
		}
		
		public static Tupla primero(String fileA,String fileB) {
			List<String> res= new ArrayList<String>();
			Iterator<String> lineasA=Stream2.file(fileA).iterator();
			Iterator<String> lineasB=Stream2.file(fileB).iterator();
			Integer cont=0;
			Tupla t=of(lineasA,lineasB, res,cont);
			return t;
		}
		
		public Tupla siguiente() {
			Tupla t=null;
			if(cont%2==0&&lineasA.hasNext()) {
				res.add(lineasA.next());
				if(lineasA.hasNext()) {
					res.add(lineasA.next());
				}
			}else if(lineasB.hasNext()) {
				res.add(lineasB.next());
				if(lineasB.hasNext()) {
					res.add(lineasB.next());
				}
				
			}
			t=of(lineasA,lineasB, res,cont+1);
			return t;
		}
		
		
	}
	public static List<String> ejercicio3Funcional(String fileA,String fileB) {
		List<String> l= new ArrayList<String>();
		
		Tupla tu=Stream.iterate(Tupla.primero(fileA,fileB), t->t.siguiente())
				.filter(t->(!t.lineasA().hasNext())&&(!t.lineasB().hasNext()))
				.findFirst().get();
		
		l.addAll(tu.res());
		return l;
	}
}
