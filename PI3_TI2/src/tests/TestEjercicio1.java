package tests;

import java.util.function.Predicate;


import org.jgrapht.graph.SimpleDirectedGraph;

import ejercicios.Ejercicio1;
import tiposAuxiliares.Relacion;
import tiposAuxiliares.Usuarios;
import us.lsi.colors.GraphColors;
import us.lsi.colors.GraphColors.Color;
import us.lsi.graphs.Graphs2;
import us.lsi.graphs.GraphsReader;

public class TestEjercicio1 {

	public static void main(String[] args) {
		testsEjercicio1("ejercicio1_1");
		testsEjercicio1("ejercicio1_2");
		testsEjercicio1("ejercicio1_3");

	}
	
	
	
	public static void testsEjercicio1(String file) {
		
		SimpleDirectedGraph<Usuarios,Relacion> g=GraphsReader.newGraph("ficheros/" + file + ".txt",		//lectura
				Usuarios::ofFormat,
				Relacion::ofFormat,
				Graphs2::simpleDirectedGraph);
		
		
		GraphColors.toDot(g,"resultados/ejercicio1/" + file + ".gv", 
				v->v.nombre(), 
				e->"("+e.indiceInteraccion().toString()+")", 
				v->GraphColors.color(Color.black), 
				e->GraphColors.color(Color.black));
		
		System.out.println("\nArchivo " + file + ".txt \n" + "Datos de entrada: " + g);
		
		Predicate<Usuarios> pu=u->g.outDegreeOf(u)>3;
		Predicate<Relacion> pr=r->r.indiceInteraccion()>2.5;
		
		Ejercicio1.apartadoA(file, g, pu, pr, "ApartadoA");
		
		Ejercicio1.apartadoB(g, file);
		
		Ejercicio1.apartadoC(g, file);
		
		Predicate<Usuarios> pu2=u->u.aficiones().size()>3 && g.inDegreeOf(u)>=5&&u.indiceActividad()>4;
		Predicate<Relacion> pr2=r->g.edgeSet().contains(r); // poner true solo me quedo con las aristas que unen los vertices
		
		Ejercicio1.apartadoD(g, file,pu2,pr2);
		

		
	}

}
