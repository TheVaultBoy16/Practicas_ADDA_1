package ejercicios;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


import org.jgrapht.Graph;
import org.jgrapht.GraphPath;

import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.alg.tour.HeldKarpTSP;


import tiposAuxiliares.Atracciones;
import tiposAuxiliares.Vecindad;
import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;


public class Ejercicio2 {
	

	
	public static Atracciones atraccion(Graph<Atracciones,Vecindad> graph, String nombre) {
		return graph.vertexSet().stream().filter(c->c.nombre().equals(nombre)).findFirst().get();
	}
	
	
	public static void apartadoA(Graph<Atracciones,Vecindad> gf, String file, String c1, String c2) {
		System.out.println("\n------AparatadoA------");
		var alg = new DijkstraShortestPath<>(gf);
		Atracciones origen = atraccion(gf,c1);
		Atracciones destino = atraccion(gf,c2);
		GraphPath<Atracciones,Vecindad> gp = alg.getPath(origen, destino);
		System.out.println("\nOrigen: "+c1);
		System.out.println("\nDestino: "+c2);
		System.out.println("\nCamino: "+gp.getVertexList().stream().map(x->x.nombre()).toList());
		
		GraphColors.toDot(gf,"resultados/ejercicio2/" + file + "A.gv",
				x->x.nombre(), x->"(distancia: "+x.distancia()+"tiempo: "+x.tiempoMedioRecorrerla()+")",
				v->GraphColors.colorIf(Color.red, gp.getVertexList().contains(v)), 
				e->GraphColors.colorIf(Color.red, gp.getEdgeList().contains(e)));
		
		System.out.println("\n"+file + "A.gv generado en " + "resultados/ejercicio2");
		
	}

	public static void apartadoB(Graph<Atracciones, Vecindad> g,String file){
		System.out.println("\n------AparatadoB------");
		HeldKarpTSP<Atracciones, Vecindad> tsp= new HeldKarpTSP<Atracciones, Vecindad>();
		List<Atracciones> res= tsp.getTour(g).getVertexList();
		System.out.println("\n"+"Camino mas corto en tiempo pasando por todas las atracciones una sola vez"+res.stream().map(x->x.nombre()).toList());
		
		GraphColors.toDot(g,"resultados/ejercicio2/" + file + "B.gv",
				x->x.nombre(), x->"(distancia: "+x.distancia()+"tiempo: "+x.tiempoMedioRecorrerla()+")",
				x->{
					if(x.equals(res.get(0))) {
						return GraphColors.color(Color.magenta);
					}else if(res.contains(x)) {
						return GraphColors.color(Color.blue);
					}else {
						return GraphColors.color(Color.black);
					}
				}, 
				e->GraphColors.colorIf(Color.blue,tsp.getTour(g).getEdgeList().contains(e)));
		
		System.out.println("\n"+file + "B.gv generado en " + "resultados/ejercicio2");
		
		
	}
	
	
	public static void apartadoC(Graph<Atracciones, Vecindad> g,String file,Integer horas){
		System.out.println("\n------AparatadoC------");
		List<String> res= new ArrayList<String>();
		Comparator<Atracciones> cmp=Comparator.comparing(Atracciones::popularidad).reversed();
		Integer minutos=horas*60;
		List<String> atraccionesMasPopulares=g.vertexSet().stream().sorted(cmp).map(x->x.nombre()).toList();
		List<Atracciones> atraccionesMasPopulares2=g.vertexSet().stream().sorted(cmp).toList();
		List<Integer> tiempoAtracciones=g.vertexSet().stream().sorted(cmp).map(x->x.tiempoEsperaMedio()).toList();
		Vecindad ve=null;
		List<Integer> duracionAtracciones=g.vertexSet().stream().sorted(cmp).map(x->x.duracion()).toList();
		List<Double> tiempoRecorrido= new ArrayList<Double>();
		for(int i=0;i<atraccionesMasPopulares2.size();i++) {
			for(int j=i+1;j<atraccionesMasPopulares2.size();j++) {
				if(g.containsEdge(atraccionesMasPopulares2.get(i), atraccionesMasPopulares2.get(j))) {
						ve=g.getEdge(atraccionesMasPopulares2.get(i), atraccionesMasPopulares2.get(j));
						tiempoRecorrido.add(ve.tiempoMedioRecorrerla());
					}
				}
			}
		Integer n=0;
		Integer m=0;
			for(Integer tiempo:tiempoAtracciones) {
				for(Integer duracion:duracionAtracciones) {
					if(minutos>0 && n<atraccionesMasPopulares.size() && m<tiempoRecorrido.size()) {
						res.add(atraccionesMasPopulares.get(n));
						minutos=(int)(minutos-(tiempo+duracion+tiempoRecorrido.get(m)));
						n++;
						m++;
					}
				}
			}
				
		GraphColors.toDot(g,"resultados/ejercicio2/" + file + "C.gv",
				x->x.nombre(), x->"(distancia: "+x.distancia()+"tiempo: "+x.tiempoMedioRecorrerla()+")",
				v->GraphColors.colorIf(Color.blue,res.contains(v.nombre())), 
				e->GraphColors.colorIf(Color.blue,res.contains(e)));
		
		System.out.println("\n"+file + "C.gv generado en " + "resultados/ejercicio2");
		System.out.println("\nAtracciones mas populares con "+horas+" horas disponibles: "+res);
		
	}
		
		
	
	


}
