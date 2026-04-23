package ejercicios;
import java.util.Scanner;
public class ejercicio16 {
	
	static Scanner entrada = new Scanner(System.in);
	
	static public String[] cargarJugadores( String[] Jugadores){
		System.out.println("Coloca los jugadores aca: ");
		for (int i = 0; i < Jugadores.length; i++) {
		Jugadores[i] = entrada.next();
		}
		
		return Jugadores;
	}
	
	static public void mostrarJugadores(String[] Jugadores){
			System.out.println("Jugadores: ");
			for (int i = 0; i < Jugadores.length; i++) {
			System.out.println(Jugadores[i]);
			}
	}
	
	public static void main(String[] args) {
		String[] jugadores = new String[8];
		
		jugadores = cargarJugadores(jugadores);
		mostrarJugadores(jugadores);
	}
}
