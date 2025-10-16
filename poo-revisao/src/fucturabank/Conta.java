package fucturabank;

public abstract class Conta {
    // Atributos
    private String numeroConta;
    private String titular;
    protected double saldo;

    // Construtor
    public Conta (String numeroConta, String titular, double saldo) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldo;
    }

    // Métodos
    public void exibirDados(){
        System.out.println("Número da Conta: " + numeroConta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }

    public void depositar(double valor){
        if(valor > 0) {
            saldo += valor;
        } else {
            System.out.println("Valor inválido!");
        }
    }

    // Getters e Setters

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }
}
