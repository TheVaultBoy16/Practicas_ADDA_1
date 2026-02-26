package addaArboles;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import us.lsi.common.Set2;
import us.lsi.common.String2;
import us.lsi.iterativorecursivos.IterativosyRecursivosSimples;
import us.lsi.tiposrecursivos.BinaryTree;
import us.lsi.tiposrecursivos.BinaryTree.BEmpty;
import us.lsi.tiposrecursivos.BinaryTree.BLeaf;
import us.lsi.tiposrecursivos.BinaryTree.BTree;
import us.lsi.tiposrecursivos.Tree;
import us.lsi.tiposrecursivos.Tree.TEmpty;
import us.lsi.tiposrecursivos.Tree.TLeaf;
import us.lsi.tiposrecursivos.Tree.TNary;
import us.lsi.tiposrecursivos.Trees.TreeLevel;

public class Arboles {

	public static void main(String[] args) {
		Tree<Character> tree = Tree.parse("r(a(p(a(r)),d(a(_,r),i(o,_)),t),t,u(t(a)))").map(t->t.charAt(0));
		String2.toConsole("%s",tree);
		String2.toConsole("%s",palindromas(tree));
		String2.toConsole("%s",palindromas2(tree));
		Tree<String> tree2 = Tree.parse("[2.;3.](a(p(a(r)),d(a(_,r),i(o,_)),t),t,u(t(a)))");
		String2.toConsole("%s",tree2);
		
		
//		System.out.println(agrupaMultiplos(arbol, List.of(2, 3, 4, 6)));

	}
	
	//LAS ETIQUETAS SON LOS ELEMENTOS DE DENTRO DE LOS HIJOS DE LOS ARBOLES
	
	//tamaño de un arbol binario
	
	public static <E> Integer size (BinaryTree<E> tree){
		
		return switch(tree) {
		case BEmpty<E> t->0;
		case BLeaf<E> t->1;
		case BTree<E> t->1 +size(t.left())+size(t.right());// caso recursivo, llamadas recursivas, t.x no tree.x no se puede repetir el nombre de la variable
		};
		
	}
	
	//tamaño de un arbol normal no binario
	
		public static <E> Integer size2 (Tree<E> tree){
			
			return switch(tree) {
			case TEmpty<E> t->0;// 0 etiquetas
			case TLeaf<E> t->1;// 1 etiqueta
			case TNary<E> t->1 + t.children().stream().mapToInt(x->size2(x)).sum();// t.children es una lista de hijos, lo ultimo es llamada recuriva hasta alguno de los 2 casos base
			};
			
		}
		
		

		
		// altura de arbol n-ario (n hijos)
		
		public static <E> Integer height (Tree<E> tree){
			
			return switch(tree) {
			case TEmpty<E> t->0;
			case TLeaf<E> t->0;// o esta vacio o no tiene etiquetas (estamos midiendo la altura)
			case TNary<E> t->1 + t.children().stream().mapToInt(x->x.height()).max().getAsInt();  
			};
			
		}
		
		
		//copia de arbol binario
		
		public static <E> BinaryTree<E> copy (BinaryTree<E> tree){
			
			return switch(tree) {
			case BEmpty<E> t-> BinaryTree.empty();
			case BLeaf<E> t-> BinaryTree.leaf(t.label());// label es la etiqueta caso base es que la hoja tenga la misma etiqueta
			case BTree<E> t-> BinaryTree.binary(t.label(), copy(t.left()), copy(t.right()));
			};
			
		}
		
		
		//copia de un arbol normal
		
		public static <E> Tree<E> copy2 (Tree<E> tree){
			
			return switch(tree) {
			case TEmpty<E> t->Tree.empty();
			case TLeaf<E> t->Tree.leaf(t.label());
			case TNary<E> t->{
				List<Tree<E>> ch=t.children().stream().map(x->copy2(x)).collect(Collectors.toList());
				yield Tree.nary(t.label(), ch);// return dentro de switch es el yield, devuelve arbol con etiqueta y lista de hojas
						}
			};
			
		}
		
