package tests;

import org.jgrapht.Graph;
import org.jgrapht.graph.SimpleWeightedGraph;

import ejercicios.Ejercicio2;
import tiposAuxiliares.Atracciones;
import tiposAuxiliares.Vecindad;
import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.graphs.Graphs2;
import us.lsi.graphs.GraphsReader;

public class TestEjercicio2 {

	public static void main(String[] args) {
		testsEjercicio2("ejercicio2_1");
		testsEjercicio2_2("ejercicio2_2");
		testsEjercicio2_3("ejercicio2_3");

	}
	
	
	public static void testsEjercicio2(String file) {
		
		Graph<Atracciones,Vecindad> g=GraphsReader.newGraph("ficheros/" + file + ".txt",		
				Atracciones::ofFormat,
				Vecindad::ofFormat,
				Graphs2::simpleGraph);
				
		GraphColors.toDot(g,"resultados/ejercicio2/" + file + ".gv", 
				v->v.nombre().toString(), 
				e->"(distancia: "+e.distancia()+"tiempo: "+e.tiempoMedioRecorrerla()+")", 
				v->GraphColors.color(Color.black), 
				e->GraphColors.color(Color.black));
		
		SimpleWeightedGraph<Atracciones,Vecindad> g2=GraphsReader.newGraph("ficheros/" + file + ".txt",		
				Atracciones::ofFormat,
				Vecindad::ofFormat,
				Graphs2::simpleWeightedGraph,
				Vecindad::distancia);
				
		SimpleWeightedGraph<Atracciones,Vecindad> g3=GraphsReader.newGraph("ficheros/" + file + ".txt",		
				Atracciones::ofFormat,
				Vecindad::ofFormat,
				Graphs2::simpleWeightedGraph,
				Vecindad::tiempoMedioRecorrerla);
				
				
		System.out.println("\nArchivo " + file + ".txt \n" + "Datos de entrada: " + g);
		
		Ejercicio2.apartadoA(g2, file, "Coches de choque", "Raton Vacilon");
		Ejercicio2.apartadoB(g3, file);
		Ejercicio2.apartadoC(g2, file,5);
		
	}
	
	public static void testsEjercicio2_2(String file) {
		
		Graph<Atracciones,Vecindad> g=GraphsReader.newGraph("ficheros/" + file + ".txt",		
				Atracciones::ofFormat,
				Vecindad::ofFormat,
				Graphs2::simpleGraph);
		
		SimpleWeightedGraph<Atracciones,Vecindad> g2=GraphsReader.newGraph("ficheros/" + file + ".txt",		
				Atracciones::ofFormat,
				Vecindad::ofFormat,
				Graphs2::simpleWeightedGraph,
				Vecindad::distancia);
		
		SimpleWeightedGraph<Atracciones,Vecindad> g3=GraphsReader.newGraph("ficheros/" + file + ".txt",		
				Atracciones::ofFormat,
				Vecindad::ofFormat,
				Graphs2::simpleWeightedGraph,
				Vecindad::tiempoMedioRecorrerla);
		
		
		
				GraphColors.toDot(g,"resultados/ejercicio2/" + file + ".gv", 
						v->v.nombre().toString(), 
						e->"(distancia: "+e.distancia()+"tiempo: "+e.tiempoMedioRecorrerla()+")", 
						v->GraphColors.color(Color.black), 
						e->GraphColors.color(Color.black));
				
				
		System.out.println("\nArchivo " + file + ".txt \n" + "Datos de entrada: " + g);
		
		Ejercicio2.apartadoA(g2, file, "Coches de choque", "Patitos");
		Ejercicio2.apartadoB(g3, file);
		Ejercicio2.apartadoC(g2, file,2);
		
	}

	public static void testsEjercicio2_3(String file) {
	
	Graph<Atracciones,Vecindad> g=GraphsReader.newGraph("ficheros/" + file + ".txt",		
			Atracciones::ofFormat,
			Vecindad::ofFormat,
			Graphs2::simpleGraph);
	
	SimpleWeightedGraph<Atracciones,Vecindad> g2=GraphsReader.newGraph("ficheros/" + file + ".txt",		
			Atracciones::ofFormat,
			Vecindad::ofFormat,
			Graphs2::simpleWeightedGraph,
			Vecindad::distancia);
	
	SimpleWeightedGraph<Atracciones,Vecindad> g3=GraphsReader.newGraph("ficheros/" + file + ".txt",		
			Atracciones::ofFormat,
			Vecindad::ofFormat,
			Graphs2::simpleWeightedGraph,
			Vecindad::tiempoMedioRecorrerla);
	
	
	
			GraphColors.toDot(g,"resultados/ejercicio2/" + file + ".gv", 
					v->v.nombre().toString(), 
					e->"(distancia: "+e.distancia()+"tiempo: "+e.tiempoMedioRecorrerla()+")", 
					v->GraphColors.color(Color.black), 
					e->GraphColors.color(Color.black));
			
			
	System.out.println("\nArchivo " + file + ".txt \n" + "Datos de entrada: " + g);
	
	Ejercicio2.apartadoA(g2, file, "Casa del Terror", "Pim pam pum");
	Ejercicio2.apartadoB(g3, file);
	Ejercicio2.apartadoC(g2, file,3);
	
}

}
