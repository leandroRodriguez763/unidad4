package ejercicio17;

import java.util.Scanner;

public class ejercicio17 {
	
	//Función principal
		public static void main(String[] args) {
			mostrar_Pro_Ma_Me(ingresarDatos());
		}
	
	private static void mostrar_Pro_Ma_Me(int[] numero) {
		System.out.println("Promedio: " + buscarPromedio(numero));
		System.out.println("Numero mayor: " + buscarMayor(numero));
		System.out.println("Numero menor: " + buscarMenor(numero));
		
	}
	
	private static int buscarMenor(int[] numero) {
		
		int menor = numero[0];
		for (int n : numero) {
			if (n < menor) menor = n;
			}
		
		return menor;
	}

	// calcular promedio
	private static int buscarPromedio(int[] numero) {
		int suma = 0;
			for (int n : numero) {
				suma += n;
			}
		double promedio = (double) suma / numero.length;
		
		return (int) promedio;
	}
	


	//ingresa 5 números enteros
	public static int[] ingresarDatos() {
		Scanner entrada = new Scanner(System.in);
		int[] numero = new int [5];
		System.out.println("ingresa 5 numeros enteros no negativos");
		for(int i = 0; i < numero.length; i++) {
		numero[i] = entrada.nextInt();
		}
		
		System.out.println("Numeros ingresados: ");
		for(int i = 0; i < numero.length; i++) {
		System.out.println("numero " + (i+1) + ": " + numero[i]);
		}
		
		return numero; 
		}
	
	
	public static int buscarMayor(int[] numero) {
		
		int mayor = numero[0];
		for (int n : numero) {

			if (n > mayor) mayor = n;

			}
		return mayor;
	}
}
