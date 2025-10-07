package metodos;

import java.util.Scanner;

public class Metodo {
	
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite um número inteiro:");
		int numero = scan.nextInt();
		
		parOuImpar(numero);
		
	}

	public static void parOuImpar(int numero) {
		if (numero % 2 == 0) {
			System.out.println("Par.");
		} else {
			System.out.println("Ímpar.");
		}
	}

}
