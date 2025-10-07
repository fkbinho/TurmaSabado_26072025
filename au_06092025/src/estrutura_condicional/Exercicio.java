package estrutura_condicional;

import java.util.Scanner;

public class Exercicio {

	public static void main(String[] args) {
		/* Faça um programa que informe se o
		 * número digitado é Ímpar ou Par
		 * */
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite um número:");
		int numero = scan.nextInt();
		
		if(numero % 2 == 0) {
			System.out.println("O número é par.");
		} else {
			System.out.println("O número é ímpar.");
		}

	}

}
