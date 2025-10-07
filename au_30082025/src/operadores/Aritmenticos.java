package operadores;

public class Aritmenticos {

	public static void main(String[] args) {
		
		/* SOMA = +
		 * SUBSTRAÇÃO = -
		 * MULTIPLICAÇÃO = *
		 * DIVISÃO = /
		 * RESTO = % 
		 * */
		
		int numero1 = 10;
		int numero2 = 3;
		
		int soma = numero1 + numero2;
		System.out.println("Soma: " + soma);
		
		int subtracao = numero1 - numero2;
		System.out.println("Subtração: " + subtracao);
		
		int multiplicacao = numero1 * numero2;
		System.out.println("Multiplicação: " + multiplicacao);
	
		//  		     casting	10.0   /   3
		double divisao = (double) numero1 / numero2;
		System.out.println("Divisão: " + divisao);
		
		int resto = numero1 % numero2;
		System.out.println("Resto: " + resto);
		

	}

}
