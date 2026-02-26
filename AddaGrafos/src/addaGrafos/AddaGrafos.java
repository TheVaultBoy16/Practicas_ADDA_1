package addaGrafos;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.stream.Collectors;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.Graphs;
import org.jgrapht.alg.color.GreedyColoring;
import org.jgrapht.alg.connectivity.KosarajuStrongConnectivityInspector;
import org.jgrapht.alg.cycle.HierholzerEulerianCycle;
import org.jgrapht.alg.flow.EdmondsKarpMFImpl;
import org.jgrapht.alg.interfaces.EulerianCycleAlgorithm;
import org.jgrapht.alg.interfaces.ShortestPathAlgorithm;
import org.jgrapht.alg.interfaces.SpanningTreeAlgorithm;
import org.jgrapht.alg.interfaces.VertexColoringAlgorithm;
import org.jgrapht.alg.interfaces.VertexColoringAlgorithm.Coloring;
import org.jgrapht.alg.interfaces.SpanningTreeAlgorithm.SpanningTree;
import org.jgrapht.alg.interfaces.VertexCoverAlgorithm;
import org.jgrapht.alg.interfaces.VertexCoverAlgorithm.VertexCover;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.alg.shortestpath.FloydWarshallShortestPaths;
import org.jgrapht.alg.spanning.KruskalMinimumSpanningTree;
import org.jgrapht.alg.vertexcover.RecursiveExactVCImpl;
import org.jgrapht.generate.CompleteGraphGenerator;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.DefaultWeightedEdge;
import org.jgrapht.graph.DirectedAcyclicGraph;
import org.jgrapht.graph.SimpleDirectedGraph;
import org.jgrapht.graph.SimpleWeightedGraph;
import org.jgrapht.graph.builder.GraphBuilder;
import org.jgrapht.traverse.BreadthFirstIterator;
import org.jgrapht.traverse.ClosestFirstIterator;
import org.jgrapht.traverse.DepthFirstIterator;
import org.jgrapht.traverse.TopologicalOrderIterator;

import us.lsi.common.Map2;
import us.lsi.grafos.datos.Carretera;
import us.lsi.grafos.datos.Ciudad;
import us.lsi.graphs.Graphs2;
import us.lsi.graphs.GraphsReader;

public class AddaGrafos {

