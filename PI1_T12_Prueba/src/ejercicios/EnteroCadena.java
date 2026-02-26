package ejercicios;

import java.util.HashMap;
import java.util.Map;

public record EnteroCadena(Integer a,String s) {

	public static EnteroCadena of(Integer varA, String string) {
		return new EnteroCadena (varA,string);
	}
	

	
//	public static String add(Integer varA, String string) {
//		Map<Integer,String> elements=new HashMap<Integer,String>();
//		String res=elements.put(varA,string);
//		return res ;
//	}
			
	
}
