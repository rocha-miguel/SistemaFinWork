package br.com.miguel.fintech.model.contas;

import br.com.miguel.fintech.model.transacoes.Transacao;


import java.time.LocalDate;

public class Corrente extends Conta{

    private double limiteChequeEspecial = 500;

    public Corrente(double saldo) {
        super(saldo);
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public Corrente setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
        return this;
    }

    @Override
    public void sacar(double valor, String descricao) {
        if (valor <= 0) {
            System.out.println("Valor inválido para saque.");
        } else if (valor > getSaldo() + limiteChequeEspecial) {
            System.out.println("Saldo insuficiente (considerando cheque especial).");
        } else {
            setSaldo(getSaldo() - valor);
            carteira.adicionarTransacao(
                    new Transacao(contadorTransacao++, LocalDate.now(), "Saída", valor, descricao));
            System.out.println("Saque realizado com sucesso no valor de R$" + valor);
        }
    }

    @Override
    public String getResumo() {
        return " === Dados da Conta Corrente ===" +
                "\nNúmero da conta: " + getNumeroConta() +
                "\nAgência: " + getAgencia() +
                "\nSaldo: " + getSaldo() +
                "\nLimite cheque especial: R$" + getLimiteChequeEspecial();


    }
}
