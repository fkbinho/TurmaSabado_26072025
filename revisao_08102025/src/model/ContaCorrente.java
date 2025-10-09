package model;

public class ContaCorrente extends Conta {
    public ContaCorrente(){
        super();
    }

    public ContaCorrente(String titular, double saldo) {
        super(titular, saldo);
    }

    @Override
    public boolean sacar(double valor) {
        double valorComTaxa = valor + 1.00;
        return super.sacar(valorComTaxa);
    }
}
