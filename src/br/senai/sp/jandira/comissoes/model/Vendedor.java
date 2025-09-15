package br.senai.sp.jandira.comissoes.model;

import java.util.Scanner;

public class Vendedor {
    String nomeVendedor;
    double totalDeVendas;
    double percentualDaComissao;
    double valorDaComissaoEmReais;
    String nomeVendedor2;
    double novoCalculo;

    public void obterDados() {
        Scanner leitor = new Scanner(System.in);

        System.out.println("*** CALCULADORA DE COMISSÕES ***");
        System.out.println("-----------------------------------");

        //Obtendo o nome do vendedor
        System.out.print("Qual o nome do vendedor? ");
        nomeVendedor = leitor.nextLine();

        //Obtendo o total de vendas do vendedor
        System.out.print("Qual o total de vendas do(a) vendedor(a) " + nomeVendedor + " ? ");
        totalDeVendas = leitor.nextDouble();

        calcularComissao();
    }

    public void calcularComissao() {
        if (totalDeVendas < 20000) {
            percentualDaComissao = 5;


        } else {
            percentualDaComissao = 10;
        }
        valorDaComissaoEmReais = totalDeVendas * percentualDaComissao / 100;
        System.out.println(valorDaComissaoEmReais);

        exibirResultados();
    }

    public void exibirResultados() {
        Scanner leitor2 = new Scanner(System.in);
        System.out.println("------------------------------");
        System.out.println("** R E S U L T A D O **");
        System.out.println("------------------------------");
        System.out.println("VENDEDOR: " + nomeVendedor);
        System.out.println("TOTAL DE VENDAS: R$" + totalDeVendas);
        System.out.println("PERCENTUAL DA COMISSÃO: " +  percentualDaComissao);
        System.out.println("VALOR DA COMISSÃO PAGA: R$" + valorDaComissaoEmReais + "%");
        System.out.println("-----------------------------");
        novoCalculo();

    }
    public void novoCalculo(){
        Scanner leitor2 = new Scanner(System.in);


        System.out.println("DESEJA CALCULAR A COMISSÃO DE OUTRO VENDEDOR? DIGITE 1 PARA SIM OU 0 PARA SAIR: " );
        novoCalculo = leitor2.nextDouble();

        //Obter escolhar
        if (novoCalculo >=1) {
            obterDados();

        }else {
            fim();

        }

    }
    public void fim(){
        System.out.println("Até a proxima... BYE!");
    }


}


