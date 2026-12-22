package main.java;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserta la frase: ");
		String frase = sc.nextLine();
		System.out.println("Inserta la palabra a buscar: ");
		String palabraBuscar = sc.nextLine();
		System.out.println("Inserta la palabra de reemplazo: ");
		String palabraReemplazar = sc.nextLine();
		System.out.println("Inserta el máximo de reemplazos: ");
		int maxReemplazos = Integer.valueOf(sc.nextLine());

		String resultado = buscarYReemplazar(frase, palabraBuscar, palabraReemplazar, maxReemplazos);
		System.out.println(resultado);
	}

	public static String buscarYReemplazar(String frase, String palabraBuscar, String palabraReemplazar, int maxReemplazos) {
		String resultado = "";

			int longitudFrase = frase.length();
			int longitudBuscar = palabraBuscar.length();
			int reemplazosHechos = 0;
			int i = 0;

			while (i < longitudFrase) {
				boolean coincide = true;
					
				if (!palabraBuscar.isEmpty() && reemplazosHechos < maxReemplazos && i + longitudBuscar <= longitudFrase) {
					int j = 0;
					while (j < longitudBuscar && coincide) {
						if (frase.charAt(i + j) != palabraBuscar.charAt(j)) {
							coincide = false;
						}
						j++;
					}
				} else {
					coincide = false;
				}
				if (coincide) {
					resultado += palabraReemplazar;
					reemplazosHechos++;
					i += longitudBuscar;
				} else {
					resultado += frase.charAt(i);
					i++;
				}
			}
		
		return resultado;
	}
}