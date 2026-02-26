package addaRecursion;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import us.lsi.common.IntPair;
import us.lsi.math.Math2;


public class PruebaPractica {

	public static void main(String[] args) {
//		System.out.println(ejercicio1(26,89));
//		System.out.println(ejercicio1It(26, 89));
//		System.out.println(ejercicio1Recu(26, 89));
//		System.out.println(g(10,6));
//		System.out.println(gMemoria(10,6));
//		System.out.println(gImperativo(10,6));
//		System.out.println(intercala(List.of("1","2","3","4","5","6","7","8","9","10","l","f","g"), List.of("10","9","8","7","6","5","4","3","2","1")));
//		System.out.println(intercalaRecu(List.of("1","2","3","4","5","6","7","8","9","10","l","f","g"), List.of("10","9","8","7","6","5","4","3","2","1")));
//		System.out.println(intercala());
//		System.out.println(intercalaRecu());
//		System.out.println(fRecNo(93,24));
//		System.out.println(f(93,24));
//		System.out.println(fRecu(93, 24));

	}
	//Ejercicio 1
	public static String ejercicio1 (Integer varA, Integer varB) {//vale creo que lo que hace es ir de a a b de 3 en 3 pero la ultima no la hace
		UnaryOperator<EnteroCadena> nx = elem ->
		{
		return EnteroCadena.of(elem.a()+3,
						elem.a()%2==0?elem.a()+"*":elem.a()+"!");
			};
			return Stream
					.iterate(EnteroCadena.of(varA,"A"), elem -> elem.a() < varB, nx)//.a() y .s() son para referirse al entero o a la cadena del enterocadena
 					.filter(elem -> elem.a()%10 != 0)
					.map(elem -> elem.s())// se queda solo con las cadenas
					.collect(Collectors.joining("-"));
		}
	
	
	public static String ejercicio1It(Integer varA, Integer varB) {
		EnteroCadena c=(EnteroCadena.of(varA, null));
		String acum="A";
		while(c.a()+3<varB) {
			if((c.a()+3)%10!=0) {
				acum+="-"+((c.a()%2==0)?c.a()+"*":c.a()+"!");
			}
			 c=EnteroCadena.of(c.a()+3, acum);
		}
		return acum;
	}
	
	public static String ejercicio1Recu(Integer varA, Integer varB) {
		EnteroCadena c=(EnteroCadena.of(varA, null));
		String acum="A";
		return ejercicio1Recu(varA, varB,c,acum);
	}
	
	private static String ejercicio1Recu(Integer varA, Integer varB,EnteroCadena c,String acum) {
		if(c.a()+3<varB) {
			if((c.a()+3)%10!=0) {
				acum+="-"+((c.a()%2==0)?c.a()+"*":c.a()+"!");
			}
			 ejercicio1Recu(varA,varB,EnteroCadena.of(c.a()+3, acum),acum);
		}
		return acum;
	}
	
	
	
	
	
	//Ejercicio 2
	
	public static List<Integer> fRecNo(Integer a,Integer b) {
		List<Integer> res;
		if(a<2 || b<2) {
			res= new ArrayList<Integer>();
			res.add(a*b);
		}else if(a>b) {
			res=fRecNo(a%b, b-1);
			res.add(a);
		}else {
			res=fRecNo(a-2, b/2);
			res.add(b);
		}
		
		return res;
	}
	
