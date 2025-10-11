package colecao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.Produto;

public class Principal {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		List<Produto> produtos = new ArrayList<>();
		
		while(true) {
			System.out.println("Digite o nome de um produto:");
			String nome = scan.nextLine();
			
			System.out.println("Digite o valor do produto:");
			double preco = scan.nextDouble();
			
			System.out.println("Digite a quantidade:");
			int quantidade = scan.nextInt();
			scan.nextLine();
					
			produtos.add(new Produto(nome, preco, quantidade));
			
			System.out.println("Deseja continuar? (S/N)");
			String resp = scan.nextLine();
			if(resp.equalsIgnoreCase("N")) {
				System.out.println("Programa encerrado!");
				break;
			}
		}
		
		System.out.println("Lista de produtos:");
		
		double totalGeral = 0;
		for(Produto p : produtos) {
			totalGeral += p.total();
			System.out.printf("%s: %.2f x %d = %.2f %n", p.getNome(), 
								p.getPreco(), p.getQuantidade(), 
								p.total());
		}
		
		System.out.println("Total geral: " + totalGeral);
	
	}

}
