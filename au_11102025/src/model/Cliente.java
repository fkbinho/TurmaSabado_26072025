package model;

public class Cliente extends Pessoa {
	
	private String endereco;
	private String telefone;
	
	public Cliente(String nome, String cpf, int idade, String endereco, String telefone) {
		super(nome, cpf, idade);
		this.endereco = endereco;
		this.telefone = telefone;
	}
	
	@Override
	public void exibirDados() {
		System.out.println("Nome: " + getNome());
		System.out.println("CPF: " + getCpf());
		System.out.println("Idade: " + getIdade() + " anos");
		System.out.println("Endereço: " + endereco);
		System.out.println("Telefone: " + telefone);
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}



}
