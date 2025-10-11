package colecao;

import java.util.ArrayList;
import java.util.List;

public class InterfaceList {

	public static void main(String[] args) {
		
		List<String> compras = new ArrayList<>();
		
		compras.add("Macarrão");
		compras.add("Café");
		compras.add("Bis");
		compras.add("Feijão");
		compras.add("Arroz");
		
		for(int i = 0; i < compras.size(); i++) {
			System.out.println(compras.get(i));
		}
		
		System.out.println("-------------------");
		
		for(String item : compras) {
			System.out.println(item);
		}
		
		System.out.println("-------------------");
		
		List<Integer> numeros = new ArrayList<>();
		
		numeros.add(15);
		numeros.add(12);
		numeros.add(21);
		numeros.add(40);
		
		for(Integer i = 0; i < numeros.size(); i++) {
			System.out.println((i + 1) + ". " + numeros.get(i));
		}
		System.out.println("Tamanho:" + numeros.size());
		
		System.out.println("-------------------");
		
		numeros.add(36);
		numeros.add(11);
		numeros.add(6);
		
		for(Integer numero : numeros) {
			System.out.println((numeros.indexOf(numero) + 1) + ". " + numero);
		}
		
		System.out.println("Tamanho:" + numeros.size());

	}

}
