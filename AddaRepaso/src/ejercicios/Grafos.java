package ejercicios;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.color.GreedyColoring;
import org.jgrapht.alg.connectivity.ConnectivityInspector;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.alg.vertexcover.RecursiveExactVCImpl;

import us.lsi.graphs.views.SubGraphView;


public class Grafos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	
	public static Graph<Pozo,Tuberia> vista(Graph<Pozo,Tuberia> g){
		Predicate<Pozo> pp=p->p.diasSinLimpiar()>365;
		Predicate<Tuberia> pt=p->true;
		
		return SubGraphView.of(g, pp, pt);
	}
	
	public static Set<Pozo> pozosMinimos(Graph<Pozo,Tuberia> g){
		var alg=new RecursiveExactVCImpl<>(g);
		
		return alg.getVertexCover().size();
	}
	
	public static List<Set<Pozo>> distribucion(Graph<Pozo,Tuberia> g){
		var alg= new GreedyColoring<>(g);
		return alg.getColoring().getColorClasses();
		
	}
	
	
	
	
	

}
