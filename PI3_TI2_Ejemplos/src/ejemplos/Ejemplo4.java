package ejemplos;

import java.util.Set;
import java.util.function.Predicate;

import org.jgrapht.Graph;
import org.jgrapht.alg.connectivity.ConnectivityInspector;
import org.jgrapht.alg.spanning.KruskalMinimumSpanningTree;
import org.jgrapht.alg.vertexcover.GreedyVCImpl;
import org.jgrapht.alg.vertexcover.RecursiveExactVCImpl;

import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.graphs.views.SubGraphView;


public class Ejemplo4 {
	
	// Apartado a)
	public static Set<String> apartadoA (Graph<String,Pasillo> gf) {// vertexcover,escoger en que cruces poner las camaras de manera que al final se vigilen todos los pasillos,recorrido de todos los vertices pasando por las menos aristas posibles
		var algA = new RecursiveExactVCImpl<>(gf);//new GreedyVCImpl<>(gf) algoritmo voraz que no es de teoria
		Set<String> cruces = algA.getVertexCover();		
		return cruces;
	}
		
	
	// Apartado b) y c)
	public static void apartadoB (Graph<String,Pasillo> gf, String file) {
		
		//Apartado b)
		Set<String>cruces = apartadoA(gf);
		
		Predicate<String> pv = c -> cruces.contains(c);
		Predicate<Pasillo> pe = p -> cruces.contains(gf.getEdgeSource(p)) && cruces.contains(gf.getEdgeTarget(p));
		
		Graph<String,Pasillo> sgf = SubGraphView.of(gf, pv, pe);// solo las aristas con camaras en ambos extremos
		
		var algB1 = new ConnectivityInspector<>(sgf);// cuantas componentes conexas, grupos de camaras conectadas entre si
		System.out.println("Numero de equipos necesarios: "+algB1.connectedSets().size());
		
		var algB2 = new KruskalMinimumSpanningTree<>(sgf);// mirar las aristas a escoger para cubrir todos los vertices
		var tree = algB2.getSpanningTree();
		System.out.println(String.format("Metros de cable necesarios: %.1f", tree.getWeight()));
		
		// Apartado c)
		GraphColors.toDot(gf, "resultados/ejemplo4/" + file + ".gv", c->"", v->"", 
				v -> GraphColors.colorIf(Color.blue, Color.blank, cruces.contains(v)),
				e -> GraphColors.colorIf(Color.blue, Color.blank, tree.getEdges().contains(e)));
		
	}
	
}
