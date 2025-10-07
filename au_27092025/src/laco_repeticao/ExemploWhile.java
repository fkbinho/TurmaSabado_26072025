package laco_repeticao;

import java.util.Scanner;

public class ExemploWhile {
	
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		String senhaCorreta = "Admin123";
		
		int tentativas = 0;
		while(true) {
			System.out.println("Digite o login:");
			String login = scan.next();
			
			System.out.println("Digite a senha:");
			String senha = scan.next();
			
			if(senha.equals(senhaCorreta)) {
				System.out.println("Acesso permitido!");
				break;
			} else {
				System.out.println("Login ou senha inválido.");
				tentativas++; // tentativas = tentativas + 1;
				
				if(tentativas == 3) {
					break;
				}
			}
		}

		if(tentativas == 3) {
			System.out.println("Senha bloqueada.");
		} else {
			System.out.println("Logado no sistema.");
		}
	}

}
