package tiposAuxiliares;


public record TareaRelacion(String numRelacion) {
	
	
	private static int num =0;
	
	public static TareaRelacion ofFormat(String[] v) {
		String numRelacion="Relacion-"+num;
		num++;
		return new TareaRelacion(numRelacion);
		
	}

}
