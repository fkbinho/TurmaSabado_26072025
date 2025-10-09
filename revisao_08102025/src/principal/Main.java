package principal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* Classes e Objetos - Herança - Encapsulamento - Polimorfismo
        * Lis(ArrayList)  -> (Abstração: Interface e Classes Abstratas)*
        * POO - Sistema Bancário
        * Conta
        * ContaCorrente
        * ContaPoupanca
        *
        * Métodos:
        * sacar()
        * depositar()
        * transferir()
        * imprimirExtrato()
        * */
        Scanner scan = new Scanner(System.in);
        System.out.println("Informe o produto desejado: ");
        String texto = scan.nextLine().toLowerCase().trim();

        System.out.println("Tamanho: " + texto.length());
        System.out.println(texto);

        switch (texto){
            case "notebook":
                System.out.println("notebook da dell");
            break;
            case "celular":
                System.out.println("celular da samsung");
            break;
            case "impressora" :
                System.out.println("impressora hp");
                System.out.println("modelo 1234" );
            break;
            default:
                System.out.println("Opção inválida" );
        }


        List<String> listaNomes = new ArrayList<>();
        listaNomes.add("João");
        listaNomes.add("Maria");
        listaNomes.add("José");
        System.out.println(listaNomes);

        System.out.println("Digite o nome a ser adicionado: ");
        String nome = scan.nextLine();

        if(!listaNomes.contains(nome)){
            listaNomes.add(nome);
        }

        System.out.println(listaNomes);
    }
}
