package ejercicios;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;



public class Ejercicio1 {
	
	public static String ejercicio1Funcional (Integer varA, Integer varB) {
		UnaryOperator<EnteroCadena> nx = elem ->
		{
		return EnteroCadena.of(elem.a()+3,
						elem.a()%2==0?elem.a()+"*":elem.a()+"!");
			};
			return Stream
					.iterate(EnteroCadena.of(varA,"A"), elem -> elem.a() < varB, nx)
 					.filter(elem -> elem.a()%10 != 0)
					.map(elem -> elem.s())
					.collect(Collectors.joining("-"));
		}
	
	public static String ejercicio1It(Integer varA, Integer varB) {
		EnteroCadena c=(EnteroCadena.of(varA, "A"));
		List<String> res= new ArrayList<String>();
		while(varA<varB) {
			if(varA%10!=0) {
				res.add(c.s());
				c=EnteroCadena.of(varA,varA%2==0?varA+"*":varA+"!");
			}else {
				c=EnteroCadena.of(varA,varA%2==0?varA+"*":varA+"!");
				res.add(c.s());
				varA=varA+3;
				c=EnteroCadena.of(varA,varA%2==0?varA+"*":varA+"!");
			}
			varA=varA+3;
		}
		return String.join("-", res);
	}
	
	public static String ejercicio1RecuFinal(Integer varA, Integer varB) {
		EnteroCadena c=(EnteroCadena.of(varA, "A"));
		List<String> res= new ArrayList<String>();
		return ejercicio1RecuFinal(varA, varB,c,res);
	}
	
	private static String ejercicio1RecuFinal(Integer varA, Integer varB,EnteroCadena c,List<String> res) {
		if(varA<varB) {
			if(varA%10!=0) {
				res.add(c.s());
				c=EnteroCadena.of(varA,varA%2==0?varA+"*":varA+"!");
			}else {
				c=EnteroCadena.of(varA,varA%2==0?varA+"*":varA+"!");
				res.add(c.s());
				varA=varA+3;
				c=EnteroCadena.of(varA,varA%2==0?varA+"*":varA+"!");
			}
			ejercicio1RecuFinal(varA+3, varB, c, res);
		}
		return String.join("-", res);
	}
	
	private static record EnteroCadena(Integer a,String s) {

		public static EnteroCadena of(Integer varA, String string) {
			return new EnteroCadena (varA,string);
		}

	}
	
	
}