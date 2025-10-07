package resolucao_atividades;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {

		// TODO: 03. Crie um programa que leia quatro números inteiros 
		// e diga qual o maior e o menor número dentre eles. 
		// Depois, calcule e mostre a diferença entre o maior e o menor.

		// O que se pede?
		// Leia quatro números inteiros e diga qual o maior e o 
		// menor número, e a diferença entre eles.
		Scanner scan = new Scanner(System.in);

		// Quais entradas?
		// Ler quatro números inteiros
		System.out.println("Digite o primeiro número inteiro:");
		int numero1 = scan.nextInt();
		
		System.out.println("Digite o segundo número inteiro:");
		int numero2 = scan.nextInt();
		
		System.out.println("Digite o terceiro número inteiro:");
		int numero3 = scan.nextInt();
		
		System.out.println("Digite o quarto número inteiro:");
		int numero4 = scan.nextInt();
		
		// Quais as regras?
		// Exibir o maior número, o menor número,
		// e a diferença entre eles

		// Quais as saídas/lógica?
		// Comparar os números e exibir o maior número, o menor número,
		// e a diferença entre eles
		
		int maior = 0;
		if (numero1 >= numero2 && numero1 >= numero3 && numero1 >= numero4) {
			maior = numero1;
		} else if (numero2 >= numero1 && numero2 >= numero3 && numero2 >= numero4) {
			maior = numero2;
		} else if (numero3 >= numero1 && numero3 >= numero2 && numero3 >= numero4) {
			maior = numero3;
		} else {
			maior = numero4;
		}

		System.out.println("O maior número é: " + maior);
		
		int menor;
		if (numero1 <= numero2 && numero1 <= numero3 && numero1 <= numero4) {
			menor = numero1;
		} else if (numero2 <= numero1 && numero2 <= numero3 && numero2 <= numero4) {
			menor = numero2;
		} else if (numero3 <= numero1 && numero3 <= numero2 && numero3 <= numero4) {
			menor = numero3;
		} else {
			menor = numero4;
		}
		System.out.println("O menor número é: " + menor);
		
		int diferenca = maior - menor;
		System.out.println("A diferença entre o maior e o menor é: " + diferenca);
		
		// 12, 12, 10, 11
		
		// Quais casos de teste?
		// Caso 1: Números diferentes (5, 10, 3, 8) -> Saída: Maior: 10, Menor: 3, Diferença: 7
		// Caso 2: Números iguais (7, 7, 7, 7) -> Saída: Maior: 7, Menor: 7, Diferença: 0
		// Caso 3: Números negativos (-3, -1, -4, -2) -> Saída: Maior: -1, Menor: -4, Diferença: 3

	}
}
