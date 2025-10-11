package model;

public class Computador implements Controle {

	@Override
	public void ligar() {
		System.out.println("Computador ligado.");
	}

	@Override
	public void desligar() {
		System.out.println("Computador desligado.");
	}


}
