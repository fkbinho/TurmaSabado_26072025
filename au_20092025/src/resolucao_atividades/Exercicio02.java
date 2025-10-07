package resolucao_atividades;

import java.util.Scanner;

public class Exercicio02 {

	public static void main(String[] args) {

		// TODO: 01. Escreva um programa para encontrar o 
		// maior número dentre três números fornecidos pelo usuário.

		// O que se pede?
		// Leia 3 números inteiros e exiba o maior deles
		Scanner scan = new Scanner(System.in);
		
		// Quais entradas?
		// 3 números inteiros
		System.out.println("Digite o primeiro número inteiro:");
		int numero1 = scan.nextInt();
		
		System.out.println("Digite o segundo número inteiro:");
		int numero2 = scan.nextInt();
		
		System.out.println("Digite o terceiro número inteiro:");
		int numero3 = scan.nextInt();
		
		// Quais as regras?
		// Exibir o maior número
		
		// Quais as saídas/lógica?
		// Comparar os 3 números e exibir o maior

//		if (numero1 > numero2 && numero1 > numero3) {
//			System.out.println("O primeiro número é maior.");
//		} else if (numero2 > numero1 && numero2 > numero3) {
//			System.out.println("O segundo número é maior");
//		} else {
//			System.out.println("O terceiro número é maior");
//		}
		
		int maior = numero1;
		if (numero2 > maior) {
			maior = numero2;
		} 
		if (numero3 > maior) {
			maior = numero3;
		} 
		
		System.out.println("O maior número é: " + maior);
		
		// Quais casos de teste?
		// Caso 1: Números diferentes (5, 10, 3) -> Saída: 10
		// Caso 2: Números iguais (7, 7, 7) -> Saída: 7
		// Caso 3: Números negativos (-3, -1, -2) -> Saída: -1

		
		
		
		
		
	}

}
