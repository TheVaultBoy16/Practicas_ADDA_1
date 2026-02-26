package tiposAuxiliares;



public record Relacion(Integer id,Double indiceInteraccion) {
	
	private static int num =0;
	
	public static Relacion ofFormat(String[] formato) {
		Double indiceInteraccion = Double.parseDouble(formato[2]);
		Integer id= num;
		num++;
		return new Relacion(id,indiceInteraccion);
	}
}
