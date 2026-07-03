package ejercicio23;

import java.util.Scanner;

import java.util.Stack;

public class ejercicio23 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Stack<Character> pila = new Stack<>();

		System.out.println("Ingrese una palabra");
		String palabra = scanner.next();
		
		cargarPalabra(palabra, pila);
		
		String invertido = invertirPalabra(pila);
		
		System.out.println("Palabra invertida: " + invertido);
		
	}

	private static void cargarPalabra(String palabra, Stack<Character> pila) {
		for (int i = 0; i<palabra.length(); i++) {
			pila.push(palabra.charAt(i));
		}
	}
	
	private static String invertirPalabra(Stack<Character> pila) {
		
		String invertido = "";
		
		while (!pila.isEmpty()) {
			invertido += pila.pop();
		}
		
		return invertido;
	}
	
	
	
}
