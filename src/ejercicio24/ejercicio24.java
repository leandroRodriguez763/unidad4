package ejercicio24;

import java.util.Queue;
import java.util.Scanner;
import java.util.LinkedList;

public class ejercicio24 {
	
	public static void main(String[] args) {
		
		Queue<String> Documentos = new LinkedList<>();
		
		crearDocumentos(Documentos);
		imprimirDocumentos(Documentos);
		
	}
	
	private static Queue<String> crearDocumentos( Queue<String> Documentos) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Ingrese nombres de documentos, escriba ´ímprimir´ para terminar");
		
        String nomDocumentos = scanner.nextLine();
		
		while (!nomDocumentos.equalsIgnoreCase("imprimir") ) { 
			Documentos.add(nomDocumentos);
			nomDocumentos = scanner.nextLine();
        }
		
		return Documentos;
	}
	
	private static Queue<String> imprimirDocumentos( Queue<String> Documentos) {
		
		if ( Documentos.isEmpty() ) {
			Documentos.poll();
		}
		
		System.out.println("Imprimido: " + Documentos);
		
		return Documentos;
		
	}

}
