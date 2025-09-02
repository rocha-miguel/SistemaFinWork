package br.com.miguel.fintech.model.cartao;

import br.com.miguel.fintech.model.contas.Conta;

import java.time.LocalDate;

public class Debito extends Cartao {

    public Debito(String titular, Conta contaVinculada) {
        super(titular, contaVinculada);
    }

    @Override
    public void autorizarCompra(double valor, String descricao) {
        if (valor <= 0) {
            System.out.println("Valor inválido para compra.");
            return;
        }

        if (valor > contaVinculada.getSaldo()) {
            System.out.println("Saldo insuficiente para compra no débito.");
            return;
        }

        contaVinculada.sacar(valor, descricao + " (Débito)");
        System.out.println("Compra no débito aprovada: R$" + valor);
    }

    @Override
    public String getResumo() {
        return "";
    }
}