	public static void main(String[] args) {
		
//		Graph <Ciudad,Carretera>g=GraphsReader.newGraph("files/andalucia.txt",Ciudad::ofFormat,Carretera::ofFormat,Graph2::simpleWeightedGraph,Carretera::getKm);
//		Graph <Ciudad,Carretera> g=CompleteGraphGenerator.of(g,()->Carretera.of(1000.));
		
		//Recubrimiento minimo (Kruskal)
		SimpleWeightedGraph<Ciudad, Carretera> graph=GraphsReader.newGraph("",Ciudad::ofFormat,Carretera::ofFormat,Graphs2::simpleWeightedGraph,Carretera::km);
		
		SpanningTreeAlgorithm<Carretera> ast= new KruskalMinimumSpanningTree<>(graph);
		SpanningTree<Carretera> r=ast.getSpanningTree();
		System.out.println(r.getEdges());
		
		//Recubrimiento de vertices
		
		SimpleWeightedGraph<Ciudad, Carretera> graph2=GraphsReader.newGraph("ficheros/andalucia.txt",Ciudad::ofFormat,Carretera::ofFormat,Graphs2::simpleWeightedGraph,Carretera::km);
		
		Map<Ciudad,Double> habitantes=Map2.of(x->1./x.habitantes());
		VertexCoverAlgorithm<Ciudad> vc= new RecursiveExactVCImpl<>(graph2,habitantes);
		VertexCover<Ciudad> r2=vc.getVertexCover();
		System.out.println(r2.toString());
		
		// Kosaraju: calculo de las componentes fuertemente conexas de un grafo dirigido
		
		Graph<String,DefaultEdge> vuelos= new SimpleDirectedGraph<>(DefaultEdge.class);
		
		KosarajuStrongConnectivityInspector<String, DefaultEdge> conIns= new KosarajuStrongConnectivityInspector<>(vuelos);
		List<Set<String>> ciudadesConectadas=conIns.stronglyConnectedSets();
		
		// Greedy: Algoritmo voraz de coloracion
		
		//Recorrido en anchura(fila):
		
//		 Map<String,String>visited= new HashMap<>();
//		 
//		 Queue<String> queue= new LinkedList<>();
//		 queue.add("A"); // Siendo A el inicial, por el que vamos a empezar a recorrer
//		 visited.put("A", null);
//		 while(!queue.isEmpty()) {
//			 String actual=queue.remove();
//			 for(String s:Graphs.neighborListOf(graph, actual)) { // graph es el grafo que quier recorrer
//				 if(!visited.containsKey(s)) {
//					 queue.add(s);
//					 visited.put(s, graph.getEdge(actual, s));
//				 }
//				 				 
//			 }
//		 }
//		 
		 
		// Recorrido en anchura ejemplo ciudades: (breadthfirstiterator)
		 
		 
		 Graph<String,DefaultEdge> vuelos2= new SimpleDirectedGraph<>(DefaultEdge.class);
		 BreadthFirstIterator<String, DefaultEdge> bfi= new BreadthFirstIterator<>(vuelos2,"Sevilla"); // Sevilla es por la que vamos a empezar
		 
		 List<String> ciudadesAnchura= new ArrayList<>();
		 bfi.forEachRemaining(v->ciudadesAnchura.add(v));
		 
		// Recorrido en profundidad (pila) ejemplo ciudades: (DephFirstIterator)
		 
		 Graph<String,DefaultEdge> vuelos3= new SimpleDirectedGraph<>(DefaultEdge.class);
		 DepthFirstIterator<String, DefaultEdge> dfi= new DepthFirstIterator<>(vuelos3,"Sevilla");
		 List<String> ciudadesProfundidad= new ArrayList<>();
		 dfi.forEachRemaining(v->ciudadesProfundidad.add(v));
		 
		 // Recorrido siguinte mas cercano ejemplo ciudades: (ClosestFirstIterator)
		 
		 Graph<String,DefaultEdge> vuelos4= new SimpleDirectedGraph<>(DefaultEdge.class);
		 ClosestFirstIterator<String, DefaultEdge> cfi= new ClosestFirstIterator<>(vuelos4,"Sevilla");
		 List<String> ciudadesPorCercania= new ArrayList<>();
		 cfi.forEachRemaining(v->ciudadesPorCercania.add(v));
		 
		 // Recorrido en orden topologico ejemplo ciudades: (TopologicalOrderIterator), solo util para grafos aciclicos (pos que no tienen ciclos)
		 
		 Graph<String,DefaultEdge> vuelos5= new SimpleDirectedGraph<>(DefaultEdge.class);
		 TopologicalOrderIterator<String, DefaultEdge> toi= new TopologicalOrderIterator<>(vuelos5); // este no comienza por ninguno lo hace todo solo!!!
		 List<String> ciudadesOrdenTopologico= new ArrayList<>();
		 toi.forEachRemaining(v->ciudadesOrdenTopologico.add(v));
		 
		 // Problema del flujo maximo (EdmondsKarp):
		 
		 Graph<String,DefaultWeightedEdge> redEquipos= new SimpleDirectedGraph<>(DefaultWeightedEdge.class);
		 
		 EdmondsKarpMFImpl<String,DefaultWeightedEdge> mf= new EdmondsKarpMFImpl<>(redEquipos);
		 
		 double flujoMaximo=mf.calculateMaximumFlow("S", "T");
		 Map<DefaultWeightedEdge,Double> flujo=mf.getMaximumFlow("S", "T").getFlowMap(); // origen-destino, getFlow() normal no funciona
		 double flujoP_R=flujo.get(redEquipos.getEdge("P", "R"));
		

	}
	
	// red social metodo que devuelve conjunto con miembros sin amigos
	
	public static <V> Set<V> sinAmigos(Graph<V,Integer> graph){
		return graph.vertexSet().stream().filter(v->graph.degreeOf(v)==0).collect(Collectors.toSet());// me quedo con los de grado 0 que no tienen aristas
	}
	
	// dados 2 miembros devolver lista mas corta de amigos que hay desde un miembro a otro
	
	public static <V> List<V> listaMasCorta(Graph<V,Integer> graph, V e1, V e2){// dado 2 miembros devuelve la lista mas corta de amigos que hay desde un miembro a otro
		ShortestPathAlgorithm<V,Integer> a = new DijkstraShortestPath<V,Integer>(graph); // uso dijkstra menos costoso, camino minimo
		GraphPath<V,Integer> gp =  a.getPath(e1,e2);
		return gp.getVertexList();
	}	
	
