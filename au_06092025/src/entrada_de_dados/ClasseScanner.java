package entrada_de_dados;

import java.util.Scanner;

public class ClasseScanner {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Informe a sua idade:");
		int idade = scan.nextInt();
		
		System.out.println("Digite seu nome:");
		String nome = scan.nextLine();
		
		System.out.println("Informe a sua altura:");
		double altura = scan.nextDouble();
		
		System.out.println("Nome: " + nome);
		System.out.println("Idade: " + idade);
		System.out.println("Altura: " + altura);
		

	}
}
