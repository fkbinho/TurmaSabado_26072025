package primeiro_programa;

// Classe principal
public class PrimeiroPrograma {

	// Método Principal
	public static void main(String[] args) {

//		System.out.println("Olá, Mundo!");
//		System.out.println("Francikleber Ronsi");
		
		// System.out.println() -> serve para exibir o conteúdo dentro
		// dos parenteses.

		//tipo de dados  nome da variável
		int valor1 = 22;
		int valor2 = 18;
		int valor3 = 35;
		int total = 7;
		
		System.out.println("Corrida 1");
		System.out.println("Valor da corrida: R$ " + valor1);
		
		total = valor1;		
		System.out.println("Total: R$ " + total);
		System.out.println("----------------");
		
		System.out.println("Corrida 2");
		System.out.println("Valor da corrida: R$ " + valor2);
		total = total + valor2;
		System.out.println("Total: R$ " + total);
		System.out.println("----------------");

		System.out.println("Corrida 3");
		System.out.println("Valor da corrida: R$ " + valor3);
		total = total + valor3;
		System.out.println("Total: R$ " + total);
		

	}
}
