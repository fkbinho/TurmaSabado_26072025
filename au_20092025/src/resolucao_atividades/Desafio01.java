package resolucao_atividades;

import java.util.Scanner;

public class Desafio01 {

	public static void main(String[] args) {
		/* TODO: Construir um programa que simule uma operação de 
			 	caixa eletrônico.
				1. Sacar
				2. Depositar
				3. Consultar Saldo
				Exiba o saldo após as operações.
		 */
		
		Scanner scan = new Scanner(System.in);
		
		double saldo = 1000.0;
		
		System.out.println("Bem-vindo ao Caixa Eletrônico!");
		String menu = """
				Escolha uma opção:
				1. Sacar
				2. Depositar
				3. Consultar Saldo
				""";
		System.out.print(menu);
		int opcao = scan.nextInt();
		
		switch(opcao) {
		case 1 -> {
			System.out.println("Informe o valor para o saque:");
			double saque = scan.nextDouble();
			
			if (saque >= 0 && saque <= saldo) {
				saldo -= saque; // saldo = saldo - saque;
				System.out.println("Saque realizado com sucesso.");
				System.out.printf("Seu saldo é: R$%.2f %n", saldo);
			} else {
				System.out.println("Valor inválido!");
			}
		}
		case 2 -> {
			System.out.println("Informe o valor para o deposito:");
			double deposito = scan.nextDouble();
			
			if (deposito > 0) {
				saldo += deposito; // saldo = saldo + deposito;
				System.out.println("Depósito realizado com sucesso.");
				System.out.printf("Seu saldo é: R$ %.2f", saldo);
			} else {
				System.out.println("Valor inválido!");
			}
		}
		case 3 -> System.out.printf("Saldo: R$ %.2f", saldo);
		default -> System.out.println("Opção inválida.");
		}

		
		
		
		
		
		
		
		
	}

}
