package ejericios;

import java.util.List;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.alg.tour.HeldKarpTSP;
import org.jgrapht.graph.SimpleWeightedGraph;

import tiposAuxiliares.Atracciones;
import tiposAuxiliares.Vecindad;
import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Style;


public class Ejercicio2 {
	
	
	public static Atracciones atraccion(SimpleWeightedGraph<Atracciones, Vecindad> g, String nombre) {
		return g.vertexSet().stream().filter(c->c.nombre().equals(nombre)).findFirst().get();
	}
	
	public static List<Atracciones> CaminoMinimo(SimpleWeightedGraph<Atracciones, Vecindad> g,String file,String v1,String v2) {
		
		var alg = new DijkstraShortestPath<>(g);
		
		Atracciones a1=atraccion(g,v1);
		Atracciones a2=atraccion(g,v2);
		
		GraphPath<Atracciones,Vecindad> gp= alg.getPath(a1, a2);
		
		GraphColors.toDot(g,""+ file+"A.gv",
				x->x.nombre(),x->x.toString(),
				v->GraphColors.styleIf(Style.bold, gp.getVertexList().contains(v)),
				e->GraphColors.styleIf(Style.bold, gp.getEdgeList().contains(e))
				);
		
		System.out.println("generado");
		List<Atracciones> res=gp.getVertexList();
		return  res;
	}
	
	public static List<Atracciones> CaminoHamiltoniano(SimpleWeightedGraph<Atracciones, Vecindad> g,String file){
		
		HeldKarpTSP<Atracciones, Vecindad> tsp= new HeldKarpTSP<Atracciones, Vecindad>();
		List<Atracciones> res= tsp.getTour(g).getVertexList();
		
		return res;
		
	}
	
	public static List<Atracciones> CaminoRaro(SimpleWeightedGraph<Atracciones, Vecindad> g,String file,Integer horas){ // recorrido mas cercano? otro camino hamiltoniano?
		
		
		
	}
	
	

}
