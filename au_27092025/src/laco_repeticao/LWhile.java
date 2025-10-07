package laco_repeticao;

public class LWhile {

	public static void main(String[] args) {

		/* While (enquanto)
		 * while (condicao) {
		 *    bloco de codigo
		 * }
		 * */
		int num = 1;
		while (true) {
			System.out.println(num);
			num++;
			if (num > 10) {
				break;
			}
		}

	}

}
