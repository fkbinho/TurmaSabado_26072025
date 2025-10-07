package poo;

public class Principal {

	public static void main(String[] args) {
		
		// Instanciando um objeto ( criar um objeto )
		Pessoa kleber = new Pessoa();

		kleber.nome = "Kleber";
		kleber.idade = 34;
		kleber.sexo = "Masc";
		kleber.profissao = "Dev";
		
		System.out.println(kleber.nome);
		System.out.println(kleber.idade);
		System.out.println(kleber.sexo);
		System.out.println(kleber.profissao);
		
		kleber.andar();
		kleber.dormir();
		kleber.comer();
		
		System.out.println("---------------------");
		
		Pessoa sergio = new Pessoa();
		
		System.out.println(sergio.nome);
		System.out.println(sergio.idade);		
		
			
	}

}
