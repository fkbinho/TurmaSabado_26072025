package laco_repeticao;

import java.util.Scanner;

public class LacoWhile {
	
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		/* Laço while
		 * while(condição) {
		 * 	  bloco de comando
		 * }
		 */
		int qtdRepeticao = 1;
		
		while (qtdRepeticao < 4) {
			
			qtdRepeticao++; // qtdRepeticao = qtdRepeticao + 1;
			
			System.out.println("Informe um número:");
			int numero = scan.nextInt();
			
			if(numero % 2 == 0) {
				System.out.println("É par.");
			} else {
				System.out.println("É impar.");
			}
			
		}
	}
	
}