	// autobuses: metodo que permita calcular todas las rutas minimas entre las diferentes ciudades junto a la distancia
	
	public static <V,E> Set<GraphPath<V,E>> distanciasMinimas(Graph<V,E> g){
		List<V> vertices=g.vertexSet().stream().toList(); //saco lista de vertices
		FloydWarshallShortestPaths<V, E> a= new FloydWarshallShortestPaths<>(g); //aplico floydwarshall calcula todos los caminos minimos desde un vertice
		Set<GraphPath<V,E>> s= new HashSet<>();
		for(int i=0;i<vertices.size();i++) {
			for(int j=i+1;j<vertices.size();j++) {
				s.add(a.getPath(vertices.get(i), vertices.get(j)));// añade camino
			}
		}
		return s;
	}
	
	// conectar conjunto de ciudades mediante lineas telefonicas
	
	// recubrimiento minimo de aristas kruskal, que vertices conectar para para que todos esten conectados al minimo precio (peso)
	
	public static <V,E> SpanningTree<E> recubrimientoMinimo(Graph<V,E> g){
		KruskalMinimumSpanningTree<V, E> a= new KruskalMinimumSpanningTree<>(g);
		return a.getSpanningTree();
		
	}
	
	// minimo numero de camaras para vigilar las carreteras
	
	public static <V,E> VertexCover<V> recubrimientoVertices(Graph<V,E> g){
		VertexCoverAlgorithm<V> a= new RecursiveExactVCImpl<>(g);
		return a.getVertexCover();
	}
	
	// autopistas dado el grafo ya
	
	// recorrido que se vigilen todos los tramos de la autopista una sola ve, recorrido euleriano
	
	public static <V,E> Boolean esEuleriano(Graph<V,E> g) {
		return g.vertexSet().stream().allMatch(v->g.degreeOf(v)%2==0); // antes de hacer camino euleriano verificar que todos los vertices sean pares!!!
	}
	
	public static <V,E> GraphPath<V,E> caminoEuleriano(Graph<V,E> g){
		EulerianCycleAlgorithm<V, E> a= new HierholzerEulerianCycle<V, E>();
		return a.getEulerianCycle(g);
	}
	
	public static Graph<String,String> leeEuleriano(String file){
		return GraphsReader.newGraph(file,
				s->s[0],
				s->s[2],
				Graphs2::simpleGraph);
	}
	
	// plan de estudios
	
	//devuelve lista con las asignaturas que puede cursas un alumno teniendo en cuenta que debe tener algunas aprobadas del año pasado, te dan el grafo que organiza el como puede pasar o no y la lista de asignaturas que debe aprobar si o si para pasar
	
	public static Set<String> asignaturasPosibles(DirectedAcyclicGraph<String, String> g,List<String> as){
		
		Set<String> r= new HashSet<>();
		as.stream().flatMap(a->g.outgoingEdgesOf(a).stream().map(t->g.getEdgeTarget(t)).filter(a->!as.contains(a)).forEach(v->r.add(v)));
		
	}
	
	public static DirectedAcyclicGraph<String, String> leeAsignaturas(String file){
		return GraphsReader.newGraph(file,
				s->s[0],
				s->s[2],
				()-> new DirectedAcyclicGraph<String, String>(String.class));
	}
	
	// horarios 
	// no se pueden programar a la misma hora 2 asignaturas que tienen alumnos matriculados en ambas, leer grafo con informacion relevante en las aristas
	
	
	public static Graph<String,DefaultEdge> leeRelaciones(String file){
		return GraphsReader.newGraph(file,
				s->s[0],
				s-> new DefaultEdge(),
				Graphs2::simpleGraph);
	}
	public static <V,E> Map<V,Integer> coloreado(Graph<V,E> g){
		VertexColoringAlgorithm<V> vca= new GreedyColoring<V, E>(g);
		Coloring<V> vc=vca.getColoring();
		return vc.getColors();
	}
	
	
	
	
	// s->s[0] verice
	
	// s->s[2] aristas
	
	// mete las unuevas y quita las asignaturas ya aprobadas, es acilcico no puede tener ciclos 
	
	// leer:
	// s->s[0] vertices
	// s-> new DefaultEdge() arista por defecto
	
	// para coloracion hay que usar un map
	
	
	
	
	
	
	

	
	
	
	

}
