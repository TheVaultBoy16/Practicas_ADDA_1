package ejemplos;

import java.util.List;
import java.util.Set;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.connectivity.ConnectivityInspector;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.SimpleWeightedGraph;

import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.colors.GraphColors.Style;
import us.lsi.grafos.datos.Carretera;
import us.lsi.grafos.datos.Ciudad;


public class Ejemplo2 {
	
	public static Ciudad ciudad(Graph<Ciudad,Carretera> graph, String nombre) {
		return graph.vertexSet().stream().filter(c->c.nombre().equals(nombre)).findFirst().get(); // recorre y busca el vertice cuyo nomrbe sea igual al que estoy buscando
	}
	
	// A) A partir del grafo original, dados dos vértices v1 y v2 de dicho grafo obtener 
	// el camino mínimo para ir de v1 a v2. Muestre el grafo original configurando su apariencia 
	// de forma que se resalte el camino mínimo para ir de v1 a v2
	
	public static void apartadoA(SimpleWeightedGraph<Ciudad, Carretera> gf, String file, String c1, String c2) {
		
		var alg = new DijkstraShortestPath<>(gf);
		Ciudad origen = ciudad(gf,c1);
		Ciudad destino = ciudad(gf,c2);
		GraphPath<Ciudad, Carretera> gp = alg.getPath(origen, destino);// 2 objetos de tipo ciudad no de tipo string
		
		System.out.println(gp.getEdgeList()); // podemos sacar cosas, como los vertices, las aristas, sacar el primero del camino,...
		
		GraphColors.toDot(gf,"resultados/ejemplo2/" + file + "A.gv", // representacion grafica
				x->x.nombre(), x->x.nombre(),
				v->GraphColors.styleIf(Style.bold, gp.getVertexList().contains(v)), // si los vertices estan contenidos en el camino
				e->GraphColors.styleIf(Style.bold, gp.getEdgeList().contains(e))); // si las aristas estan contenidas en el camino
		
		System.out.println(file + "A.gv generado en " + "resultados/ejemplo2");
		
	}
	
	
	// B) Calcule las componentes conexas del grafo original. Muestre el grafo original 
	// configurando su apariencia de forma que se coloree cada componente conexa de un color diferente
	
	public static void apartadoB(SimpleWeightedGraph<Ciudad, Carretera> gf, String file) {	
	
		var alg = new ConnectivityInspector<>(gf); // en caso de no dirigidos, si no te dicen nada uasar este
		List<Set<Ciudad>> ls = alg.connectedSets();
		System.out.println("Hay " + ls.size() + " componentes conexas." );
		
		GraphColors.toDot(gf,"resultados/ejemplo2/" + file + "B.gv",
				x->x.nombre(), x->x.nombre(),
				v->GraphColors.color(asignaColor(v,ls,alg)), // metodo asigna color ,para colorear las componentes conexas usar en ejercicio 1
				e->GraphColors.color(asignaColor(gf.getEdgeSource(e), ls, alg)));
		
		System.out.println(file + "B.gv generado en " + "resultados/ejemplo2");
	}

	
	
	private static Color asignaColor(Ciudad v, List<Set<Ciudad>> ls, // mira las componentes conexas y asigna automaticamente colores a cada una
			ConnectivityInspector<Ciudad, Carretera> alg) {
		Color[] vc = Color.values();
		Set<Ciudad> s = alg.connectedSetOf(v);
		return vc[ls.indexOf(s)];
	}
	

}
