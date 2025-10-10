package principal;

import model.Tarefa;

public class Principal04 {
    public static void main(String[] args) {
        /* Imagine um sistema para gerenciar suas tarefas do dia a dia.
           Cada tarefa é representada pela classe Tarefa, que possui:

           Descrição → Uma breve descrição do que precisa ser feito
           (ex: “Comprar leite”, “Escrever relatório”).
           Data de criação → A data em que a tarefa foi criada.
           Estado → Indica se a tarefa está pendente ou concluída.

           A classe Tarefa também terá métodos para:

           Marcar Como Concluída → Altera o estado da tarefa para “concluída”.
           Editar Descrição → Permite modificar o texto da descrição da tarefa.
        */

        Tarefa t1 = new Tarefa("Comprar leite");
        Tarefa t2 = new Tarefa("Comprar macarão");
        Tarefa t3 = new Tarefa("Comprar pão");
        Tarefa t4 = new Tarefa("Lavar os pratos");

        t1.exibirDetalhes();
        t2.exibirDetalhes();
        t3.exibirDetalhes();
        t4.exibirDetalhes();


        t1.marcarConcluida();
        t1.exibirDetalhes();

        t2.editarDescricao("Comprar macarrão");
        t2.exibirDetalhes();

    }
}