package br.com.miguel.fintech.model.cartao;

import br.com.miguel.fintech.model.contas.Conta;
import br.com.miguel.fintech.model.transacoes.Transacao;

import java.util.ArrayList;
import java.util.List;

public class Credito extends Cartao {

    private double limiteCredito;
    private double limiteDisponivel;
    private List<Transacao> faturaAtual = new ArrayList<>();

    public Credito(String titular, Conta contaVinculada, double limite) {
        super(titular, contaVinculada);
        this.limiteCredito = limite;
        this.limiteDisponivel = limite;
    }

    @Override
    public void autorizarCompra(double valor, String descricao) {
        if (valor <= 0) {
            System.out.println("Valor inválido para compra.");
            return;
        }

        if (valor > limiteDisponivel) {
            System.out.println("Limite insuficiente no cartão de crédito.");
            return;
        }

        limiteDisponivel -= valor;
        faturaAtual.add(new Transacao(
                contaVinculada.getContadorTransacao(),
                java.time.LocalDate.now(),
                "Compra Crédito",
                valor,
                descricao
        ));

        System.out.println("Compra no crédito aprovada: R$" + valor);
    }

    public void pagarFatura() {
        double totalFatura = faturaAtual.stream().mapToDouble(Transacao::getValor).sum();

        if (totalFatura > contaVinculada.getSaldo()) {
            System.out.println("Saldo insuficiente para pagar a fatura.");
            return;
        }

        contaVinculada.sacar(totalFatura, "Pagamento Fatura Cartão Crédito");
        limiteDisponivel = limiteCredito;
        faturaAtual.clear();
        System.out.println("Fatura paga com sucesso: R$" + totalFatura);
    }

    public double getLimiteDisponivel() {
        return limiteDisponivel;
    }

    public List<Transacao> getFaturaAtual() {
        return faturaAtual;
    }

    @Override
    public String getResumo() {
        return super.getResumo() +
                "\nLimite total: R$" + limiteCredito +
                "\nLimite disponível: R$" + limiteDisponivel;
    }
}