		// recorrido en postorden(de abajo a arriba pero la raiz lo ultimo) de arbol binario
		
		
		public static <E> List<E> toListPostOrden(BinaryTree<E> tree){
			
			return switch(tree) {
			case BEmpty <E> t-> new ArrayList<>();
			case BLeaf<E> t->{
				List<E> r= new ArrayList<>();
				r.add(t.label());
				yield r;
			}
			
			case BTree<E> t->{
				List<E> r=toListPostOrden(t.left());// me voy a la izquierda del todo
				r.addAll(toListPostOrden(t.right()));//añadir todos los hijos de la derecha
				r.add(t.label());//añadir etiquetas
				yield r;// subo 1 profundidad y empiezo otra vez de abajo a arriba
			}
			
			};
			
		}
		
		
		// recorrido en postorden(de abajo a arriba pero la raiz lo ultimo) de arbol n-ario
		
		public static <E> List<E> toListPostOrden2(Tree<E> tree){
			
			return switch(tree) {
			case TEmpty <E> t-> new ArrayList<>();
			case TLeaf<E> t->{
				List<E> r= new ArrayList<>();
				r.add(t.label());
				yield r;
			}
			
			case TNary<E> t->{
				List<E> r=t.children().stream().flatMap(x->toListPostOrden2(x).stream()).collect(Collectors.toList());
				r.add(t.label());
				yield r;
			}
			
			};
			
		}
		
		// ejercicio de palindromos de raiz a hoja no vacia (de arriba a abajo del todo)
		
		
		public static Set<String> palindromas(Tree<Character> tree) {
			Set<String> st = Set2.of();
			palindromas(tree, "", st);
			return st;
		}
		
		public static void palindromas(Tree<Character> tree, String camino, Set<String> st) {
			switch(tree) {	
			case TEmpty<Character> t: break;
			case TLeaf<Character> t: 
				Character label = t.label();
				camino = camino+label;
				if(IterativosyRecursivosSimples.esPalindromo1(camino)) st.add(camino);// si es hoja mirar etiqueta
				break;
			case TNary<Character> t: // recorriendo el arbol
				label = t.label();
				camino = camino+label;
				for(Tree<Character> tt: t.children()) 
					palindromas(tt,camino,st);
				break;
			}
		}
		
		public static Set<String> palindromas2(Tree<Character> tree) {
			return palindromas2(tree, "");
		}
		
		public static Set<String> palindromas2(Tree<Character> tree, String camino) {
			return switch(tree) {	
			case TEmpty<Character> t -> Set2.of();
			case TLeaf<Character> t -> {
				Character label = t.label();
				camino = camino+label;
				if(IterativosyRecursivosSimples.esPalindromo1(camino)) yield Set2.of(camino);
				else yield Set2.of();
			}
			case TNary<Character> t -> {
				Character label = t.label();
				camino = camino+label;
				Set<String> st = Set2.of();
				for(Tree<Character> tt: t.children()) {
					Set<String> st1 = palindromas2(tt,camino);
					st.addAll(st1);
				}
				yield st;
			}
			};
		}
		
		
		// contar etiquetas de arbol binario, iterativo
		
		public static <E> Integer sizeEtiquetas(BinaryTree<E> tree) {
			return (int) tree.byDepth().filter(t->!t.isEmpty()).mapToInt(t->1).count();// que si cuenat etiqueta pues un 1 y se cuenta
		}
				
		// bylevel() iterativo es un iterador que va por niveles
		
		
		
		//contar etiquetas que cumplen un predicado
		
		public static Integer countIfPredicate(BinaryTree<Integer> tree,Predicate<Integer> predicate) {
			return switch(tree) {
			case BEmpty<Integer> t->0;
			case BLeaf<Integer> t->predicate.test(t.label()) ? 1: 0;//predicate.test(), si la etiqueta pasa el test del predicado(es un metodo que pone a prueba a la hoja para saber si lo cumple o no), label se aplica aaqui, aqui no se aplica t.right ni nada
			case BTree<Integer> t->(predicate.test(t.label()) ? 1: 0)// aqui se aplica t.left/right y label, cuando se identifica de que tipo es se aplican los metodos
			+countIfPredicate(t.left(), predicate)
			+countIfPredicate(t.right(), predicate);
			};
 		}
		
		
		//comprobar si un arbol binario esta ordenado, hacerlo recursivamente porque no se puede hacer de otra
		
