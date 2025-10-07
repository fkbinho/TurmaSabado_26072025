package primeiro_programa;

public class Formulario {
	public static void main(String[] args) {
		
		String nome = "Tadeu da Silva";
		int idade = 30;
		String endereco = "Rua das Flores, 123";
		String cpf = "002.456.789-00";
		String telefone = "(81) 98765-4321";
		double salario = 2500.50;
		char sexo = 'M';
		
		System.out.println("Nome: " + nome);
		System.out.println("\nIdade: " + idade);
		System.out.println("Endereço: " + endereco);
		System.out.println("CPF: " + cpf);
		System.out.println("Telefone: " + telefone);
		System.out.println("Salário: R$ " + salario);
		System.out.println("Sexo: " + sexo);
		
		
		salario = salario + 300.0;
		
		System.out.println(salario);
		
	}
}
