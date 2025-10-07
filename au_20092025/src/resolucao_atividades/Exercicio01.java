package resolucao_atividades;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		// comentários de linha

		/*
		 * comentários de bloco - (/* ... * /)
		 */

		/*
		 * - OS 5 Q'S DO PROBLEMA - 
		 * Qual é o problema? 
		 * Quais entradas? 
		 * Quais as regras?
		 * Quais as saídas/lógica? 
		 * Quais casos de teste?
		 */

		// TODO: 01. Leia dois números inteiros e exiba o maior deles.

		// O que se pede?
		// Leia dois números inteiros e exiba o maior deles
		Scanner scan = new Scanner(System.in);
		
		while (true) {
		// Quais entradas?
		// Dois números inteiros
			System.out.println("Digite o primeiro número inteiro:");
			int numero1 = scan.nextInt();
			
			System.out.println("Digite o segundo número inteiro:");
			int numero2 = scan.nextInt();
			
		// Quais as regras?
		// Exibir o maior número
		
		// Quais as saídas/lógica?
		// Comparar os dois números e exibir o maior
//		if (numero1 > numero2) {
//			System.out.println("O maior número é: " + numero1);
//		} else {
//			System.out.println("O maior número é: " + numero2);
//		}
		
			int resultado = Math.max(numero1, numero2);
			System.out.println(resultado);
			
			System.out.println("Deseja continuar? (sim/não)");
			String resposta = scan.next(); 
			
			if(resposta.equalsIgnoreCase("não")) {
				break;
			}
		}
		
		// Quais casos de teste?
		// Caso 1: Números diferentes (5, 10) -> Saída: 10
		// Caso 2: Números iguais (7, 7) -> Saída: 7
		// Caso 3: Números negativos (-3, -1) -> Saída: -1

		
		
		
		
		
		
		
		
	}

}
