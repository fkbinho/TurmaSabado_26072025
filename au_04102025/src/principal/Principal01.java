package principal;

import model.Carro;

public class Principal01 {

	public static void main(String[] args) {
		
		System.out.println("Carro de Kleber:");
		Carro kleber = new Carro();
		kleber.marca = "Chevrolet";
		kleber.modelo = "Onix";
		kleber.ano = 2020;
		System.out.println("Marca: "+ kleber.marca);
		System.out.println("Modelo: "+ kleber.modelo);
		System.out.println("Ano: "+ kleber.ano);
		
		System.out.println("----------------");
		
		System.out.println("Carro de Eli:");
		Carro eli = new Carro();
		eli.marca = "Porsche";
		eli.modelo = "Cayenne";
		eli.ano = 2025;
		System.out.println("Marca: " + eli.marca);
		System.out.println("Modelo: " + eli.modelo);
		System.out.println("Ano: " + eli.ano);
		System.out.println("Cor: " + eli.cor);
		
		System.out.println("----------------");
		
		System.out.println("Carro de Lucas:");	
		Carro lucas = kleber;
		lucas.marca = "Fiat";
		System.out.println("Marca: " + lucas.marca);
		System.out.println("Modelo: " + lucas.modelo);
		System.out.println("Ano: " + lucas.ano);
		System.out.println("----------------");
		
		kleber.marca = "Chevrolet";
		
		
		System.out.println("Marca: " + lucas.marca);
		System.out.println("Modelo: " + lucas.modelo);
		System.out.println("Ano: " + lucas.ano);
		System.out.println("----------------");
		
		System.out.println("Marca: "+ kleber.marca);
		System.out.println("Modelo: "+ kleber.modelo);
		System.out.println("Ano: "+ kleber.ano);
		
		System.out.println(kleber);
		System.out.println(lucas);
		
		lucas = eli;
		kleber = eli;
		
		kleber.ligar();
		eli.acelerar(50);
		System.out.println("Velocidade do carro: " + lucas.velocidade);
		
		
		
			
	}

}
