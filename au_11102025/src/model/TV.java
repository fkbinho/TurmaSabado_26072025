package model;

public class TV implements Controle, AcoesSmart {

	@Override
	public void ligar() {
		System.out.println("TV ligada.");
	}

	@Override
	public void desligar() {
		System.out.println("TV desligada.");
	}

	@Override
	public void mudarCanal() {
		System.out.println("Canal alterado.");
	}

}
