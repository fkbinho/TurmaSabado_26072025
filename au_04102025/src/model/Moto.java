package model;

public class Moto extends Veiculo {
	public boolean partidaEletrica;

	@Override
	public void ligar() {
		System.out.println("A moto " + getMarca() + " está ligada");
	}
	
	@Override
	public String toString() {
		return  "Moto: \n" + super.toString() + 
				"\npartidaEletrica = " + partidaEletrica;
	}
}
