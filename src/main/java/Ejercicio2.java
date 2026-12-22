package main.java;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String numero = "";
		boolean esValido = true;
		
		do {
		esValido = true;
		System.out.print("Inserta un número válido: ");
		numero = sc.nextLine().trim();
			for (int i = 0; i < numero.length() && esValido; i ++) {
				if (!Character.isDigit(numero.charAt(i))) {
					System.out.println("No es válido");
					esValido = false;
				}
			}
		} while (!esValido);
		
		boolean divisible = esDivisiblePorTres (numero);
		System.out.println(divisible);
	}
	public static boolean esDivisiblePorTres(String numero) {
		int suma = 0;
		boolean esDivisible = false;

		for (int i = 0; i < numero.length(); i++) {
			suma += Character.getNumericValue(numero.charAt(i));
		}
		while (suma >= 10) {
		    String textoSuma = String.valueOf(suma);
		    int nuevaSuma = 0;
		    for (int j = 0; j < textoSuma.length(); j++) {
		        nuevaSuma += Character.getNumericValue(textoSuma.charAt(j));
		    }
		    suma = nuevaSuma;
		}
		if (suma == 0 || suma == 3 || suma == 6 || suma == 9) {
			esDivisible = true;
		}
		return esDivisible;
	}
}