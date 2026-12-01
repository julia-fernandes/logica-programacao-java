package com.julia.condicionais.switchs;

import java.util.Scanner;

public class CaixaEletronico {

    public static void main(String[] args){

        Scanner dados = new Scanner(System.in);

        double saldo = 2600;
        int opcao = 0;

        System.out.println("CAIXA ELETRÔNICO");
        System.out.println("================");
        do {
            System.out.println("SALDO R$" + saldo);
            System.out.println("================");
            System.out.println("[1] DEPOSITAR");
            System.out.println("[2] SACAR");
            System.out.println("[3] SAIR");
            System.out.println("================");

            opcao = dados.nextInt();

                switch (opcao) {

                    case 1:
                        System.out.print("Informe o valor do depósito: R$");
                        double valorDeposito = dados.nextDouble();

                        if (valorDeposito <= 0) {
                            System.out.println("*Valor inválido para depósito");
                        }
                        else {
                            saldo += valorDeposito;
                            System.out.println("Depósito efetuado com sucesso!");
                        }
                        break;

                    case 2:
                        System.out.print("Informe o valor do saque: R$");
                        double valorSaque = dados.nextDouble();

                        if (valorSaque <= 0) {
                            System.out.println("*Valor inválido para saque");
                        }
                        else if (valorSaque > saldo) {
                            System.out.println("*Valor maior que o saldo disponível");
                        }
                        else {
                            saldo -= valorSaque;
                            System.out.println("Saque efetuado com sucesso!");
                        }
                        break;

                    case 3:
                        System.out.println("SESSÃO ENCERRADA");
                        System.out.println("================");
                        break;

                    default:
                        System.out.println("Opção inválida. Tente novamente.");
            }

        } while(opcao != 3);

        dados.close();
    }
}