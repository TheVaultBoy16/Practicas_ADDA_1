package tests;


import org.jgrapht.Graph;
import org.jgrapht.graph.DefaultEdge;

import ejemplos.Ejemplo3;
import us.lsi.common.Files2;
import us.lsi.graphs.Graphs2;

public class TestEjemplo3 {
	
	public static void main(String[] args) {
		testsEjemplo3("Comensales");
	}
	
	public static void testsEjemplo3(String file) {// construr yo el grafo desde 0, vertices: personas, aristas: incompatibilidades
		
		
		Graph<String, DefaultEdge> g = 
			Graphs2.simpleGraph(String::new, DefaultEdge::new, false);// grafo vacio
			
			Files2.streamFromFile("ficheros/p3/"+file+".txt").forEach(linea -> {
				String[] v = linea.split(",");
				g.addVertex(v[0]);// esta cosa devuelve falso si se intentan añadir 2 vertices iguales, probar con syso(v[1]+""+g.addVertex(v[0]
				g.addVertex(v[1]);
				g.addEdge(v[0], v[1]);
			});
			
			// get color classes
			// se puede sacar un map de la coloracion
		Ejemplo3.todosLosApartados(g, file);
	}
	



}
