package main.java;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Inserta la primera cadena: ");
		String cadena1 = sc.nextLine();
		System.out.println("Inserta la segunda cadena: ");
		String cadena2 = sc.nextLine();

		boolean resultado = sonAnagramas(cadena1, cadena2);
		System.out.println(resultado);
	}

	public static boolean sonAnagramas(String cadena1, String cadena2) {
		boolean esAnagrama = false;

			String cadenaNueva1 = cadena1.replace(" ", "").toLowerCase();
			String cadenaNueva2 = cadena2.replace(" ", "").toLowerCase();

			if (!cadenaNueva1.isEmpty() && cadenaNueva1.length() == cadenaNueva2.length() && !cadenaNueva1.equals(cadenaNueva2)) {
				String restante = cadenaNueva2;
				boolean coincideTodo = true;

				for (int i = 0; i < cadenaNueva1.length() && coincideTodo; i++) {
					char actual = cadenaNueva1.charAt(i);
					boolean encontrada = false;
					String nuevoRestante = "";

					for (int j = 0; j < restante.length(); j++) {
						if (restante.charAt(j) == actual && !encontrada) {
							encontrada = true;
						} else {
							nuevoRestante += restante.charAt(j);
						}
					}
					if (encontrada) {
						restante = nuevoRestante;
					} else {
						coincideTodo = false;
					}
				}
				esAnagrama = coincideTodo;
			}
		
		return esAnagrama;
	}
}