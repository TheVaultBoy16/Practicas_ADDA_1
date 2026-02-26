package tiposAuxiliares;

public record Vecindad(Integer id,Double distancia,Double tiempoMedioRecorrerla) {
	
	private static int num =0;
	
	public static Vecindad ofFormat(String[] formato) {
		Double distancia = Double.parseDouble(formato[2]);	
		Double tiempoMedioRecorrerla = Double.parseDouble(formato[3]);
		Integer id=num;
		num++;
		return new Vecindad(id,distancia,tiempoMedioRecorrerla);
	}

}
