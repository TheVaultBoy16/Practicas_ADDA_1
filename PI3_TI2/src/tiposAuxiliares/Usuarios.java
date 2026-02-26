package tiposAuxiliares;

import java.util.HashSet;
import java.util.Set;

public record Usuarios(String nombre,Double indiceActividad,Set<String> aficiones) {
	
	public static Usuarios ofFormat(String[] formato) { 
		String nombre = formato[0];
		Double indiceActividad = Double.parseDouble(formato[1]);
		Set<String> aficiones=parseaAficiones(formato[2]);
		return new Usuarios(nombre,indiceActividad,aficiones);
	}
	
	public static Set<String> parseaAficiones(String aficion){
		Set<String> aficiones= new HashSet<String>(); 
		String[] trozos =aficion.split(";");
		for(String s:trozos) {
			aficiones.add(s);
		}
		return aficiones;
	}
}