		public static <E> Boolean isOrdered(BinaryTree<E> tree,Comparator<E> cmp) {
			return switch(tree) {
			case BEmpty<E> t->true;
			case BLeaf<E> t->true;
			case BTree<E> t->{
				Optional<E> lfLabel=maxLabelOrdered(t.left(),cmp);// opcional cuando se accede  y no se sabe el tipo del arbol o si tiene algo a null (etiquetas opcional por si acaso es empty)
				Optional<E> rgLabel=minLabelOrdered(t.right(),cmp);
				Boolean r=(lfLabel.isEmpty() || cmp.compare(lfLabel.get(), t.label())<0) &&
						  (rgLabel.isEmpty() || cmp.compare(rgLabel.get(), t.label())>0);
				
				yield r && isOrdered(t.left(),cmp)&& isOrdered(t.right(),cmp);
				
			}
			};

			
		}
		// optional por si algo salta null que no salte exception , optional se compone de empty(para devolverlo si salta null) y luego la etiqueta
		// isEmpty() por si es null, isPresent() para saber si tiene algo, esto se usa porque yo no se lo que tengo en los niveles inferiores
		
		
		// etiqueta mas pequeña de un arbol binario no ordenado
		
		public static <E> Optional<E> minLabel(BinaryTree<E> tree,Comparator<Optional<E>> cmp){
			return switch(tree) {
				case BEmpty<E> t->Optional.empty();
				case BLeaf<E> t->Optional.of(t.label());//  crear opcional con valor valido
				case BTree<E> t->{
					Optional<E> e1=minLabel(t.left(),cmp);
					Optional<E> e2=minLabel(t.right(),cmp);
					yield Stream.of(Optional.of(t.label()),e1,e2).filter(e->!e.isEmpty()).min(cmp).get();
				}
			};
			
			// filtro quitando los que son empty, casi siempre aparece  
		}
		
		
		// etiqueta mas pequeña de un arbol no ordenado,en iterativo
		
//		public static <E> Optional<E> minLabelIt(BinaryTree<E> tree,Comparator<Optional<E>> cmp){
//					return tree.stream().filter(t->!t.isEmpty()).map(t->t.getLabel()).min(cmp);
//		
//		}
		
		
		// etiqueta mas pequeña de un arbol binario ordenado, aqui el recursivo es mas eficiente hay que buscar la etiqueta de mas a la izquierda ya que esta ordenado
		
		public static <E> Optional<E> minLabelOrdered(BinaryTree<E> tree,Comparator<E> cmp){
			return switch (tree) {
			case BEmpty<E> t->Optional.empty();
			case BLeaf<E> t->Optional.of(t.label());
			case BTree<E> t when t.left() instanceof BEmpty<E> tl -> Optional.of(t.label());// when y a la derecha cualquier expresion booleana
			case BTree<E> t when t.left() instanceof BLeaf<E> tl -> Optional.of(t.label());// los casos se evaluan por orden se entra por el primero que se cumple, el izquierdo es una hoja(instanceof) y le saco la etiqueta t.label
			case BTree<E> t when t.left() instanceof BTree<E> tl -> minLabelOrdered(tl,cmp);
			};
		}
		
		// en un arbol de no se puede acceder a la etiqueta de un hijo directamente, hay que consultarla
		
		// no hace falta el comparator
		
		// el arbol que entre como parametro siempre tiene que entrar en alguno de los casos que yo ponga
		
		public static <E> Optional<E> maxLabelOrdered(BinaryTree<E> tree,Comparator<E> cmp){
			return switch (tree) {
			case BEmpty<E> t->Optional.empty();
			case BLeaf<E> t->Optional.of(t.label());
			case BTree<E> t when t.right() instanceof BEmpty<E> tl -> Optional.of(t.label());
			case BTree<E> t when t.right() instanceof BLeaf<E> tl -> Optional.of(t.label());
			case BTree<E> t when t.right() instanceof BTree<E> tl -> maxLabelOrdered(tl,cmp);
			};
		}
		
		
		// comprobar si un arbol binario no ordenado contiene la etiqueta label, recursivo
		
