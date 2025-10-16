package fucturabank;

public class ContaCorrente extends Conta implements Tarifavel{

    private static final double TAXA_SAQUE = 2.50;

    public ContaCorrente(String numeroConta, String titular, double saldo) {
        super(numeroConta, titular, saldo);
    }

    public void sacar(double valor){
        if(valor > 0 && valor <= saldo) {
            double total = valor + TAXA_SAQUE;
            this.saldo -= total;
            System.out.println("Saque efetuado!");
        } else {
            System.out.println("Valor inválido!");
        }
    }

    public void aplicar(double valor, ContaPoupanca destino){
        if(valor > 0 && valor <= saldo && destino != null) {
            this.saldo -= valor;
            destino.receberAplicacao(valor);
            System.out.println("Aplicação efetuada!");
        } else {
            System.out.println("Valor inválido!");
        }
    }

    @Override
    public void aplicarTarifaMensal(double valor) {
        if(valor > 0 && valor <= saldo) {
            this.saldo -= valor;
            System.out.println("Aplicada a tarifa mensal!");
        } else {
            System.out.println("Valor inválido!");
        }
    }

    @Override
    public void cobrarTaxa(double valor) {
        if(valor > 0 && valor <= saldo) {
            this.saldo -= valor;
            System.out.println("Taxa cobrada!");
        } else {
            System.out.println("Valor inválido!");
        }
    }
}
