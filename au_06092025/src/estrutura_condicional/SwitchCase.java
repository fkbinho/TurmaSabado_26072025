package estrutura_condicional;

import java.util.Scanner;

public class SwitchCase {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Digite um número entre 1-7:");
		int numero = scan.nextInt();
		
		String mês = "";
		switch(numero) {
		case 1 -> mês = "Janeiro";
		case 2 -> mês = "Fevereiro";
		case 3 -> mês = "Março";
		case 4 -> mês = "Abril";
		case 5 -> mês = "Maio";
		case 6 -> mês = "Junho";
		case 7 -> mês = "Julho";
		case 8 -> mês = "Agosto";
		case 9 -> mês = "Setembro";
		case 10 -> mês = "Outubro";
		case 11 -> mês = "Novembro";
		case 12 -> mês = "Dezembro";
		}
	
		switch(numero) {
		case 1, 2, 3 -> {
			System.out.println(mês);
			System.out.println("1º Trimestre.");
		}
		case 4, 5, 6 -> {
			System.out.println(mês);
			System.out.println("2º Trimestre");
		}
		case 7, 8, 9 -> {
			System.out.println(mês);
			System.out.println("3º Trimestre");
		}
		case 10, 11, 12 -> {
			System.out.println(mês);
			System.out.println("4º Trimestre");
		}
		default -> System.out.println("Número inválido.");
		}
		
//		System.out.println("Digite um mes:");
//		String mes = scan.nextLine();
//		switch(mes) {
//		case "Jan", "Fev", "Mar" -> System.out.println("1º Trimestre");
//		case "Abr", "Mai", "Jun" -> System.out.println("2º Trimestre");
//		case "Jul", "Ago", "Set" -> System.out.println("3º Trimestre");
//		case "Out", "Nov", "Dez" -> System.out.println("4º Trimestre");
//		default -> System.out.println("Número inválido.");
//		}
		
//		System.out.println("Digite um número entre 1-7:");
//		int numero = scan.nextInt();
//		
//		switch(numero) {
//		case 1, 7 -> System.out.println("Final de semana.");
//		case 2, 3, 4, 5, 6 -> System.out.println("Dia útil.");
//		default -> System.out.println("Número inválido.");
//		}
		
		
//		switch(numero) {
//		case 1 -> System.out.println("Domingo.");
//		case 2 -> System.out.println("Segunda.");
//		case 3 -> System.out.println("Terça.");
//		case 4 -> System.out.println("Quarta.");
//		case 5 -> System.out.println("Quinta.");
//		case 6 -> System.out.println("Sexta.");
//		case 7 -> System.out.println("Sábado.");
//		default -> System.out.println("Número inválido.");
//		}
		
//		String nome = "Tadeu";
//		
//		switch(nome) {
//		case "Tadeu" -> {
//			System.out.println("Meu nome é " + nome);
//			System.out.println("Tenho diabetes.");
//		}
//		case "Victor" -> System.out.println("Meu nome é " + nome);
//		case "Kleber" -> System.out.println("Meu nome é " + nome);
//		}

	}

}
