package principal;

import model.Funcionario;

public class Principal02 {
    public static void main(String[] args) {
        /* Crie uma classe Funcionario com os atributos nome, cargo e salario.
        Implemente métodos para definir e obter os valores dos atributos,
        bem como um metodo para aumentar o salário em uma certa porcentagem.
        */

        Funcionario f1 = new Funcionario();
        f1.setNome("Marcilio");
        f1.setCargo("Vendedor");
        f1.setSalario(1500.0);

        System.out.println(f1);

        f1.aumentarSalario(10.5);

        System.out.printf("Salário atualizado: R$ %.2f", f1.getSalario());


    }
}
