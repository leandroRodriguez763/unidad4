package ejercicio19;

public class ejercicio19 {

	public static void main(String[] args) {
		System.out.println("Esta es la tabla del buscaminas: "); // Una nota para el usuario
		
		// Crea una matriz para la funcion
		int[][] tabla = mostrarTablero();
		
		int minas = contarMinas(tabla);
		
	}
	
	// Esta función intentara mostrar el tablero por la matriz
	private static int[][] mostrarTablero() {
		
		//Mostrar tablero por un if
		int[][] tabla = new int[3][4];

		// recorrer con doble for
		for (int i=0; i<3; i++) {
			for (int j=0; j<3; j++) {
				System.out.print(tabla[i][j]);
				if (tabla[i][j] == 0) {
					tabla[0][2] = 1;
					tabla[1][2] = 1;
					tabla[2][0] = 1;
				}
			}
			System.out.println();
		}
	
		return tabla;
	}
//	
	private static int contarMinas(int[][] tablero) {
		int contador = 0;
		
		//Cuenta las minas y los suma en la variable del contador
		for (int i=0; i<3; i++) {
			for (int j=0; j<tablero.length; j++) {
					if (tablero[i][j] == 1) contador++;
				}
			}
		System.out.println("Minas encontradas: " +  contador);
		
		return contador;
	}
}
