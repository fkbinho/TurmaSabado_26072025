package principal;

import model.Conta;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        List<Conta> contas = new ArrayList<>();
        contas.add(new Conta("João", 1000));
        System.out.println(contas.getFirst().getNumero());
        /* Conta
         * ContaCorrente
         * ContaPoupanca
         *
         * Métodos:
         * sacar()
         * depositar()
         * transferir()
         * imprimirExtrato()
         * */

        Scanner scan = new Scanner(System.in);

        while(true) {
            System.out.println("""
                    Menu bancário
                    1 - Criar Conta
                    2 - Depositar
                    3 - Sacar
                    """);
            int opcao = scan.nextInt();
            scan.nextLine();

            switch(opcao) {
                case 1 -> {
                    System.out.println("Criando conta...");
                    System.out.print("Nome do titular: ");
                    String titular = scan.nextLine();

                    System.out.print("Deposito inicial: ");
                    double saldo = scan.nextDouble();
                    scan.nextLine();

                    Conta conta = new Conta(titular, saldo);

                    contas.add(conta);
                    System.out.println("Conta criada com sucesso!");

                }
                case 2 -> {
                    System.out.println("Depositando...");
                    System.out.print("Número da conta: ");
                    int numero = scan.nextInt();

                    Conta contaEncontrada = encontrarConta(contas, numero);

                    if(contaEncontrada != null) {
                        System.out.println("Conta encontrada: " + contaEncontrada.getTitular());
                        System.out.print("Valor do depósito: ");
                        double valor = scan.nextDouble();
                        scan.nextLine();

                        if (contaEncontrada.depositar(valor)) {
                            System.out.println("Depósito realizado com sucesso!");
                        } else {
                            System.out.println("Valor inválido para depósito!");
                        }
                    } else {
                        System.out.println("Conta não encontrada!");
                    }

                }
                case 3 -> {
                    System.out.println("Sacando...");
                    System.out.print("Número da conta: ");
                    int numero = scan.nextInt();
                    scan.nextLine();

                    Conta contaEncontrada = encontrarConta(contas, numero);

                    if(contaEncontrada != null) {
                        System.out.println("Conta encontrada: " + contaEncontrada.getTitular());
                        System.out.print("Valor do saque: ");
                        double valor = scan.nextDouble();
                        scan.nextLine();

                        if (contaEncontrada.sacar(valor)) {
                            System.out.println("Saque realizado com sucesso!");
                        } else {
                            System.out.println("Saldo insuficiente para saque!");
                        }
                    } else {
                        System.out.println("Conta não encontrada!");
                    }
                }
                default -> System.out.println("Opção inválida");
            }

            System.out.println("Deseja continuar? (S/N)");
            String continuar = scan.nextLine();

            if(continuar.equalsIgnoreCase("N")) {
                System.out.println("Saindo...");
                break;
            }
        }
        System.out.println("=========================");
        System.out.println("Contas cadastradas:");
        for(Conta c : contas) {
            System.out.println("Agência: " + c.getAgencia() +
                                ", Número: " + c.getNumero() +
                                ", Titular: " + c.getTitular() +
                                ", Saldo: " + c.getSaldo());
        }
        System.out.println("=========================");
    }

    private static Conta encontrarConta(List<Conta> contas, int numero) {
        for(Conta c : contas) {
            if(c.getNumero() == numero) {
                return c;
            }
        }
        return null;
    }
}