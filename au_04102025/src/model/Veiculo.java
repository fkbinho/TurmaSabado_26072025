package model;

public class Veiculo {
	
	private String marca;
	protected String modelo;
	public int ano;
	public int velocidade;
	public String cor;
	
	public void ligar(){
		System.out.println("O veiculo " + marca + " está ligado");
	}

	public void desligar(){
		System.out.println("O carro está desligado");
	}
	
	public int acelerar(int aceleracao){
		velocidade = velocidade + aceleracao;
		return velocidade;
	}
	
	public String getMarca() {
		return this.marca;
	}
	
	public void setMarca(String marcaNova) {
		this.marca = marcaNova;
	}
	
	@Override
	public String toString() {
		return  "marca = " + marca +
				"\nmodelo = " + modelo + 
				"\nano = " + ano + 
				"\nvelocidade = " + velocidade + 
				"\ncor = " + cor;
	}
}
