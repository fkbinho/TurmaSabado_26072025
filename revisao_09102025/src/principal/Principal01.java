package principal;

import model.Produto;

public class Principal01 {
    public static void main(String[] args) {
        /* Crie uma classe Produto com os atributos nome, preco e quantidade.
        Implemente métodos para definir e obter os valores dos atributos,
        bem como um metodo para calcular o valor total do estoque
        (preco * quantidade).
        */

        Produto p1 = new Produto();
        p1.setNome("Lápis Preto");
        p1.setPreco(0.45);
        p1.setQuantidade(100);

        System.out.println("Produto: " + p1.getNome());
        System.out.println("Preço: R$ " + p1.getPreco());
        System.out.println("Preço: R$ " + p1.getQuantidade());

        double total = p1.valorTotalEstoque();  // 45

        System.out.printf("Valor em estoque: R$ %.2f %n%n", total);

        System.out.println("-------------------------------");

        Produto p2 = new Produto();
        p2.setNome("Caneta Azul");
        p2.setPreco(1.20);
        p2.setQuantidade(50);

        System.out.println("\nProduto: " + p2.getNome());
        System.out.println("Preço: R$ " + p2.getPreco());
        System.out.println("Preço: R$ " + p2.getQuantidade());

        double total2 = p2.valorTotalEstoque();  // 60

        System.out.printf("Valor em estoque: R$ %.2f", total2);
    }
}
