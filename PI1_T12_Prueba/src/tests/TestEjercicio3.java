package tests;



import ejercicios.Ejercicio3;


public class TestEjercicio3 {

	public static void main(String[] args) {
		
		String file1A="ficheros/PI1Ej3DatosEntrada1A.txt";
		String file1B="ficheros/PI1Ej3DatosEntrada1B.txt";
		String file2A="ficheros/PI1Ej3DatosEntrada2A.txt";
		String file2B="ficheros/PI1Ej3DatosEntrada2B.txt";
		String file3A="ficheros/PI1Ej3DatosEntrada3A.txt";
		String file3B="ficheros/PI1Ej3DatosEntrada3B.txt";
		

		
		System.out.println("Casos para el primer par de ficheros: "+
							"\n Iterativo: "+Ejercicio3.ejercicio3Iterativo(file1A, file1B,file2A)+
							"\n Recursivo final: "+Ejercicio3.ejercicio3RecursivoFinal(file1A, file1B,file2A)+
							"\n Funcional: "+Ejercicio3.ejercicio3Funcional(file1A, file1B,file2A));
		
		
//		System.out.println("Casos para el segundo par de ficheros: "+
//				"\n Iterativo: "+Ejercicio3.ejercicio3Iterativo(file2A, file2B)+
//				"\n Recursivo final: "+Ejercicio3.ejercicio3RecursivoFinal(file2A, file2B)+
//				"\n Funcional: "+Ejercicio3.ejercicio3Funcional(file2A, file2B));
//		
//		System.out.println("Casos para el ultimo par de ficheros: "+
//				"\n Iterativo: "+Ejercicio3.ejercicio3Iterativo(file3A, file3B)+
//				"\n Recursivo final: "+Ejercicio3.ejercicio3RecursivoFinal(file3A, file3B)+
//				"\n Funcional: "+Ejercicio3.ejercicio3Funcional(file3A, file3B));
		
	}
		

}
