package ejercicios;

import java.math.BigInteger;



public class Ejercicio1 {
	
	
	public static void main(String[] args) {
		System.out.println(Ejercicio1R(40));
		System.out.println(Ejercicio1RB(40));
	}
	
	public static Double Ejercicio1R(Integer a) {
		Double d=null;
		if(a<25) {
			d=10.;
		}
		else {

			d=Math.sqrt(3*a)*Ejercicio1R(a-3);
		}
		
		return d;
		
	}
	
	
	
	public static Double Ejercicio1It(Integer a) {
		Double d=10.;
		while(a>=6) {
				d=Math.pow(a, 3)*d;
				a--;
		}
		return d;
		
	}
	
	
	
	public static BigInteger Ejercicio1RB(Integer a) {
		BigInteger d=null;
		BigInteger aB= new BigInteger(a.toString());
		if(a<25) {
			d=new BigInteger(a.toString());
		}
		else {
			d= ((aB.add((BigInteger.TWO).negate())).sqrt()).multiply(Ejercicio1RB(a-3));
		}
		
		return d;
		
	}
	
	public static BigInteger Ejercicio1ItB(Integer a) {
		BigInteger d=BigInteger.TEN;
		
		while(a>=6) {
			BigInteger aB= new BigInteger(a.toString());
				d=aB.pow(3).multiply(d);
				a--;
		}
		return d;
		
	}

}
