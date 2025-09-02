package br.com.miguel.fintech.model.transacoes;

import java.util.ArrayList;


public class Carteira {

    private ArrayList<Transacao> listaTransacoes = new ArrayList<>();

    public void adicionarTransacao(Transacao t) {
        listaTransacoes.add(t);
    }

    public void exibirTransacoes() {
        if (listaTransacoes.isEmpty()) {
            System.out.println("Não há transações para serem exibidas.");
        } else {
            for (Transacao t : listaTransacoes) {
                System.out.println("=== Lista de Transações ===");
                System.out.println(t);
            }
        }
    }

    public void ultimaTransacao() {
        if (listaTransacoes.isEmpty()) {
            System.out.println("Não há transações para serem exibidas.");
        } else {
            Transacao ultima = listaTransacoes.getLast(); // Java 21+
            System.out.println("=== Última transação ===");
            System.out.println(ultima);
        }
    }
}


