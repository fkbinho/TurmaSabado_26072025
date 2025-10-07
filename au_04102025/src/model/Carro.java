package model;

public class Carro extends Veiculo {
	public int lugares;

	@Override
	public void ligar() {
		System.out.println("O carro " + getMarca() + " está ligado");
	}
	
	@Override
	public String toString() {
		return  "Carro: \n" + super.toString() + 
				"\nlugares = " + lugares;
	}
}
