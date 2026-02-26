package ejercicios;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import us.lsi.common.IntPair;
import us.lsi.common.Pair;
import us.lsi.streams.Stream2;

public class Ejercicio3 {
	
	public static void main(String[] args) {
		System.out.println(intercalaa("ficheros/PI1Ej3DatosEntrada1A.txt","ficheros/PI1Ej3DatosEntrada1B.txt"));
		System.out.println(intercalaRecu("ficheros/PI1Ej3DatosEntrada1A.txt","ficheros/PI1Ej3DatosEntrada1B.txt"));
		System.out.println(intercalaFuncional("ficheros/PI1Ej3DatosEntrada1A.txt","ficheros/PI1Ej3DatosEntrada1B.txt"));
	}
	
	public static List<String> intercalaa(String fileA,String fileB){
		List<String> res= new ArrayList<String>();
		Iterator<String> lineasA=Stream2.file(fileA).iterator();
		Iterator<String> lineasB=Stream2.file(fileB).iterator();
		Integer ia=0;
		Integer ja=cuentaLineas(fileA);
		Integer ib=0;
		Integer jb=cuentaLineas(fileB);
		Integer cont=0;
		while(ia<ja||ib<jb) {
			if(cont%2==0 &&ia<ja) {
				res.add(lineasA.next());
				if(ia<ja-1) {
					res.add(lineasA.next());
				}
				ia=ia+2;
			}else if(ib<jb) {
				res.add(lineasB.next());
				if(ib<jb-1) {
					res.add(lineasB.next());
				}
				ib=ib+2;
			}
			cont++;
		}
		return res;
	}
	
	private static Integer cuentaLineas(String file) {
		
		Long n= Stream2.file(file).count();
		
		return n.intValue();
	}
	
	
	
	public static List<String> intercalaRecu(String fileA,String fileB){
		List<String> res= new ArrayList<String>();
		Iterator<String> lineasA=Stream2.file(fileA).iterator();
		Iterator<String> lineasB=Stream2.file(fileB).iterator();
		Integer ia=0;
		Integer ja=cuentaLineas(fileA);
		Integer ib=0;
		Integer jb=cuentaLineas(fileB);
		Integer cont=0;
		return intercalaRecu(fileA,fileB,res,lineasA,lineasB,ia,ja,ib,jb,cont);
	}
	private static List<String> intercalaRecu(String fileA,String fileB,List<String> res,Iterator<String> lineasA,Iterator<String> lineasB,Integer ia,Integer ja,Integer ib,Integer jb,Integer cont){
		if(ia<ja||ib<jb) {
			if(cont%2==0 &&ia<ja) {
				res.add(lineasA.next());
				if(ia<ja-1) {
					res.add(lineasA.next());
				}
				ia=ia+2;
			}else if(ib<jb) {
				res.add(lineasB.next());
				if(ib<jb-1) {
					res.add(lineasB.next());
				}
				ib=ib+2;
			}
			res=intercalaRecu(fileA,fileB,res,lineasA,lineasB, ia, ja, ib, jb, cont+1);
			
		}
		return res;
	}
	
	private static record Tupla (String fileA,String fileB,List<String> res,Integer ia,Integer ja,Integer ib,Integer jb,Integer cont) {
		
		public static Tupla of(String fileA,String fileB,List<String> res,Integer ia,Integer ja,Integer ib,Integer jb,Integer cont) {
			return new Tupla(fileA,fileB,res,ia,ja,ib,jb,cont);
		}
		
		public static Tupla primero(String fileA,String fileB) {
			List<String> res= new ArrayList<String>();
			Iterator<String> lineasA=Stream2.file(fileA).iterator();
			Iterator<String> lineasB=Stream2.file(fileB).iterator();
			Integer ia=0;
			Integer ja=cuentaLineas(fileA);
			Integer ib=0;
			Integer jb=cuentaLineas(fileB);
			Integer cont=0;
			return Tupla.of(lineasA.next(), lineasB.next(), res,ia,ja,ib,jb,cont);
		}
		
		public Tupla siguiente() {
			Iterator<String> lineasA=Stream2.file(fileA).iterator();
			Iterator<String> lineasB=Stream2.file(fileB).iterator();
			Tupla t=null;
			if(cont%2==0 &&ia<ja) {
				res.add(lineasA.next());
				if(ia<ja-1) {
					res.add(lineasA.next());
				}
				t=of(fileA,fileB,res,ia+2,ja,ib,jb,cont+1);
			}else if(ib<jb) {
				res.add(lineasB.next());
				if(ib<jb-1) {
					res.add(lineasB.next());
				}
				t=of(fileA,fileB,res,ia,ja,ib+2,jb,cont+1);
			}
			return t;
		}
		
		
	}
	public static List<String> intercalaFuncional(String fileA,String fileB) {
		List<String> l= new ArrayList<String>();
		
		Tupla tu=Stream.iterate(Tupla.primero(fileA,fileB), t->t.siguiente())
				.filter(t->t.ia()<t.ja()||t.ib()<t.jb()).findFirst().get();
		
		l.addAll(tu.res());
		return l;
	}
}
