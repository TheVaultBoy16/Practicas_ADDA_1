package ejericios;

import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.connectivity.KosarajuStrongConnectivityInspector;
import org.jgrapht.alg.cycle.HierholzerEulerianCycle;
import org.jgrapht.alg.interfaces.EulerianCycleAlgorithm;
import org.jgrapht.alg.interfaces.VertexCoverAlgorithm.VertexCover;
import org.jgrapht.alg.vertexcover.RecursiveExactVCImpl;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleDirectedGraph;

import tiposAuxiliares.Relacion;
import tiposAuxiliares.Usuarios;
import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.grafos.datos.Carretera;
import us.lsi.grafos.datos.Ciudad;
import us.lsi.graphs.Graphs2;
import us.lsi.graphs.GraphsReader;
import us.lsi.graphs.views.SubGraphView;

public class Ejercicio1 {

	public static void main(String[] args) {

	}
	
	public static void testGrafo(String file) {
		Graph<Usuarios, Relacion> g = GraphsReader
					.newGraph("ficheros/p3/" + file + ".txt", //fichero de datos
							Usuarios::ofFormat, //factoria para construir los vertices
							Relacion::ofFormat, //factoria para crear las aristas
							Graphs2::simpleDirectedGraph);

	}
	
	
	public static SimpleDirectedGraph<Usuarios,Relacion> ej1A(String file, SimpleDirectedGraph<Usuarios,Relacion> g,String nombreVista){
		
		SimpleDirectedGraph<Usuarios,Relacion> vista= g;
		
		GraphColors.toDot(vista,"resultados/ejemplo1/" + file + nombreVista + ".gv",
				x->x.nombre(), x->x.indiceInteraccion().toString(), // ?
				v->GraphColors.colorIf(Color.blue, vista.degreeOf(v)>=3), // color if lista, meter lista de colores y condiciones y eso
				e->GraphColors.colorIf(Color.blue,vista.getEdgeWeight(e)>2.5));
		
		return vista;
	}
	
	public static List<Set<Usuarios>> ej1B (String file,SimpleDirectedGraph<Usuarios,Relacion> g){
		
		KosarajuStrongConnectivityInspector<Usuarios,Relacion> conIns= new KosarajuStrongConnectivityInspector<>(g);// siendo redes el tipo que tengo que implementar con las informaciones del fichero
		
		List<Set<Usuarios>> res=conIns.stronglyConnectedSets();
		
		return res; // hacer vista?
	}
	
	public static Set<Usuarios> ej1C(String file,SimpleDirectedGraph<Usuarios,Relacion> g){
		
		RecursiveExactVCImpl<Usuarios,Relacion> recubrimiento= new RecursiveExactVCImpl<>(g);
		
		VertexCover<Usuarios> res= recubrimiento.getVertexCover();
		
		return res;
	}
	
	
	
	public static SimpleDirectedGraph<Usuarios,Relacion> ej1D(String file, SimpleDirectedGraph<Usuarios,Relacion> g,String nombreVista,Predicate<Usuarios> pu){
		
		SimpleDirectedGraph<Usuarios,Relacion> vista= SubGraphView.of(g,pu);
		
		GraphColors.toDot(vista,"resultados/ejemplo1/" + file + nombreVista + ".gv", // hacer filtros, no se como cuadrarlos tengo que crear el tipo
				x->x.nombre(), x->x.interaccion(),
				v->GraphColors.colorIf(Color.blue, vista.degreeOf(v)>=3),
				e->GraphColors.colorIf(Color.blue,vista.getEdgeWeight(e)>2.5));
		
		Set<Usuarios> se=vista.vertexSet();
		
		return vista;
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