		public static <E> Boolean containsLabelR(BinaryTree<E> tree,E label) {
			return switch(tree) {
			case BEmpty<E> t->false;//  pensar antes de poner esto, verlo cuando hagamos el caso recursivo, si lo pongo un true por el or de abajo arrastra el true siempre da igual lo que le metamos, si hay un and y pongo false se arrastraria el false siempre
			case BLeaf<E> t-> t.label().equals(label);
			case BTree<E> t->t.label().equals(label) || containsLabelR(t.left(), label) || containsLabelR(t.right(), label);
			};
		}
		
		
		// comprobar si un arbol binario no ordenado contiene la etiqueta label, iterativo
		
//		public static <E> Optional<E> containsLabelIt(BinaryTree<E> tree,E label){
//			return tree.stream().filter(t->!t.isEmpty()).map(t->t.getLabel()).anyMatch(lb->lb.equals(label));
//
//		}
		
		// comprobar si un arbol binario ordenado contiene la etiqueta label, recursivo usamos una busqueda binaria
				
		public static <E> Boolean containsLabelOrdered(BinaryTree<E> tree,E label,Comparator<E> cmp) {
			return switch(tree) {
			case BEmpty<E> t->false;
			case BLeaf<E> t-> t.label().equals(label);
			case BTree<E> t when cmp.compare(label, t.label()) == 0 -> true;
			case BTree<E> t when cmp.compare(label, t.label()) < 0 -> containsLabelOrdered(t.left(),label,cmp);//llamadas recursivas para pasar a la de la izquierda en caso de que sea menor
			case BTree<E> t when cmp.compare(label, t.label()) > 0 -> containsLabelOrdered(t.right(),label,cmp); //llamadas recursivas para pasar a la de la derecha en caso de que sea mayor
			};
		}
		
		
		public static <E> Integer contarRepetidos(Tree<E> t,E x) {
			return switch(t) {
			
			case TEmpty<E> tree->0;
			case TLeaf<E> tree-> tree.label().equals(x) ? 1:0;
			case TNary <E> tree->(tree.label().equals(x)? 1:0)+ tree.children().stream().mapToInt(ch-> contarRepetidos(ch,x)).sum();
			};
		}
		
		// muy importante los en los arboles ponerse en todos los casos
		public static <E> Long contarRepetidosIterativo(Tree<E> t,E x) {
			return t.byDepth().filter(e->!e.isEmpty() && e.optionalLabel().get().equals(x)).count(); // saco etiquetas opcionales label
		}
		
		// ver si 2 arboles binarios son iguales
		
//		public static <E> Boolean iguales (BinaryTree<E> t1,BinaryTree<E> t2) {
//			
//			return switch(t1) {
//				case BEmpty<E> r1 when t2 instanceof BEmpty<E> r2 ->true;
//				case BLeaf<E> t->Optional.of(t.label());
//				case BTree<E> t when t.right() instanceof BEmpty<E> tl -> Optional.of(t.label());
//				case BTree<E> t when t.right() instanceof BLeaf<E> tl -> Optional.of(t.label());
//				case BTree<E> t when t.right() instanceof BTree<E> tl -> maxLabelOrdered(tl,cmp);
//			};
//			
//		}
		
		//ejercicios
		
		// 1. buscar los nodos que tengan 2 hijos no vacios y ver si en las etiquetas de esos nodos su suma es igual que las de las raices de esos 2 hijos
		
		public static  Boolean sumaEtiquetas(BinaryTree<Integer> tree) {
			//comprobar que no esten vacias
			return switch(tree) {
				case BEmpty<Integer> t->true;// porque no tiene 2 hijos no vacios que no cumplan la condicion
				case BLeaf<Integer> t->true;// porque no tiene 2 hijos no vacios que no cumplan la condicion
				case BTree<Integer> t when (t.left() instanceof BEmpty left) || (t.right() instanceof BEmpty right) -> sumaEtiquetas(t.left()) && sumaEtiquetas(t.right());
				case BTree<Integer> t->{
					Boolean r=t.label()==t.left().optionalLabel().get() +t.right().optionalLabel().get();
					yield r && sumaEtiquetas(t.left()) && sumaEtiquetas(t.right());
				}
			};
		}
		
		
		//4. se puede hacer de muchas formas en iterativo, iterador por niveles, bylevel devuelve treeLevel
		
		// iterativo, si se que tiene etiqueta le puede poner get 
		
