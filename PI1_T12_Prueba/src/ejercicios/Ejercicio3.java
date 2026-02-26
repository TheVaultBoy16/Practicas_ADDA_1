package ejercicios;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import us.lsi.streams.Stream2;
public class Ejercicio3 {
	
	
	public static List<String> ejercicio3Iterativo(String fileA,String fileB,String fileC){
		List<String> res= new ArrayList<String>();
		Iterator<String> lineasA=Stream2.file(fileA).iterator();
		Iterator<String> lineasB=Stream2.file(fileB).iterator();
		Iterator<String> lineasC=Stream2.file(fileC).iterator();

		while(lineasA.hasNext()||lineasB.hasNext()||lineasC.hasNext()) {
				if(lineasA.hasNext()) {
					res.add(lineasA.next());
					if(lineasA.hasNext()) {
						res.add(lineasA.next());
					}
					if(lineasB.hasNext()) {
						res.add(lineasB.next());
						if(lineasB.hasNext()) {
							res.add(lineasB.next());
						}
					}
					if(lineasC.hasNext()) {
						res.add(lineasC.next());
						if(lineasC.hasNext()) {
							res.add(lineasC.next());
						}
					}
				}
				else if(lineasB.hasNext()) {
					res.add(lineasB.next());
					if(lineasB.hasNext()) {
						res.add(lineasB.next());
					}
					if(lineasC.hasNext()) {
						res.add(lineasC.next());
						if(lineasC.hasNext()) {
							res.add(lineasC.next());
						}
					}

			}
				else if(lineasC.hasNext()) {
					res.add(lineasC.next());
					if(lineasC.hasNext()) {
						res.add(lineasC.next());
					}
		  
				}
		}
		return res;
	}
	
	

	public static List<String> ejercicio3RecursivoFinal(String fileA,String fileB,String fileC){
		List<String> res= new ArrayList<String>();
		Iterator<String> lineasA=Stream2.file(fileA).iterator();
		Iterator<String> lineasB=Stream2.file(fileB).iterator();
		Iterator<String> lineasC=Stream2.file(fileC).iterator();
		Integer cont=0;
		return ejercicio3RecursivoFinal(fileA,fileB,res,lineasA,lineasB,lineasC,cont);
	}
	private static List<String> ejercicio3RecursivoFinal(String fileA,String fileB,List<String> res,Iterator<String> lineasA,Iterator<String> lineasB,Iterator<String> lineasC,Integer cont){
		if(lineasA.hasNext()||lineasB.hasNext()) {
			if(lineasA.hasNext()) {
				res.add(lineasA.next());
				if(lineasA.hasNext()) {
					res.add(lineasA.next());
				}
				if(lineasB.hasNext()) {
					res.add(lineasB.next());
					if(lineasB.hasNext()) {
						res.add(lineasB.next());
					}
				}
				if(lineasC.hasNext()) {
					res.add(lineasC.next());
					if(lineasC.hasNext()) {
						res.add(lineasC.next());
					}
				}
			}
			else if(lineasB.hasNext()) {
				res.add(lineasB.next());
				if(lineasB.hasNext()) {
					res.add(lineasB.next());
				}
				if(lineasC.hasNext()) {
					res.add(lineasC.next());
					if(lineasC.hasNext()) {
						res.add(lineasC.next());
					}
				}

		}
			else if(lineasC.hasNext()) {
				res.add(lineasC.next());
				if(lineasC.hasNext()) {
					res.add(lineasC.next());
				}
	  
			}
			ejercicio3RecursivoFinal(fileA,fileB,res,lineasA,lineasB,lineasC,cont);
			
		}
		return res;
	}
	
	private static record Tupla (Iterator<String> lineasA,Iterator<String> lineasB,Iterator<String> lineasC,List<String> res) {
		
		public static Tupla of(Iterator<String> lineasA,Iterator<String> lineasB,Iterator<String> lineasC,List<String> res) {
			return new Tupla(lineasA,lineasB,lineasC,res);
		}
		
		public static Tupla primero(String fileA,String fileB,String fileC) {
			List<String> res= new ArrayList<String>();
			Iterator<String> lineasA=Stream2.file(fileA).iterator();
			Iterator<String> lineasB=Stream2.file(fileB).iterator();
			Iterator<String> lineasC=Stream2.file(fileC).iterator();
			Tupla t=of(lineasA,lineasB,lineasC, res);
			return t;
		}
		
		public Tupla siguiente() {
			Tupla t=null;
			if(lineasA.hasNext()) {
				res.add(lineasA.next());
				if(lineasA.hasNext()) {
					res.add(lineasA.next());
				}
				if(lineasB.hasNext()) {
					res.add(lineasB.next());
					if(lineasB.hasNext()) {
						res.add(lineasB.next());
					}
				}
				if(lineasC.hasNext()) {
					res.add(lineasC.next());
					if(lineasC.hasNext()) {
						res.add(lineasC.next());
					}
				}
			}
			else if(lineasB.hasNext()) {
				res.add(lineasB.next());
				if(lineasB.hasNext()) {
					res.add(lineasB.next());
				}
				if(lineasC.hasNext()) {
					res.add(lineasC.next());
					if(lineasC.hasNext()) {
						res.add(lineasC.next());
					}
				}

		}
			else if(lineasC.hasNext()) {
				res.add(lineasC.next());
				if(lineasC.hasNext()) {
					res.add(lineasC.next());
				}
	  
			}
			t=of(lineasA,lineasB,lineasC, res);
			return t;
		}
		
		
	}
	public static List<String> ejercicio3Funcional(String fileA,String fileB,String fileC) {
		List<String> l= new ArrayList<String>();
		
		Tupla tu=Stream.iterate(Tupla.primero(fileA,fileB,fileC), t->t.siguiente())
				.filter(t->(!t.lineasA().hasNext())&&(!t.lineasB().hasNext())&&(!t.lineasC().hasNext()))
				.findFirst().get();
		
		l.addAll(tu.res());
		return l;
	}
}
