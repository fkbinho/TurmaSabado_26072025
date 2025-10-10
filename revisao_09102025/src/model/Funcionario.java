package model;

public class Funcionario {
    // ATRIBUTOS
    private String nome;
    private String cargo;
    private double salario;

    // METODOS
    public void aumentarSalario(double porcentagem) {
        double aumento = salario * (porcentagem/100);
        salario += aumento;
    }

    // GETTERS E SETTERS
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        return String.format("Nome: %s - Cargo: %s - Salário: R$ %.2f", nome, cargo, salario);
    }
}