		public static <E> Map<Integer,List<E>> numeroParDeHijosPorNiveles(Tree<E> tree){
			Map<Integer,List<E>> map= new HashMap<Integer,List<E>>();
			
			List<TreeLevel<E>> l=tree.byLevel()
					.filter(tl->tl.tree().childrenNumber()% 2==0).toList();// ista con las etiquetas de los nodos que se encuentran en el nivel ese y que tienen un numero paro de hijos

			for(TreeLevel<E>tl:l) {
				if(map.containsKey(tl.level())) {
					map.get(tl.level()).add(tl.tree().optionalLabel().get());
				}else{
					List<E> list=new ArrayList<E>();
					list.add(tl.tree().optionalLabel().get());
					map.put(tl.level(), list);
				}
			}
			return map;
		}
		
		// recursivo, 2 metodos uno para inicializar y otro de las llamadas recursivas
		
		public static <E> Map<Integer,List<E>> numeroParDeHijosPorNivelesRecursivo(Tree<E> tree) {
			Map<Integer,List<E>> map= new HashMap<Integer,List<E>>();
			int nivel=0;
			numeroParDeHijosPorNivelesRecursivo(tree,nivel,map);
			return map;
			
		}
		
		private static <E> void numeroParDeHijosPorNivelesRecursivo(Tree<E> tree,int nivel,Map<Integer,List<E>> map) {
			
			switch(tree) {
			case TEmpty<E> t:
				break;
			case TLeaf<E> t:
				break;
			
			case TNary<E> t:
				if(t.childrenNumber() %2==0) {
					if(map.containsKey(nivel)) {
						map.get(nivel).add(t.label());
					}else {
						List<E> list= new ArrayList<E>();
						list.add(t.label());
						map.put(nivel, list);
					}
				}
			for(Tree<E> hijo :t.children()) {
				numeroParDeHijosPorNivelesRecursivo(hijo,nivel+1,map);
			}
		}
			
		}
			
		

		
		
		// arbol de sumas de otro arbol, una etiqueta es el resultado de la suma de las etiquetas de abajo, lo de arriba es la suma de los niveles de abajo
		
		// pillamos las de abajo del todo y sumamos y lo ponemos en el de arriba y asi con lo demas y ese es el arbol nuevo que piden
		// caso empty-> crear empty
		//caso bleaf-> crear hoja misma etiqueta
		// caso btree-> llamo recursivamente al izq y al derecho, creo esos 2
		// creo binario (etiqueta suya propia(label)+ l.izq+l.der,izq,derecho) llamada recursiva
		// l.izq y l.der son optional porque no se sabe si estan vacios (empty) se pone orElse(0) para que ponga 0 si es empty
		
		
		public static BinaryTree<Integer> sumas(BinaryTree<Integer> tree){
			return switch(tree) {
			case BEmpty<Integer> t-> BinaryTree.empty();
			case BLeaf<Integer> t-> BinaryTree.leaf(t.label());
			case BTree<Integer> t-> {
				BinaryTree<Integer> sumaIzq =sumas(t.left());
				BinaryTree<Integer> sumaDer =sumas(t.right());
				yield BinaryTree.binary(t.label()+sumaIzq.optionalLabel().orElse(0)+sumaIzq.optionalLabel().orElse(0), sumaIzq, sumaDer);
			}
			};
		}
		
		// entran 2 arboles binarios y comprobar si son simetricos y que la suma de las raices de los nodos hijos sea mayor que la del padre, para todos los nodos
		
		// 2 vacios true
		// 2 hojas comparo las etiquetas y ver si son simetricas
		// caso binario-> si son iguales las etiquetas;
		//y recursiva 
		
		public static Boolean simetricosYSumaHijosMayor(BinaryTree<Integer> tree1,BinaryTree<Integer> tree2) {
			return switch(tree1) {
			case BEmpty<Integer> t1 when tree2 instanceof BEmpty<Integer> t2 -> true;
			case BLeaf<Integer> t1 when tree2 instanceof BLeaf<Integer> t2 -> t1.label() ==t2.label();
			case BTree<Integer> t1 when tree2 instanceof BTree<Integer> t2 -> t1.label() ==t2.label()
					&& simetricosYSumaHijosMayor(t1.left(), t2.right())
					&& simetricosYSumaHijosMayor(t1.right(), t2.left())
					&& t1.label() > t1.left().optionalLabel().orElse(0)+t1.right().optionalLabel().orElse(0)
					&& t2.label() > t2.left().optionalLabel().orElse(0)+t2.right().optionalLabel().orElse(0);
				default-> false;
			
			};
		}
		
		
		// se recibe como entrada arbol n-ario , del camino mas largo que haya hacer una lista con las etiquetas
		//funcion
		/*List<Integer> l= new;
		caminomaslargo(tree,l)
		return l;*/
		
	
		//llamadas recursivas
		
