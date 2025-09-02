package br.com.miguel.fintech.model.contas;

import br.com.miguel.fintech.model.transacoes.Carteira;
import br.com.miguel.fintech.model.transacoes.Transacao;
import java.util.Random;

import java.time.LocalDate;

public abstract class Conta {

    private String agencia;
    private String numeroConta;
    private double saldo;
    protected Carteira carteira = new Carteira();
    protected int contadorTransacao;
    private Random random = new Random();

    public Conta(double saldo) {
        this.saldo = saldo;
        this.agencia = gerarAgencia();
        this.numeroConta = gerarNumero();
    }

    public Conta() {
        this(0);
    }

    public abstract String getResumo();

    private String gerarAgencia () {
        return String.format("%04d", random.nextInt(10_000));
    }

    private String gerarNumero () {
        return String.format("%06d", random.nextInt(1_000_000));
    }

    public void sacar(double valor, String descricao) {
        if (valor <= 0) {
            System.out.println("Valor inválido para saque.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente.");
        } else {
            saldo -= valor;
            carteira.adicionarTransacao(
                    new Transacao(contadorTransacao++, LocalDate.now(), "Saída", valor, descricao));
            System.out.println("Saque realizado com sucesso no valor de R$" + valor);
        }
    }

    public void depositar(double valor, String descricao) {
        if (valor <= 0) {
            System.out.println("Valor inválido para depósito.");
        } else {
            saldo += valor;
            carteira.adicionarTransacao(
                    new Transacao(contadorTransacao++, LocalDate.now(), "Entrada", valor, descricao));
            System.out.println("Depósito realizado com sucesso no valor de R$" + valor);
        }
    }

    public void pix(double valor, String descricao, String chavePix) {
        if (valor <= 0) {
            System.out.println("Valor inválido para Pix.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para Pix.");
        } else {
            saldo -= valor;
            carteira.adicionarTransacao(
                    new Transacao(contadorTransacao++, LocalDate.now(), "Pix", valor, descricao + " - Enviado para: " + chavePix)
            );
            System.out.println("Pix realizado com sucesso no valor de R$" + valor + " para " + chavePix);
        }
    }

    public void transferencia(double valor, String descricao, String destinatario) {
        if (valor <= 0) {
            System.out.println("Valor inválido para Transferência.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para Transfêrencia");
        } else {
            saldo -= valor;
            carteira.adicionarTransacao(
                    new Transacao(contadorTransacao++, LocalDate.now(), "Transferência", valor, descricao + " - Enviado para: " + destinatario)
            );
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public Conta setSaldo(double saldo) {
        this.saldo = saldo;
        return this;
    }

    public void exibirTransacoes() {
        carteira.exibirTransacoes();
    }

    public void ultimaTransacao() {
        carteira.ultimaTransacao();
    }

    public String getAgencia() {
        return agencia;
    }

    public Conta setAgencia(String agencia) {
        this.agencia = agencia;
        return this;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public Conta setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
        return this;
    }

    public int getContadorTransacao() {
        return contadorTransacao;
    }
}
