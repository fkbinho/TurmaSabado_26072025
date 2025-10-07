package teste;

import java.util.Random;

public class NumeroAleatorio {

	public static void main(String[] args) {

		Random random = new Random();
		
		int numero = random.nextInt();
		
		System.out.println(numero);
	}

}
