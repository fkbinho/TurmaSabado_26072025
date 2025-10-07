package principal;

import model.Caminhonete;
import model.Carro;
import model.Moto;

public class Principal03 {

	public static void main(String[] args) {
		
		Carro carro1 = new Carro();
		carro1.lugares = 5;
		carro1.setMarca("Chevrolet");
		carro1.
		carro1.ligar();

		
		Moto moto1 = new Moto();
		moto1.setMarca("Honda");
		moto1.ano = 2022;
		moto1.partidaEletrica = true;
		moto1.ligar();
	
		
		Caminhonete caminhao1 = new Caminhonete();
		caminhao1.setMarca("Ford");
		caminhao1.cargaMaxima = 1000.50;
		caminhao1.ligar();
		caminhao1.lugares = 3;
		
		System.out.println("----------------");
		
		System.out.println(carro1);
		System.out.println("----------------");
		System.out.println(moto1);
		System.out.println("----------------");
		System.out.println(caminhao1);
	}
	
}