		public static void caminoMasLargo(Tree<Integer> tree,List<Integer> caminoAcumulado) {
			switch(tree) {
			case TEmpty<Integer> t:
				break;
			case TLeaf<Integer> t:
				break;
			case TNary<Integer> t:
				caminoAcumulado.add(t.label());
			
			// mejor resultado hasta el momento
			int mayorSize=caminoAcumulado.size();
			List<Integer> res= new ArrayList<Integer>(caminoAcumulado);
			
			// algun hijo lo supera?
			
			for(Tree<Integer> child:t.children()) {
				List<Integer> caminoHijo= new ArrayList<Integer>(caminoAcumulado);
				caminoMasLargo(child,caminoHijo);
				if(caminoHijo.size()> mayorSize) {
					res=caminoHijo;
					mayorSize=caminoHijo.size();
				}
				
			}
			caminoAcumulado=res;
			
		}
			
		}
		//caminoAcumulado=res;// al final
	
		
		public static Map<Integer, List<Integer>> agrupaMultiplos(Tree<Integer> t, List<Integer> l){
			Map<Integer, List<Integer>> m=new HashMap<Integer, List<Integer>>();
			agrupaMultiplos(t,l,m);
			return m;
		}
		
		
		private static void agrupaMultiplos(Tree<Integer> t, List<Integer> l,Map<Integer, List<Integer>> m){
			switch(t) {
			case TEmpty<Integer> tr:
				break;
			case TLeaf<Integer> tr:
				for(Integer n: l) {
					if(tr.label()%l.get(n)==0) {
						if(!m.containsKey(l.get(n))) {
							m.put(n, new ArrayList<Integer>());
						}
						m.get(n).add(tr.label());
			
					}
				}
			break;
			case TNary<Integer> tr:
				for(Tree<Integer> child:t.children()) {
					agrupaMultiplos(child,l,m);
				}
				
			};
			
		}
		
		public static record Tupla(Boolean b,Integer s) {
			
			public static Tupla of(Boolean b,Integer s) {
				return new Tupla(b,s);
			}
		}
		
		
		public static Boolean EjercicioArbol (BinaryTree<Integer> t) {
			return esEquiponderado(t).b();
		}
		
		private static Tupla esEquiponderado(BinaryTree<Integer> t) {
			Tupla res;
			switch(t) {
			case BEmpty<Integer> tr:
				res=Tupla.of(true, 0);
			break;
			case BLeaf<Integer> tr:
				res=Tupla.of(true, tr.label());
			break;
			case BTree<Integer> tr:
				Tupla r1=esEquiponderado(tr.left());
				Tupla r2=esEquiponderado(tr.right());
				res= Tupla.of(r1.b()&&r2.b() && r1.s()==r2.s(),r1.s()+r2.s()+tr.label());
				break;
			
			};
			return res;
			
		}
		
		
//		public static record Tupla2(Integer suma, List<Integer> camino) {
//			
//			public static Tupla2 of(List<Integer> camino) {
//				Integer suma = camino.stream().reduce(0, (x,y)-> x+y);
//				return new Tupla2(suma,camino);
//				}
//			
//				public static Tupla2 of(Integer suma, List<Integer> camino) {
//				return new Tupla2(suma,camino);
//				}
//		}
//		
//		public static List<Integer> camino(Tree<Integer> tree) {
//			Tupla2 t=recursivo(tree);
//			return t!=null?t.camino():null;
//		}
//		
//		private static Tupla2 recursivo(Tree<Integer> tree) {
//			return switch(tree) {
//			case TEmpty<Integer> t->null;
//			case TLeaf<Integer> t && t.label()%2==0 -> null;
//			case TLeaf<Integer> t && t.label()%2!=0 -> {
//				List<Integer> copia = new ArrayList<>();
//				copia.add(t.label());
//				yield Tupla.of(t.label(),copia);
//				}
//			case TNary<Integer> t && t.label()%2==0 -> null;
//			case TNary<Integer> t && t.label()%2!=0-> {
//				Tupla minCamino = t.elements().stream()
//				.map(ch -> recursivo(ch))
//				.filter(x -> x!=null)
//				.min(Comparator.comparing(x -> x.suma()))
//				.orElse(null);
//				Tupla res = null;
//				if (minCamino!=null) {
//						minCamino.camino.add(0, t.label());
//						res = Tupla.of(minCamino.suma() + t.label(),
//								minCamino.camino);
//				}
//				yield res;
//				}
//
//			
//			};
//		}
		
		
		public static List<Integer> numeroNodos (BinaryTree<Integer> t) {
			List<Integer> l= new ArrayList<Integer>();
			llamadasRecursivas(t,0,l);
			return l;
		}
		
