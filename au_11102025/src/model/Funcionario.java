package model;


public class Funcionario extends Pessoa {
	
	private String setor;
	private double salario;
	
	public Funcionario(String nome, String cpf, int idade) {
		super(nome, cpf, idade);
		this.setor = "Não informado";
		this.salario = 0.0;
	}
	
	public Funcionario(String nome, String cpf, int idade, String setor, 
			double salario) {
		super(nome, cpf, idade);
		this.setor = setor;
		this.salario = salario;
	}	
	
	@Override
	public void exibirDados() {
		System.out.println("Nome: " + getNome());
		System.out.println("CPF: " + getCpf());
		System.out.println("Idade: " + getIdade() + " anos");
		System.out.println("Setor: " + setor);
		System.out.println("Salário: R$ " + String.format("%.2f", salario));
	}
	
	@Override
	public void aniversario() {
		super.aniversario();
		aumentarSalario(0.05); // Aumenta o salário em 5% no aniversário
	}
	
	private void aumentarSalario(double percentual) {
		if (percentual > 0) {
			salario += salario * percentual;
		}
	}

	public String getSetor() {
		return setor;
	}

	public void setSetor(String setor) {
		this.setor = setor;
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		this.salario = salario;
	}
	

}
