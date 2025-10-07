package estrutura_condicional;

import java.util.Scanner;

public class IfElse {

	public static void main(String[] args) {
	
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Informe a sua idade:");
		int idade = scan.nextInt();
		
		if (idade >= 18 && idade < 65) { 
			System.out.println("Voto obrigatório.");
		} else if (idade >= 16) {
			System.out.println("Voto facultativo.");
		} else {
			System.out.println("Não pode votar.");
		}
		
//		if (idade >= 16 && idade < 18 || idade >= 65) {
//			System.out.println("Voto facultativo.");
//		} else if (idade >= 18 && idade < 65) {
//			System.out.println("É obrigatório votar!");
//		} else {
//			System.out.println("Não pode votar!");
//		}
		
	} 

}
