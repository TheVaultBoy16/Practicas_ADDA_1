package tests;


import org.jgrapht.graph.SimpleDirectedGraph;

import ejercicios.Ejercicio3;
import tiposAuxiliares.TareaRelacion;
import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.graphs.Graphs2;
import us.lsi.graphs.GraphsReader;

public class TestEjercicio3 {

	public static void main(String[] args) {
		testsEjercicio3("ejercicio3_1");
		testsEjercicio3_2("ejercicio3_2");
		testsEjercicio3_2("ejercicio3_3");

	}
	
	
public static void testsEjercicio3(String file) {
		
		
	SimpleDirectedGraph<String, TareaRelacion> g = GraphsReader.newGraph("ficheros/" + file + ".txt",
			v->v[0],
			TareaRelacion::ofFormat,
			Graphs2::simpleDirectedGraph);
			

			
	GraphColors.toDot(g,"resultados/ejercicio3/" + file + ".gv", 
				v->v.toString(), 
				e->e.numRelacion(), 
				v->GraphColors.color(Color.black), 
				e->GraphColors.color(Color.black));
	
	System.out.println("\nArchivo " + file + ".txt \n" + "Datos de entrada: " + g);
	
	Ejercicio3.apartadoA(g, file);
	Ejercicio3.apartadoB(g, file, "Tarea5");
	Ejercicio3.apartadoC(g, file);
	}



public static void testsEjercicio3_2(String file) {
	
	
	SimpleDirectedGraph<String, TareaRelacion> g = GraphsReader.newGraph("ficheros/" + file + ".txt",
			v->v[0],
			TareaRelacion::ofFormat,
			Graphs2::simpleDirectedGraph);

	GraphColors.toDot(g,"resultados/ejercicio3/" + file + ".gv", 
				v->v.toString(), 
				e->e.numRelacion(), 
				v->GraphColors.color(Color.black), 
				e->GraphColors.color(Color.black));
	
	System.out.println("\nArchivo " + file + ".txt \n" + "Datos de entrada: " + g);
	
	Ejercicio3.apartadoA(g, file);
	Ejercicio3.apartadoB(g, file, "Tarea8");
	Ejercicio3.apartadoC(g, file);
	}

}
