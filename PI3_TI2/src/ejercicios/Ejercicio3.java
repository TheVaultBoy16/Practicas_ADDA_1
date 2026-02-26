package ejercicios;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


import org.jgrapht.Graphs;
import org.jgrapht.graph.SimpleDirectedGraph;
import org.jgrapht.traverse.TopologicalOrderIterator;


import tiposAuxiliares.TareaRelacion;
import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;

public class Ejercicio3 {
	
	public record verticeTamaño(String a,Integer b) {
		
		public static verticeTamaño of(String a,Integer b) {
			return new verticeTamaño(a,b);
		}
	}
	
	public static String tarea(SimpleDirectedGraph<String, TareaRelacion> g, String nombre) {
		return g.vertexSet().stream().filter(c->c.equals(nombre)).findFirst().get();
	}
	
	public static void apartadoA(SimpleDirectedGraph<String, TareaRelacion> g,String file) {
		System.out.println("\n------AparatadoA------");
		TopologicalOrderIterator<String, TareaRelacion> recorridoAnchura = new TopologicalOrderIterator<>(g);
		
		List<String> vertices = new ArrayList<>(); 
		
		recorridoAnchura.forEachRemaining(x->vertices.add(x));
		
		System.out.println("\nOrden de tareas: "+vertices);

	}
	
	
	public static void apartadoB(SimpleDirectedGraph<String, TareaRelacion> g,String file,String ve) {
		System.out.println("\n------AparatadoB------");
		List<String> res= new ArrayList<String>();
		Integer n=0;
		 apartadoBRecu(g,file, ve,res,n);
		 
			GraphColors.toDot(g,"resultados/ejercicio3/" + file + "B.gv",
					x->x.toString(),
					e->e.numRelacion(),
					x->{
						if(x.equals(ve)) {
							return GraphColors.color(Color.magenta);
						}else if(res.contains(x)) {
							return GraphColors.color(Color.blue);
						}else {
							return GraphColors.color(Color.black);
						}
					},
					e->GraphColors.color(Color.black));

			System.out.println("\nTareas que deben realizarse previamente a "+ve+": "+res);
			System.out.println("\n"+file + "B.gv generado en " + "resultados/ejercicio3");
	}
	
	public static void apartadoBRecu(SimpleDirectedGraph<String, TareaRelacion> g,String file,String ve,List<String> res,Integer n) {
		
		if(Graphs.vertexHasPredecessors(g, ve)) {
			for(String s:Graphs.predecessorListOf(g, ve)) {
				if(!res.contains(s)) {
					res.add(s);
				}
			}
			if(n<res.size()) {
				apartadoBRecu(g,file,res.get(n),res,n+1);
			}
		}else if(n<res.size()) {
			apartadoBRecu(g,file,res.get(n),res,n+1);
		}
	}
	
	public static void apartadoC(SimpleDirectedGraph<String, TareaRelacion> g,String file) { 
		System.out.println("\n------AparatadoC------");
		List<String> vertices=g.vertexSet().stream().toList();
		Comparator<verticeTamaño> cmp=Comparator.comparing(x->x.b());
		List<Integer> tamaños= new ArrayList<Integer>();
		List<String> sucesores= new ArrayList<String>();
		List<verticeTamaño> l= new ArrayList<verticeTamaño>();
		Integer n=0;
		for(String ve:vertices) {
			apartadoCRecu(g,file,ve,sucesores,n);
			tamaños.add(sucesores.size());
			l.add(verticeTamaño.of(ve, sucesores.size()));
			sucesores.clear();
			n=0;
		}
		Integer maxTamaño=l.stream().max(cmp).get().b(); 
		List<String> res=l.stream().filter(x->x.b()==maxTamaño).map(x->x.a()).toList();
		GraphColors.toDot(g,"resultados/ejercicio3/" + file + "C.gv",
				x->x.toString(),
				e->e.numRelacion(),
				v->GraphColors.colorIf(Color.red,res.contains(v)), 
				e->GraphColors.color(Color.black));
	
		System.out.println("\nTareas mas dependientes: "+res);
		System.out.println("\n"+file + "C.gv generado en " + "resultados/ejercicio3");
	}

	
	
	public static void apartadoCRecu(SimpleDirectedGraph<String, TareaRelacion> g,String file,String ve,List<String> res,Integer n) {
		
		if(Graphs.vertexHasSuccessors(g, ve)) {
			for(String s:Graphs.successorListOf(g, ve)) {
				if(!res.contains(s)) {
					res.add(s);
				}
			}
			if(n<res.size()) {
				apartadoCRecu(g,file,res.get(n),res,n+1);
			}
		}else if(n<res.size()) {
			apartadoCRecu(g,file,res.get(n),res,n+1);
		}
	}
	
	

}
