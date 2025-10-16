package fucturabank;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Principal {
    private static final Scanner scan = new Scanner(System.in);
    private static final List<Conta> contas = new ArrayList<>();

    public static void main(String[] args) {

        Conta cc = new ContaCorrente(gerarNumero(), "Kleber", 5000.0);
        Conta cp = new ContaPoupanca(gerarNumero(), "Kleber", 0.0);

        contas.add(cc);
        contas.add(cp);

        while (true) {
            menu();
            int opcao = scan.nextInt();
            scan.nextLine();

            switch (opcao) {
                case 1 -> criarConta();
                case 2 -> depositar();
                case 3 -> sacar();
                case 4 -> aplicar();
                case 5 -> resgatar()    ;
                case 6 -> listarContas();
                case 0 -> {
                    System.out.println("Saindo do sistema....");
                    return;
                }
                default -> System.out.println("Opção inválida");
            }
        }
    }

    private static void menu(){
        String menu = """
                    \n=== Fuctura Bank ===
                    1. Criar nova conta
                    2. Depositar
                    3. Sacar
                    4. Aplicar
                    5. Resgatar
                    6. Listar Contas
                    0. Sair
                    Escolha:
                    """;
        System.out.print(menu);
    }

    private static void criarConta() {
        // 1. Cadastro
        System.out.print("Nome do titular: ");
        String titular = scan.nextLine();

        System.out.print("Tipo de conta (1) Corrente - (2) Poupança: ");
        int tipoConta = scan.nextInt();
        scan.nextLine();

        System.out.print("Deseja realizar um deposito inicial? (s/n): ");
        String depResposta = scan.nextLine().trim().toLowerCase();

        double saldoInicial = 0.0;
        if(depResposta.equals("s")) {
            System.out.print("Valor: ");
            saldoInicial = scan.nextDouble();
        }

        Conta conta = null;
        if (tipoConta == 1) {
            conta = new ContaCorrente(gerarNumero(), titular, saldoInicial);
        } else {
            conta = new ContaPoupanca(gerarNumero(), titular, saldoInicial);
        }

        contas.add(conta);
        System.out.println("Conta criada com sucesso.");
    }

    private static void depositar() {
        listarContas();
        System.out.print("Escolha o numero da conta: ");
        int indice = scan.nextInt() - 1;

        if(indice >= 0 && indice < contas.size()){
            if(contas.get(indice) instanceof ContaPoupanca){
                contas.get(indice).depositar(0);
            } else {
                System.out.print("Valor para deposito: ");
                double valor = scan.nextDouble();
                contas.get(indice).depositar(valor);

                System.out.println("Deposito realizado com sucesso.");
            }
        } else {
            System.out.println("Conta invalida..");
        }
    }

    private static void sacar() {
        listarContas();
        System.out.print("Escolha o numero da conta: ");
        int indice = scan.nextInt() - 1;

        if(indice >= 0 && indice < contas.size()){
            if(contas.get(indice) instanceof ContaCorrente){
                System.out.print("Valor para saque: ");
                double valor = scan.nextDouble();
                ((ContaCorrente) contas.get(indice)).sacar(valor);
            } else {
                System.out.println("A operacao sacar so pode ser efetuata pela conta corrente.");
            }
        } else {
            System.out.println("Conta invalida..");
        }
    }

    private static ContaCorrente selecionarContaCorrente(){
        listarContas();
        System.out.print("Escolha uma conta Corrente: ");
        int indice = scan.nextInt() - 1;

        if(indice >= 0 && indice < contas.size() && contas.get(indice) instanceof ContaCorrente){
            return (ContaCorrente) contas.get(indice);
        }

        return null;
    }

    private static ContaPoupanca selecionarContaPoupanca(){
        listarContas();
        System.out.print("Escolha uma conta Poupanca: ");
        int indice = scan.nextInt() - 1;

        if(indice >= 0 && indice < contas.size() && contas.get(indice) instanceof ContaPoupanca){
            return (ContaPoupanca) contas.get(indice);
        }

        return null;
    }

    private static void aplicar() {
       ContaCorrente cc = selecionarContaCorrente();
       if (cc == null) {
           System.out.println("Não é uma conta corrente. Refaça a operação.");
           return;
       }

       ContaPoupanca cp = selecionarContaPoupanca();
       if (cp == null) {
           System.out.println("Não é uma conta poupança. Refaça a operação.");
           return;
       }

       System.out.print("Valor da aplicacao? ");
       double valor = scan.nextDouble();
       cc.aplicar(valor,cp);
    }

    private static void resgatar() {
        ContaCorrente cc = selecionarContaCorrente();
        if (cc == null) {
            System.out.println("Não é uma conta corrente. Refaça a operação.");
            return;
        }

        ContaPoupanca cp = selecionarContaPoupanca();
        if (cp == null) {
            System.out.println("Não é uma conta poupança. Refaça a operação.");
            return;
        }

        System.out.print("Valor da resgate? ");
        double valor = scan.nextDouble();
        cp.resgatar(valor,cc);
    }

    private static void listarContas() {
        if(contas.isEmpty()){
            System.out.println("Nenhuma conta cadastrada!");
        }

        for(int i = 0; i < contas.size(); i++){
            System.out.println((i + 1) + ". ");
            contas.get(i).exibirDados();
            System.out.println("-----------------");
        }

//        for (Conta c : contas){
//            c.exibirDados();
//            System.out.println("-----------------");
//        }
    }

    private static String gerarNumero() {
        Random r = new Random();
        int numero = 1000 + r.nextInt(1000);
        return "FB-" + numero;
    }
}
