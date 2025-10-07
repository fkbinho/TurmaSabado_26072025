package laco_repeticao;

public class LacoFor {

	public static void main(String[] args) throws InterruptedException {
		/* for - (para)
		 * for (inicialização; condição; iteração) {
		 *    bloco de código a ser repetido
		 * }
		 * */
		
		
		for(int i = 1; i <= 5; i++) {
			System.out.println(i);
		}
		
		System.out.println("--------------");
		
		for(int i = 5; i >= 1; i--) {
			System.out.println(i);
		}
		
		System.out.println("--------------");
		
		// Exibir numero pares
		for(int i = 0; i <= 20; i++) {
			if(i % 2 == 0) {
				System.out.print(i + " ");
			}
		}
		
		System.out.println("\n--------------");
		
		//Exibir numero impares
		for(int i = 0; i <= 20; i++) {
			if(i % 2 == 0) {
				continue;
			}
			System.out.print(i + " ");
		}
		
		System.out.println("\n--------------");
		
		for(int i = 0; i <= 20; i++) {
			if(i == 10) {
				continue;
			}
			System.out.print(i + " ");
		}
	}

}
 