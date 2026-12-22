package main.java;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserta una cadena: ");
		String cadena = sc.nextLine();
		System.out.println("Inserta el patrón: ");
		String patron = sc.nextLine();

		boolean comprobar = startsWith(cadena, patron);
		System.out.println(comprobar);

		boolean comprobar2 = contains(cadena, patron);
		System.out.println(comprobar2);

		boolean comprobar3 = endsWith(cadena, patron);
		System.out.println(comprobar3);

	}

	public static boolean startsWith(String cadena, String patron) {
		boolean bandera = true;
		for (int i = 0; i < patron.length() && bandera; i++) {
			if (cadena.charAt(i) != patron.charAt(i)) {
				bandera = false;
			}
		}
		return bandera;
	}

	public static boolean contains(String cadena, String patron) {
		boolean encontrado = false;
		int j = 0;

		for (int i = 0; i < cadena.length() && !encontrado; i++) {
			if (cadena.charAt(i) == patron.charAt(j)) {
				j++;
				if (j == patron.length()) {
					encontrado = true;
				}
			} else {
				i -= j;
				j = 0;
			}
		}
		return encontrado;
	}

	public static boolean endsWith(String cadena, String patron) {
		boolean bandera = true;
		for (int i = 0; i < patron.length() && bandera; i++) {
			if (cadena.charAt(cadena.length() - 1 - i) != patron.charAt(patron.length() -1 - i)) {
				bandera = false;
			}
		}
		return bandera;
	}
}
