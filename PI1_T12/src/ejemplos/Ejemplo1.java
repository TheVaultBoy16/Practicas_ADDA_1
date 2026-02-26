package ejemplos;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import us.lsi.geometria.Cuadrante;
import us.lsi.geometria.Punto2D;
// control+mayus+o se importa todo del tiri pero cuidao que se importe bien y no de otro lado
public class Ejemplo1 {
	
	public static Map<Cuadrante, Double> ejemplo1Funcional (List<Punto2D> ls) {
		return ls.stream()
		.collect(Collectors.groupingBy(Punto2D::cuadrante,
		Collectors.reducing
		(0., p -> p.x(), (x1, x2) -> x1 + x2)));//dos elementos que voy sumando
		}
	
	
	public static Map<Cuadrante, Double> ejemplo1 (List<Punto2D> ls){
		Integer i=0;
		Map<Cuadrante, Double> b= new HashMap<Cuadrante, Double>();
		while(i<ls.size()) {
			Punto2D p=ls.get(i);//cojo el punto de i
			Cuadrante c=p.cuadrante();//obtengo su cuadrante
			if(b.containsKey(c)) {
				b.put(c, b.get(c)+p.x());//meto el cuadrante del punto y lo sumo con la coordenada x
			}else {
				b.put(c, p.x());//si no meto el cuadrante y la coordenada x
			}
			i++;
		}
		return b;
	}
	
	public static Map<Cuadrante, Double> ejemplo1Recu (List<Punto2D> ls){
		Integer i=0;
		Map<Cuadrante, Double> b= new HashMap<Cuadrante, Double>();
		b= ejemplo1Recu(ls,i,b);//i,b,ls orden de la profe
		return b;
	}


	private static Map<Cuadrante, Double> ejemplo1Recu(List<Punto2D> ls, Integer i, Map<Cuadrante, Double> b) {
		if(i<ls.size()) {//compruebo si he llegado al caso base
			Punto2D p=ls.get(i);
			Cuadrante c=p.cuadrante();
			if(b.containsKey(c)) {
				b.put(c, b.get(c)+p.x());
			}else {
				b.put(c, p.x());
			}
			b=ejemplo1Recu(ls, i+1, b);//hacer actualizacion aqui porque se puede perder el valor
		}
		
		return b ;
	}
	
	
	
	
	
	
	
	
	

}
