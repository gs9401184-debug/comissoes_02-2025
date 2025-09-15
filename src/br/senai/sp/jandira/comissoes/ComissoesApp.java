package br.senai.sp.jandira.comissoes;

import br.senai.sp.jandira.comissoes.model.Vendedor;

public class ComissoesApp {
    public static void main(String[] args) {
        System.out.println("Iniciando a aplicação...");

        Vendedor vendedor1 = new Vendedor();
        vendedor1.obterDados();

    }
}
