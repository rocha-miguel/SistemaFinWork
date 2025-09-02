package br.com.miguel.fintech.model.transacoes;

import java.time.LocalDate;

public class Transacao {

    private int id;
    private LocalDate data;
    private String tipo;
    private double valor;
    private String descricao;

    public Transacao(int id, LocalDate data, String tipo, double valor, String descricao) {
        this.id = id;
        this.data = data;
        this.tipo = tipo;
        this.valor = valor;
        this.descricao = descricao;
    }

    public Transacao() {}

    public int getId() {
        return id;
    }

    public Transacao setId(int id) {
        this.id = id;
        return this;
    }

    public LocalDate getData() {
        return data;
    }

    public Transacao setData(LocalDate data) {
        this.data = data;
        return this;
    }

    public String getTipo() {
        return tipo;
    }

    public Transacao setTipo(String tipo) {
        this.tipo = tipo;
        return this;
    }

    public double getValor() {
        return valor;
    }

    public Transacao setValor(double valor) {
        this.valor = valor;
        return this;
    }

    public String getDescricao() {
        return descricao;
    }

    public Transacao setDescricao(String descricao) {
        this.descricao = descricao;
        return this;
    }

    @Override
    public String toString() {
        return "\n=== Transação ===" +
                "\nID: " + getId() +
                "\nData: " + getData() +
                "\nTipo: " + getTipo() +
                "\nValor: " + getValor() +
                "\nDescrição: " + getDescricao();
    }
}
