package addaRecursion;

import java.util.HashMap;
import java.util.Map;

public record EnteroCadena(Integer a,String s) {

	public static EnteroCadena of(Integer varA, String string) {
		return new EnteroCadena (varA,string);
	}
	

	
			
	
}
