package addaRecursion;

public class SumaDigitos {

	public static void main(String[] args) {
		System.out.println(sumaDigitosRecuersivo(3528));
		System.out.println(probasa(1));

	}
	
	public static Integer probasa(Integer n) {
		Integer res= n==1 ? n+1 :n+2;
		return res;
	}
	
	public static Integer sumaDigitosImperativo(Integer n) {
		Integer suma=0;
		Integer resto=0;
		while(n!=0) {
			resto=n%10;
			n=n/10;
			suma=suma+resto;
		}
		return suma;
	}
	
	public static Integer sumaDigitosRecuersivo(Integer n) {
		Integer suma=0;
		Integer resto=0;
		suma=sumaDigitosRecuersivo(n,suma,resto);
		return suma;
	}
	private static Integer sumaDigitosRecuersivo(Integer n,Integer suma,Integer resto) {
		if(n!=0) {
			resto=n%10;
			suma=sumaDigitosRecuersivo(n/10, suma+resto, resto);
		}
		return suma;
		
		
	}
	
	
}


