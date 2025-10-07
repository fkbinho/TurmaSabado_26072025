package metodos;

import java.util.Scanner;

public class Metodo01 {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Quantas corridas você fez:");
		int qtdCorridas = scan.nextInt();
		
		double saldo = 0;
		while(qtdCorridas > 0) {
			System.out.println("Informe o valor da corrida:");
			double valorCorrida = scan.nextDouble();
			
			double valorComDesconto = aplicarDesconto(valorCorrida);

			saldo = saldo + valorComDesconto;
			System.out.printf("R$ %.2f %n", valorComDesconto);
			
			qtdCorridas--; // qtdCorridas = qtdCorridas - 1;
		}
		System.out.println("Saldo total: " + saldo);
		System.out.println("Termino do Programa.");
		
	}

	public static double aplicarDesconto(double valorCorrida) {
		return valorCorrida * 0.95;
	}

}
