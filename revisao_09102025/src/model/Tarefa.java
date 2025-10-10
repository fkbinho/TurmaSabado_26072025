package model;

import java.time.LocalDate;

public class Tarefa {
    /*
    * LocalDate
    * LocalDateTime
    * LocalTime
    * Chrono... *
    * */

    private String descricao;
    private LocalDate dataDeCriacao;
    private String estado;

    public Tarefa(String descricao) {
        this.descricao = descricao;
        this.dataDeCriacao = LocalDate.now();
        this.estado = "pendente"; // valor padrão inicial
    }

    public void marcarConcluida(){
        if(estado.equalsIgnoreCase("concluída")) {
            System.out.println("Tarefa já está concluída");
        } else {
            estado = "concluída";
            System.out.println("Tarefa marcada como concluída!");
        }
    }

    public void editarDescricao(String novaDescricao) {
        if(novaDescricao == null || novaDescricao.isBlank()) {
            System.out.println("Descricao invalida!");
            return;
        }

        descricao = novaDescricao;
        System.out.println("Descrição atualizada com sucesso!");
    }

    public void exibirDetalhes() {
        System.out.println("---------------------------");
        System.out.println("Descrição: " + descricao);
        System.out.println("Criada em: " + dataDeCriacao);
        System.out.println("Estado: " + estado);
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataDeCriacao() {
        return dataDeCriacao;
    }

    public void setDataDeCriacao(LocalDate dataDeCriacao) {
        this.dataDeCriacao = dataDeCriacao;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