	public static List<Integer> f(Integer a,Integer b){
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
	public static List<Integer> fRecu(Integer a,Integer b){
		List<Integer> res= new ArrayList<Integer>();
		return fRecu(a,b,res);
	}
	
	private static List<Integer> fRecu(Integer a,Integer b,List<Integer> res){
		if(a<2 || b<2) {
			res.add(0,a*b);
		}else if(a>b) {
			res.add(0,a);
			res=fRecu(a%b, b-1,res);
		}else {
			res.add(0,b);
			res=fRecu(a-2, b/2,res);
		}
		return res;
	}
	
	
//	public static List<Integer> fFuncional(Integer a,Integer b){
//		
//	}
	
	//Ejercicio 3
	
	
	public static List<String> leerTxtA(String ruta) {
		List<String> res= new ArrayList<String>();
		try {
			List<String> lineas=Files.readAllLines(Paths.get(ruta));
			for (String linea: lineas) {
				res.add(linea);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public static List<String> leerTxtB(String ruta) {
		List<String> res= new ArrayList<String>();
		try {
			List<String> lineas=Files.readAllLines(Paths.get(ruta));
			for (String linea: lineas) {
				res.add(linea);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public static List<String> intercala(){
		List<String> res= new ArrayList<String>();
		Integer ia=0;
		Integer ja=leerTxtA("data/PI1Ej3DatosEntrada1A.txt").size();
		Integer ib=0;
		Integer jb=leerTxtB("data/PI1Ej3DatosEntrada1B.txt").size();
		Integer cont=0;
		while(ia<ja||ib<jb) {
			if(cont%2==0 &&ia<ja) {
				res.add(leerTxtA("data/PI1Ej3DatosEntrada1A.txt").get(ia));
				if(ia<ja-1) {
					res.add(leerTxtA("data/PI1Ej3DatosEntrada1A.txt").get(ia+1));
				}
				ia=ia+2;
			}else if(ib<jb) {
				res.add(leerTxtB("data/PI1Ej3DatosEntrada1B.txt").get(ib));
				if(ib<jb-1) {
					res.add(leerTxtB("data/PI1Ej3DatosEntrada1B.txt").get(ib+1));
				}
				ib=ib+2;
			}
			cont++;
		}
		return res;
	}
	
	public static List<String> intercalaRecu(){
		List<String> res= new ArrayList<String>();
		Integer ia=0;
		Integer ja=leerTxtA("data/PI1Ej3DatosEntrada1A.txt").size();
		Integer ib=0;
		Integer jb=leerTxtB("data/PI1Ej3DatosEntrada1B.txt").size();
		Integer cont=0;
		return intercalaRecu(res,ia,ja,ib,jb,cont);
	}
	private static List<String> intercalaRecu(List<String> res,Integer ia,Integer ja,Integer ib,Integer jb,Integer cont){
		if(ia<ja||ib<jb) {
			if(cont%2==0 &&ia<ja) {
				res.add(leerTxtA("data/PI1Ej3DatosEntrada1A.txt").get(ia));
				if(ia<ja-1) {
					res.add(leerTxtA("data/PI1Ej3DatosEntrada1A.txt").get(ia+1));
				}
				ia=ia+2;
			}else if(ib<jb) {
				res.add(leerTxtB("data/PI1Ej3DatosEntrada1B.txt").get(ib));
				if(ib<jb-1) {
					res.add(leerTxtB("data/PI1Ej3DatosEntrada1B.txt").get(ib+1));
				}
				ib=ib+2;
			}
			res=intercalaRecu(res, ia, ja, ib, jb, cont+1);
			
		}
		return res;
	}
//	public static List<String> intercalaFuncional(List<String> a,List<String>b){
//		
//		return Stream.iterate(0, x->x<a.size(), x->x+2).toList();
//	}
	
	
	
	
	//Ejercicio 4
	
	public static String g(Integer a,Integer b) {
		String r=null;
		if(a<=4) {
			r=a.toString()+"."+b.toString();		
		}else if(b<=4) {
			r=b.toString()+"-"+a.toString();
		}else {
			r= g(a/2,b-2)+","+g(a-2,b/2) +","+g(a-1,b-1);
		}
		return r;
	}
	
	public static String gMemoria(Integer a,Integer b) {
		return gMemoria(a, b, new HashMap<>());
	}
	
	public static String gMemoria(Integer a,Integer b,Map<Tuple2,String> m) {
		String r =null;
		if(m.containsKey(Tuple2.of(a, b))) {
			r=m.get(Tuple2.of(a, b));
		}else if(a<=4) {
			r=a.toString()+"."+b.toString();
			m.put(Tuple2.of(a, b), r);
		}else if(b<=4) {
			r=b.toString()+"-"+a.toString();
			m.put(Tuple2.of(a, b), r);
		}else {
			r= g(a/2,b-2)+","+g(a-2,b/2) +","+g(a-1,b-1);
			m.put(Tuple2.of(a, b), r);
		}
		return r;
	}
	
	public static String gImperativo(Integer a,Integer b) {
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
	
//	public static void testPrimos() {
//		Random rnd= new Random(123456789);
//		
//		IntPair e0=IntPair.of(0,rnd.nextInt(2,1000));
//		
//		Long numPrimos=Stream.iterate(e0, e->e.first()<20,e->IntPair.of(e.first())+1,rnd.nextInt(2,1000))
//				.mapToInt(e->e.second()).filter(Math2::esPrimo).count();//poner peeks despues de cada punto y probar
//		
//	}
//	
	
	
	
	
	
	
		

}
