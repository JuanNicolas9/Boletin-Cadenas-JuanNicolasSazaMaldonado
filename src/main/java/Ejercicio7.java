package main.java;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Inserta un texto por líneas (deja una línea vacía para terminar): ");
		String texto = "";
		String linea = sc.nextLine();
		boolean seguirLeyendo = true;

		while (seguirLeyendo) {
			if (linea.length() == 0) {
				seguirLeyendo = false;
			} else {
				if (texto.length() > 0) {
					texto += "\n";
				}
				texto += linea;
				linea = sc.nextLine();
			}
		}

		String resumen = contarElementos(texto);
		System.out.println(resumen);
	}

	public static String contarElementos(String texto) {
		int palabras = 0;
		int frases = 0;
		int parrafos = 0;
		String resultado = "Palabras: 0, Frases: 0, Párrafos: 0";

		boolean enPalabra = false;
		boolean enFrase = false;
		boolean enParrafo = false;

		for (int i = 0; i < texto.length(); i++) {
			char actual = texto.charAt(i);

			if (actual == '\n') {
				enPalabra = false;
				enFrase = false;
				enParrafo = false;
			} else {
				if (!enParrafo) {
					parrafos++;
					enParrafo = true;
				}

				if (actual == '.') {
					enPalabra = false;
					enFrase = false;
				} else {
					if (!enFrase) {
						frases++;
						enFrase = true;
					}
					if (actual == ' ' || actual == ',') {
						enPalabra = false;
					} else if (!enPalabra) {
						palabras++;
						enPalabra = true;
					}
				}
			}
		}		
		return resultado = "Palabras: " + palabras + ", Frases: " + frases + ", Párrafos: " + parrafos;
	}
}