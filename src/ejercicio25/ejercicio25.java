package ejercicio25;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ejercicio25 {
	
	static Scanner entrada = new Scanner(System.in);

	static HashMap<String, Integer> producto = new HashMap<>();

	public static void main(String[] args) {

		producto.put("Leche", 10);
		producto.put("harina", 8);			
		menu(producto);
	}

	static void agregarProducto(HashMap<String, Integer> producto) {
		System.out.print("Nombre de el producto: ");
		String ingProducto = entrada.nextLine();
		if (producto.containsKey(ingProducto)) {
			System.out.println("Ese producto ya existe.");
		} else {
			System.out.print("Cuantos? ");
			int cant = entrada.nextInt();
			entrada.nextLine();
			producto.put(ingProducto, cant);
			System.out.println("Producto agregada.");
		}
	}

	static void actualizarProducto(HashMap<String, Integer> notas) {
		System.out.print("Producto a modificar: ");
		String ingProducto = entrada.nextLine();
		if (notas.containsKey(ingProducto)) {
			System.out.print("Nuevo Producto: ");
			int cant = entrada.nextInt();
			entrada.nextLine();
			notas.put(ingProducto, cant);
			System.out.println("Producto actualizado.");
		} else {
			System.out.println("No se encontró ese Producto.");
		}
	}

	static void consultarProducto(HashMap<String, Integer> producto) {
		System.out.print("Producto a buscar: ");
		String ingProducto = entrada.nextLine();
		if (producto.containsKey(ingProducto)) {
			System.out.println(ingProducto + " → " + producto.get(ingProducto));
		} else {
			System.out.println("No se encontró ese producto.");
		}
	}

	static void mostrarProducto(HashMap<String, Integer> producto) {
		System.out.println("--- Productos ---");
		for (String clave : producto.keySet()) {
		    System.out.println(clave + " → " + producto.get(clave));
		}
	}

	static void menu(HashMap<String, Integer> producto) {
		int opcion;
		
		System.out.println("Elija una de las opciones dentro del rango");
		
		do {
			System.out.println("\n1. Agregar producto");
			System.out.println("2. Actualizar producto");
			System.out.println("3. Consultar producto");
			System.out.println("4. Ver producto completo");
			System.out.println("0. Salir");
			System.out.print("Opción: ");
			opcion = entrada.nextInt();
			entrada.nextLine();
			if (opcion == 1)
				agregarProducto(producto);
			else if (opcion == 2)
				actualizarProducto(producto);
			else if (opcion == 3)
				consultarProducto(producto);
			else if (opcion == 4)
				mostrarProducto(producto);
		} while (opcion != 0);
	}
	


}
