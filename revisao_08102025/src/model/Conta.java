package model;

import java.util.Random;

public class Conta {

    // Atributos
    private int agencia;
    private int numero;
    private String titular;
    protected double saldo;

    // Construtor
    public Conta(){
        this.agencia = 1111;
    }

    public Conta(String titular, double saldo) {
        this.agencia = 1111;
        Random r = new Random();
        this.numero = r.nextInt(1000, 10000);
        this.titular = titular;
        this.saldo = saldo;

    }

    // Métodos
    public boolean depositar(double valor) {
        if(valor > 0) {
            saldo += valor;
            return true;
        } else {
            return false;
        }
    }

    public boolean sacar(double valor) {
        if(valor > 0 && valor <= saldo) {
            saldo -= valor;
            return true;
        } else {
            return false;
        }
    }

    // Getters e Setters - MÉTODOS
    // Getter: PEGAR o valor do atributo
    // Setter: ATRIBUI o valor no atributo

    public int getAgencia() {
        return agencia;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }
}