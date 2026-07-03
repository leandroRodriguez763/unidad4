package Ejercicio20;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/* En resumen, ArrayList es como una caja espec�fica que puede cambiar de tamaño segun 
 * lo que guardes dentro, mientras que List es como un conjunto de instrucciones que te dice 
 * como usar cualquier tipo de caja que pueda guardar cosas.*/

public class ejercicio20 {

	public static void main(String[] args) {
		
		ArrayList<String> listaCancionesIng = cargarLista();
		
		mostrarLista(listaCancionesIng);
		
	}
	
	private static ArrayList<String> cargarLista() {
		Scanner scanner = new Scanner(System.in);
		
        // Creamos una lista vacia
        ArrayList<String> listaCanciones = new ArrayList<>();
	
        // Solicitamos al usuario ingresar elementos hasta que ingrese "fin"
		System.out.println("Ingrese canciones a la lista (escriba 'fin' para terminar):");
        String canciones = scanner.nextLine();
		
		while (!canciones.equalsIgnoreCase("fin") ) { 
			listaCanciones.add(canciones);
            canciones = scanner.nextLine();
        }
			
		return listaCanciones;
	}
	
	private static void mostrarLista ( ArrayList<String> listaCanciones) {
		
        // Imprimimos la lista
		System.out.println("Canciones agregadas: ");
        for (String Lista : listaCanciones) {
            System.out.println("- " + Lista);
        }
		
	}
	
}
