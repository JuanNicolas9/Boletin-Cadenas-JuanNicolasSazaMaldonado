package main.java;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce una cadena: ");
		String cadena = sc.nextLine();
		System.out.println("Elije las posiciones a mostrar (par o impar): ");
		String parImpar = sc.nextLine();

		imprimirCaracteresFor(cadena, parImpar);
		imprimirCaracteresWhile(cadena, parImpar);
		imprimirCaracteresDoWhile(cadena, parImpar);
	}

	public static void imprimirCaracteresFor(String cadena, String parImpar) {
		for (int i = 0; i < cadena.length(); i++) {
			if (parImpar.equals("par") && i % 2 == 0) {
				System.out.println(cadena.charAt(i));
			} else if (parImpar.equals("impar") && i % 2 != 0) {
				System.out.println(cadena.charAt(i));
			}
		}

	}

	public static void imprimirCaracteresWhile(String cadena, String parImpar) {
		int i = 0;
		while (i < cadena.length()) {
			if (parImpar.equals("par") && i % 2 == 0) {
				System.out.println(cadena.charAt(i));
			} else if (parImpar.equals("impar") && i % 2 != 0) {
				System.out.println(cadena.charAt(i));
			}
			i++;
		}
	}

	public static void imprimirCaracteresDoWhile(String cadena, String parImpar) {
		int i = 0;
		do {
			if (parImpar.equals("par") && i % 2 == 0) {
				System.out.println(cadena.charAt(i));
			} else if (parImpar.equals("impar") && i % 2 != 0) {
				System.out.println(cadena.charAt(i));
			}
			i++;
		} while (i < cadena.length());

	}
}
