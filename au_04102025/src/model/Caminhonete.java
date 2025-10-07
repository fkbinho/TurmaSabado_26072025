package model;

public class Caminhonete extends Carro {
	public double cargaMaxima;
	
	@Override
	public void ligar() {
		System.out.println("A caminhonete " + getMarca() + " está ligada");
	}
	
	@Override
	public String toString() {
		return  "Caminhonete: \n" + 
				"marca = " + getMarca() +
				"\nmodelo = " + modelo + 
				"\nano = " + ano + 
				"\nvelocidade = " + velocidade + 
				"\ncor = " + cor + 
				"\ncargaMaxima = " + cargaMaxima;
	}

}
