package addaRecursion;

import java.util.List;

public class BusquedaBinaria {

	public static void main(String[] args) {
		System.out.println(busquedaBinariaRecursivo(List.of(1,2,3,4), 4));//empieza por el 0

	}
	
	public static Integer busquedaBinaria (List<Integer> l,Integer e) {//suponemos lista ordenada
		Integer i=0;
		Integer j=l.size();//suele salir aqui solo el size 
		Integer pos=-1;
		while(i<j  && pos==-1){//si no se me acaba la lista y no lo encuentro y si ya lo he encontrado (pos!=-1)
			Integer k=(i+j)/2;//elemento del medio
			if(l.get(k)>e) {
				j=k;//poner extremo superior en k porque el numero en la posicion k es mayor(mirar a la izquierda)
			
			}else if(l.get(k)<e) {
				i=k+1;//si pongo la i en k no pasa nada pero considero el mismo que he valorado al principio
			
			}else {
				pos=k;
			}	
		}
		return pos;
	}
	
	public static Integer busquedaBinariaRecursivo(List<Integer> l,Integer e) {
		Integer i=0;
		Integer j=l.size();
		Integer pos=-1;
		pos=busquedaBinariaRecursivo(l,e,i,j,pos);
		return pos;
	}
	private static Integer busquedaBinariaRecursivo(List<Integer> l,Integer e,Integer i,Integer j,Integer pos) {
		if(i<j &&pos==-1) {
			Integer k=(i+j)/2;
			if(l.get(k)>e) {
				j=k;
			
			}else if(l.get(k)<e) {
				i=k+1;
			
			}else {
				pos=k;
			}
			pos=busquedaBinariaRecursivo(l,e,i,j,pos);
		}
		return pos;
	}
	

}
