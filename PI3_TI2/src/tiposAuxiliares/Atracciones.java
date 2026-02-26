package tiposAuxiliares;



public record Atracciones(String nombre,Integer tiempoEsperaMedio,Double popularidad,Integer duracion) {
	
	
	public static Atracciones ofFormat(String[] formato) {
		String nombre=formato[0];
		Integer tiempoEsperaMedio = Integer.parseInt(formato[1]);		
		Double popularidad = Double.parseDouble(formato[2]);
		Integer duracion=Integer.parseInt(formato[3]);
		return new Atracciones(nombre,tiempoEsperaMedio,popularidad,duracion);
	}
	


}