		private static int llamadasRecursivas(BinaryTree<Integer> t,int nivel,List<Integer> l) {
			
			if(l.size()<= nivel) {
				l.add(0);
			}
			
			return switch(t) {
			case BEmpty<Integer> tr->0;
			case BLeaf<Integer> tr->{
				if(tr.label()>nivel) {
					l.set(nivel, l.get(nivel)+1);
				}
				yield tr.label();
			}
			case BTree<Integer> tr->{
				
				int r1= llamadasRecursivas(tr.left(),nivel+1,l);
				int r2= llamadasRecursivas(tr.right(),nivel+1,l);
				
				if(tr.label()> nivel && tr.label()> r1+r2) {
					l.set(nivel, l.get(nivel)+1);
				}
				yield tr.label();
			}
			
		};
			
	}
		
		public static record Producto(String nombre,Double precio,Set<String> funcionalidades) {
			
			public static Producto of(String nombre,Double precio,Set<String> funcionalidades) {
				return new Producto(nombre,precio,funcionalidades);
			}
			
		}
		
	public static Set<Producto>	conjuntoPrecios(BinaryTree<Producto> bt,Double precioMax,Set<String> fc){
		
		Comparator<Producto> cmp=Comparator.comparing(Producto::precio);
		return conjuntoPrecios(bt,precioMax,fc,cmp,new TreeSet<>(cmp));
		
	}
	
	private static Set<Producto> conjuntoPrecios(BinaryTree<Producto> bt,Double precioMax,Set<String> fc,Comparator<Producto> cmp,Set<Producto> ac){
		
		switch(bt) {
		case BEmpty<Producto> t:
			break;
		case BLeaf<Producto> t:
			if(t.label().precio()<=precioMax &&t.label().funcionalidades().containsAll(fc)) {
					ac.add(t.label());	
			}
		break;
		case BTree<Producto> t:
			if(t.label().precio()<=precioMax) {
				if(t.label().funcionalidades().containsAll(fc)) {
					ac.add(t.label());
				}
				conjuntoPrecios(t.left(),precioMax,fc,cmp,ac);
				conjuntoPrecios(t.right(),precioMax,fc,cmp,ac);
				
			}else {
				conjuntoPrecios(t.left(),precioMax,fc,cmp,ac);
			}
			
		};
		return ac;
	}
	
	public static Set<Producto> conjuntoPrecios2(BinaryTree<Producto> bt, Double
			precioMax, Set<String> fc) {
			Set<Producto> res = new
			TreeSet<>(Comparator.comparing(Producto::precio));
			switch(bt) {
			case BEmpty<Producto> t:
			break;
			case BLeaf<Producto> t:
			if(t.label().precio()<=precioMax &&t.label().funcionalidades().containsAll(fc)) {
				res.add(t.label());
			}
	
			break;
			case BTree<Producto> t:
			if(t.label().precio()<=precioMax) {
			if(t.label().funcionalidades().containsAll(fc)) {
				res.add(t.label());
			}
			res.addAll(conjuntoPrecios2(t.left(), precioMax, fc));
			res.addAll(conjuntoPrecios2(t.right(), precioMax, fc));
			} else
			res.addAll(conjuntoPrecios2(t.left(), precioMax, fc));
			};
			return res;
			}
	
	
		
		
		
		
		
		
	
	

}
