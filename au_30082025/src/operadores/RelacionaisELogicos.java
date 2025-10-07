package operadores;

public class RelacionaisELogicos {

	public static void main(String[] args) {
		
		int numero1 = 12;
		int numero2 = 18;
		
		boolean expressao1 = numero1 > numero2;
		System.out.println(expressao1);
		
		boolean expressao2 = numero1 < numero2;
		System.out.println(expressao2);
		
		System.out.println(numero1 >= numero2);
		System.out.println(numero1 <= numero2);
		System.out.println(numero1 == numero2);
		System.out.println(numero1 != numero2);
		
		/* OPERADORES LÓGICOS
		 * && - E (AND)
		 * || - OU (OR)
		 *  ! - NEGAÇÃO(NOT)
		 * */
								// FALSE       &&        TRUE
		boolean expressao3 = numero1 > numero2 && numero1 != numero2;
		System.out.println(expressao3);
		
								// FALSE       ||        TRUE
		boolean expressao4 = numero1 > numero2 || numero1 != numero2;
		System.out.println(expressao4);
		
		
		System.out.println(!expressao4);
	
	
	}
									
}
