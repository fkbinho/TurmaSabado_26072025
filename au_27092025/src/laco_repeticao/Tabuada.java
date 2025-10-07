package laco_repeticao;

import java.util.Scanner;

public class Tabuada {

	public static void main(String[] args) {
		
		/* Fazer uma tabuada aonde ela exiba:
		 * 
		 * 3 x 1 = 3
		 * 3 x 2 = 6
		 * 3 x 3 = 9 ...
		 * */
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite um numero:");
		int num = scan.nextInt();
		
		for(int i = 1; i <= 10; i++) {
			int total = num * i;
			
//			System.out.println(num + " x " + i + " = " + total );
			System.out.printf("%d x %d = %d %n",num, i, total);
		}
	}

}
