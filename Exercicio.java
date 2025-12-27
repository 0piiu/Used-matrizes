package application;

import java.util.Locale;
import java.util.Scanner;


public class Exercicio {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
			int[] coord;
			int number;
			
			System.out.print("Enter with number of lines: ");
			int lines = sc.nextInt();
			
			System.out.print("Enter with number of Collums: ");
			int collums = sc.nextInt();
		
			int matriz [] [] = new int [lines] [collums];
			
			System.out.println();
			
			System.out.println("Enter of the matriz");
			
			for(int i = 0; i<matriz.length; i++) {
				for (int j = 0; j<matriz[i].length; j++) {
					
					matriz[i][j] = sc.nextInt();
				}
			}
			
			
			System.out.println();

			
			System.out.print("Enter with Number for find: ");
			number = sc.nextInt();
			
			
			System.out.println();
			
			coord = position(matriz , number);
			
			if (coord == null) {
				System.out.println("Number not found");
			}else {
				int i = coord[0];
				int j = coord[1];
				
				System.out.println("Posição: " + i + " " + j);
				 
				System.out.println();
				
				if(i > 0) {
					System.out.println("Upper " + matriz[i-1][j]);
				}
				System.out.println();
				if(i > 0) {
					System.out.println("Under " + matriz[i+1][j]);
				}
				System.out.println();
				if(j > 0) {
					System.out.println("Left " + matriz[i][j-1]);
				}
				System.out.println();
				if(j < matriz[i].length -1) {
					System.out.println("Right " + matriz[i][j+1]);
				}
			}
			
			
		sc.close();
	}
	
	
	public static int [] position (int matriz [] [], int number){ // FUNÇÃO PARA RETORNO DE POSIÇÃO DO NUMERO DIGITADO
		
		for (int i=0; i < matriz.length; i++) {
			for(int j=0; j<matriz[i].length; j++) {
				if (matriz [i] [j] == number) {
					int [] coordenadas = {i, j};
					return coordenadas;
					}
				}
		}
		return null;
	}
	
}
