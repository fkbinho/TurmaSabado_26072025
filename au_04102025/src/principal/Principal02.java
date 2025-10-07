package principal;

import model.Carro;

public class Principal02 {

	public static void main(String[] args) {
	
		
		Carro carro1 = new Carro();
		
		System.out.println("Marca: " + carro1.marca);
		System.out.println("Modelo: " + carro1.modelo);
		System.out.println("Ano: " + carro1.ano);
		System.out.println("Cor: " + carro1.cor);
		System.out.println("Velocidade: " + carro1.velocidade);
		
		System.out.println("-------------------");
		
		Carro carro2 = new Carro("Vermelho");
		System.out.println("Marca: " + carro2.marca);
		System.out.println("Modelo: " + carro2.modelo);
		System.out.println("Ano: " + carro2.ano);
		System.out.println("Cor: " + carro2.cor);
		System.out.println("Velocidade: " + carro2.velocidade);
		
		System.out.println("-------------------");
		
		Carro carro3 = new Carro("Ford", "Azul");
		System.out.println("Marca: " + carro3.marca);
		System.out.println("Modelo: " + carro3.modelo);
		System.out.println("Ano: " + carro3.ano);
		System.out.println("Cor: " + carro3.cor);
		System.out.println("Velocidade: " + carro3.velocidade);
		
		System.out.println("-------------------");
		
		Carro carro4 = new Carro("Chevrolet", "Onix", 2020, "Preto");
		System.out.println("Marca: " + carro4.marca);
		System.out.println("Modelo: " + carro4.modelo);
		System.out.println("Ano: " + carro4.ano);
		System.out.println("Cor: " + carro4.cor);
		System.out.println("Velocidade: " + carro4.velocidade);
	}
	
}
