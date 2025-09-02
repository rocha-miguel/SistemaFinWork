package br.com.miguel.fintech.model.cartao;

import br.com.miguel.fintech.model.contas.Conta;

import java.time.LocalDate;
import java.util.Random;

public abstract class Cartao {

    protected String numeroCartao;
    protected String titular;
    protected LocalDate data;
    protected int senha;
    protected Conta contaVinculada;

    public Cartao(String titular, Conta contaVinculada) {
        this.numeroCartao = gerarNumeroCartao();
        this.titular = titular;
        this.data = LocalDate.now().plusYears(5);
        this.senha = 1234;
        this.contaVinculada = contaVinculada;
    }

    public Cartao() {

    }


    private String gerarNumeroCartao() {
        Random r = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            sb.append(r.nextInt(10));
        }
        return sb.toString();
    }

    public String getResumo() {
        return "Número do cartão: " + numeroCartao +
                "\nTitular: " + titular +
                "\nValidade: " + data;

    }

    public abstract void autorizarCompra(double valor, String descricao);

}
