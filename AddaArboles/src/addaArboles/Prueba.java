package addaArboles;

import java.util.ArrayList;
import java.util.List;

public class Prueba {

	public static void main(String[] args) {
		System.out.println(añadeFor(List.of(0,1,2,3,4,5,6)));

	}
	
	public static List<Integer> añadeFor(List<Integer> l){
		
		List<Integer> res= new ArrayList<Integer>();
		Integer num=3;
		for(Integer n:l) {
			if(num>0) {
				res.add(n);
				num--;
			}
		}
		return res;
		
	}

}
