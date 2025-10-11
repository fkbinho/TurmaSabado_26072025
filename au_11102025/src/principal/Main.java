package principal;


import model.Cliente;
import model.Funcionario;
import model.Pessoa;

public class Main {

	public static void main(String[] args) {
		
		Pessoa p1 = new Funcionario("Ana", "123.456.789-00", 30);

		p1.exibirDados();
		System.out.println("-------------------");

		Funcionario f1 = new Funcionario("Carlos", "987.654.321-00", 40, 
										"TI", 5000.0);
		
		f1.exibirDados();
		System.out.println("-------------------");

		Funcionario f2 = new Funcionario("Beatriz", "111.222.333-44", 28, 
										"Marketing", 4500.0);
		
		f2.exibirDados();
		f2.aniversario();
		System.out.println("-------------------");
		System.out.println("Após o aniversário:");
		f2.exibirDados();
		
		System.out.println("-------------------");

		Cliente c1 = new Cliente("Marcos", "555.666.777-88", 35, 
								"Rua A, 123", "(11) 91234-5678");
		
		c1.exibirDados();
	}

}
