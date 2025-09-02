package br.com.miguel.fintech.model.contas;

public class Poupanca extends Conta{

    private double rendimentoMensal = 0.005;

    public Poupanca(double saldo) {
        super(saldo);
    }

    public void aplicarRendimento () {
        double acrescimo = getSaldo() * rendimentoMensal;
        setSaldo(getSaldo() + acrescimo);
        System.out.println("Rendimento aplicado: R$" + acrescimo);
    }



    @Override
    public String getResumo() {
        return " === Dados da Conta Poupança ===" +
                "\nNúmero da conta: " + getNumeroConta() +
                "\nAgência: " + getAgencia() +
                "\nSaldo: " + getSaldo() +
                "\nTaxa de rendimento: " + (rendimentoMensal * 100) + "% ao mês";
    }
}
