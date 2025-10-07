package revisao;

public class Revisao {

	public static void main(String[] args) {
		// tipo de dados + variáveis
		
		int idade = 25;
		double altura = 1.75;
		String nome = "João";
		char sexo = 'M';
		boolean estudante = true;
		nome = "Pedro";
		
		String nome2 = nome;
		// garbage collector
		
		System.out.println("Idade: " + idade);
		System.out.println(nome2);

	}

}
