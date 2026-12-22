package main.java;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserta una cadena: ");
		String cadena = sc.nextLine();

		boolean resultado = esPalindromo(cadena);
		System.out.println(resultado);
	}

	public static boolean esPalindromo(String cadena) {
		boolean comprobar = false;

		String cadenaLimpia = cadena.replace(" ", "").toLowerCase();
		comprobar = true;
		int longitud = cadenaLimpia.length();
		for (int i = 0; i < longitud / 2 && comprobar; i++) {
			if (cadenaLimpia.charAt(i) != cadenaLimpia.charAt(longitud - 1 - i)) {
				comprobar = false;
			}
		}
		return comprobar;
	}
}