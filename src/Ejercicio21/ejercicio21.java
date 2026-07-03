package Ejercicio21;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

public class ejercicio21 {

	public static void main(String[] args) {
		
		ArrayList<String> Nombres = cargarLista();
		
		mostrarLista(Nombres);
		
		String Ganador = sortearGanador(Nombres);
		
	}

	private static ArrayList<String> cargarLista() {
		Scanner scanner = new Scanner(System.in);
		
		ArrayList<String> nombresSorteo = new ArrayList<>();
		System.out.println("ingrese los nombres sortear (escriba 'fin' para terminar de listar: ");
        String nombres = scanner.nextLine();
		
		while (!nombres.equalsIgnoreCase("fin") ) { 
			nombresSorteo.add(nombres);
			nombres = scanner.nextLine();
        }
			
		return nombresSorteo;
		}
	
	private static ArrayList<String> mostrarLista(ArrayList<String> nombresSorteo) {
		System.out.println("Lista de los nombres en el sorteo: ");
		int cantidad = nombresSorteo.size(); // 3

		for (int i = 0; i < nombresSorteo.size(); i++) {
		System.out.println(nombresSorteo.get(i));
		}	
		
		return nombresSorteo;
		
	}
	
	private static String sortearGanador(ArrayList<String> nombresSorteo) {

	    Random random = new Random();

	    int indice = random.nextInt(nombresSorteo.size());

	    String ganador = nombresSorteo.get(indice);

	    System.out.println("Y el ganador es...");
	    System.out.println("Ganador: " + ganador);

	    return ganador;
	}
}
	