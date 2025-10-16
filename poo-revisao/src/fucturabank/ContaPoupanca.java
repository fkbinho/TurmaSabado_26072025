package fucturabank;

public class ContaPoupanca extends Conta {

    public ContaPoupanca(String numeroConta, String titular, double saldo) {
        super(numeroConta, titular, saldo);
    }

    @Override
    public void depositar(double valor){
        System.out.println("Deposito direto na poupança não é permitido.");
    }

    public void resgatar(double valor, ContaCorrente destino){
        if(valor > 0 && valor <= saldo && destino != null) {
            this.saldo -= valor;
            destino.depositar(valor);
            System.out.println("Aplicação efetuada!");
        } else {
            System.out.println("Valor inválido!");
        }
    }

    public void receberAplicacao(double valor) {
        this.saldo += valor;
    }


}
