package application;

import java.util.Locale;
import java.util.Scanner;

public class Project {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		int[][] testMatriz = new int[n][n];

		for (int i = 0; i < testMatriz.length; i++) {
			for (int j = 0; j < testMatriz[i].length; j++) { // a PROPRIEDADE LENGTH DE COLUNA NESSA CASO USA COMO BASE
																// A QUANTIDADE DE "CASAS" OCUPADAS NAQUELA LINHA, POR
																// CONTA DISSO, "[I].LENGTH", PARA USAR COMO "BASE"
				testMatriz[i][j] = sc.nextInt();
			}
		}
		
		System.out.println("Main diagonal:");

		for (int i = 0; i < testMatriz.length; i++) {
			System.out.print((testMatriz[i][i] + " "));
		}

		System.out.println();

		int count = 0;

		for (int i = 0; i < testMatriz.length; i++) {
			for (int j = 0; j < testMatriz[i].length; j++) {
				if (testMatriz[i][j] < 0) {
					count += 1;
				}
			}
		}

		System.out.println("Negative Numbers = " + count);

		sc.close();

	}

}
