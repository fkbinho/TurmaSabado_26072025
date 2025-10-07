package formulario;

import java.math.BigDecimal;

public class Inscricao {
	public static void main(String[] args) {
		// comentário de uma linha
		
		/* Comentário em bloco
		 * linha
		 * linha*/
		
		/* String -> texto -> "string"
		 * int -> número inteiro -> 10
		 * double -> número com ponto flutuante -> 10.5
		 * char -> caractere -> 'a'
		 * */
		
		//tipo nomeDaVariavel = valor;
		String nome = "Tadeu";
		String endereco = "Rua um, 42";
		String celular = "(81)99818-7409";
		String cpf = "12345678900";
		char sexo = 'M';
		double altura = 1.73;
		double peso	= 83.5;
		
		// 						+ -> concatenação
		System.out.println("Nome: " + nome);
		System.out.println("Endereço: " + endereco);
		System.out.println("Celular: " + celular);
		System.out.println("CPF: " + cpf);
		System.out.println("Sexo: " + sexo);
		System.out.println("Altura: " + altura);
		System.out.println("Peso: " + peso);
		
		
		int numero = 10;
		int numero2 = 15;
		System.out.println("Resultado: " + (numero + numero2));
	}
}
