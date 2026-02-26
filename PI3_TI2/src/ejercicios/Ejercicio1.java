package ejercicios;


import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.jgrapht.Graph;
import org.jgrapht.Graphs;
import org.jgrapht.alg.connectivity.ConnectivityInspector;
import org.jgrapht.alg.vertexcover.RecursiveExactVCImpl;
import org.jgrapht.graph.SimpleDirectedGraph;


import tiposAuxiliares.Relacion;
import tiposAuxiliares.Usuarios;
import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.graphs.views.SubGraphView;

public class Ejercicio1 {
	
	public static List<String> obtieneNombres(Graph<Usuarios,Relacion> g){
		return g.vertexSet().stream().map(x->x.nombre()).collect(Collectors.toList());
	}
	
	public static void apartadoA(String file, Graph<Usuarios,Relacion> g, Predicate<Usuarios> pu,Predicate<Relacion> pr,String nombreVista) {
		System.out.println("\n------AparatadoA------");
		Graph<Usuarios,Relacion> vista = SubGraphView.of(g, pu,pr);

		GraphColors.toDot(g,"resultados/ejercicio1/" + file + "A.gv",
				x->x.nombre(), x->"("+x.indiceInteraccion().toString()+")",
				v->GraphColors.colorIf(Color.blue, vista.vertexSet().contains(v)), 
				e->GraphColors.colorIf(Color.blue,vista.edgeSet().contains(e)));
		System.out.println("Los usuarios que siguen a mas de 3 usuarios y con un indice de interaccion de media de mas de 2.5 son:"+obtieneNombres(vista));
		System.out.println("\n"+file +"A.gv generado en " + "resultados/ejercicio1");
	}
	
	
	public static void apartadoB(SimpleDirectedGraph<Usuarios,Relacion> gf, String file) {
		System.out.println("\n------AparatadoB------");
		var alg = new ConnectivityInspector<>(gf); 
		List<Set<Usuarios>> ls = alg.connectedSets();
		System.out.println("Hay " + ls.size() + " componentes conexas." );
		GraphColors.toDot(gf,"resultados/ejercicio1/" + file + "B.gv",
				x->x.nombre(), x->"("+x.indiceInteraccion().toString()+")", 
				v->GraphColors.color(asignaColor(v,ls,alg)), 
				e->GraphColors.color(asignaColor(gf.getEdgeSource(e), ls, alg)));
		System.out.println("\n"+file + "B.gv generado en " + "resultados/ejercicio1");
	}
	
	
	private static Color asignaColor(Usuarios v, List<Set<Usuarios>> ls, 
			ConnectivityInspector<Usuarios,Relacion> alg) {
		Color[] vc = Color.values();
		Set<Usuarios> s = alg.connectedSetOf(v);
		return vc[ls.indexOf(s)];
	}
	

	public static void apartadoC (SimpleDirectedGraph<Usuarios,Relacion> gf,String file) {
		System.out.println("\n------AparatadoC------");
		var algA = new RecursiveExactVCImpl<>(Graphs.undirectedGraph(gf));
		Set<Usuarios> relaciones = algA.getVertexCover();
		
		GraphColors.toDot(gf,"resultados/ejercicio1/" + file + "C.gv",
				x->x.nombre(), x->"("+x.indiceInteraccion().toString()+")",
				v->GraphColors.colorIf(Color.red,relaciones.contains(v)), 
				e->GraphColors.color(Color.blank));
		
		System.out.println("\n"+file + "C.gv generado en " + "resultados/ejercicio1");
		System.out.println("\nUsuarios seleccionados: "+algA.getVertexCover().stream().map(x->x.nombre()).toList());
	
	}
	
	public static void apartadoD (Graph<Usuarios,Relacion> g,String file,Predicate<Usuarios> pu2,Predicate<Relacion> pr2) {
		System.out.println("\n------AparatadoD------");
		Graph<Usuarios,Relacion> vista = SubGraphView.of(g, pu2,pr2);
		List<String> listaVertices=obtieneNombres(vista);
		
		if(listaVertices.size()>1) {
			listaVertices.remove(0);
		}

		GraphColors.toDot(g,"resultados/ejercicio1/" + file +"D.gv",
				x->x.nombre(), x->"("+x.indiceInteraccion().toString()+")",
				v->GraphColors.colorIf(Color.red, listaVertices.contains(v.nombre())), 
				e->GraphColors.color(Color.black));
		
		System.out.println("\n"+file + "D.gv generado en " + "resultados/ejercicio1");
		System.out.println("\nLos 2 usuarios con mayor interaccion media son: "+listaVertices);
	
	}

}
