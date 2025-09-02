package br.com.miguel.finwork.view;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import br.com.miguel.finwork.model.cartao.Cartao;
import br.com.miguel.finwork.model.login.Usuario;
import br.com.miguel.finwork.model.contas.Conta;
import br.com.miguel.finwork.model.contas.Poupanca;
import br.com.miguel.finwork.model.contas.Corrente;
import br.com.miguel.finwork.model.cartao.Debito;
import br.com.miguel.finwork.model.cartao.Credito;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static List<Usuario> usuarios = new ArrayList<>();
    private static Usuario usuarioLogado = null;


    public static void main(String[] args) {
        menuPrincipal();
    }

    private static void menuPrincipal() {
        System.out.println("=== Bem-vindo ao FinWork App ===");
        System.out.println(" ");

        int opcao;

        do {
            System.out.println("=== Menu Principal ===" +
                    "\n1 - Criar Usuário \n2 - Login \n0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    criarUsuario();
                    break;

                case 2:
                    fazerLogin();
                    break;

                case 0:
                    System.out.println("Finalizando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }

        } while (opcao != 0);

        sc.close();
    }

    private static void criarUsuario() {
        System.out.println("Informe seu nome completo: ");
        String nome = sc.nextLine();
        System.out.println("Informe o seu CPF: ");
        String cpf = sc.nextLine();
        System.out.println("Informe o seu email para login: ");
        String email = sc.nextLine();
        System.out.println("Informe uma senha para login: ");
        String senha = sc.nextLine();
        System.out.println("Informe seu salário: ");
        double salario = sc.nextDouble();
        sc.nextLine();

        Usuario usuario = new Usuario(nome, cpf, email, senha, salario);
        usuarios.add(usuario);
        System.out.println("Usuário criado com sucesso! ");
    }

    private static void fazerLogin() {
        System.out.println("Email: ");
        String emailInput = sc.nextLine();
        System.out.println("Senha: ");
        String senhaInput = sc.nextLine();

        Usuario encontrado = usuarios.stream()
                .filter(u -> u.getEmail().equals(emailInput)).findFirst().orElse(null);

        if (encontrado != null && encontrado.autenticar(senhaInput)) {
            usuarioLogado = encontrado;
            System.out.println("Login realizado com sucesso! Seja bem-vindo, " + usuarioLogado.getNome() + "!");
            menuUsuario();
        } else {
            System.out.println("Email ou senha incorretos.");
        }

    }

    private static void menuUsuario() {

        int opcao;

        do {

            System.out.println("=== FinWork ===" +
                    "\n1 - Criar conta \n2 - Acessar conta \n3 - Listar contas \n0 - Sair");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    criarConta();
                    break;

                case 2:
                    acessarConta();
                    break;

                case 3:
                    listarContas();
                    break;

                case 0:
                    usuarioLogado = null;
                    System.out.println("Saindo da conta...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }
        } while (usuarioLogado != null && opcao != 0);

    }

    private static void criarConta() {

        int opcao;
        do {
            System.out.println("=== FinWork ===" +
                "\n1 - Criar Conta Corrente \n2 - Criar Conta Poupança \n0 -  Voltar");
        opcao = sc.nextInt();
        sc.nextLine();
            if (opcao < 0 || opcao > 2) System.out.println("Opção inválida!");
        } while (opcao < 0 || opcao > 2);

        if (opcao == 0) return;

        System.out.println("Saldo inicial: ");
        double saldo = sc.nextDouble();
        sc.nextLine();

        Conta conta = (opcao == 1) ? new Corrente(saldo) : new Poupanca(saldo);
        usuarioLogado.adicionarConta(conta);
        System.out.println("Conta criada com sucesso!");


    }

    private static void acessarConta() {

        System.out.println("=== FinWork ===");

        if (usuarioLogado.getContas().isEmpty()) {
            System.out.println("Você ainda não possui contas.");
            return;
        }
        for (int i = 0; i < usuarioLogado.getContas().size(); i++) {
            System.out.println(i + " - " + usuarioLogado.getContas().get(i).getResumo());
        }

        System.out.println("Digite o índice da conta que deseja acessar: ");
        int idx = sc.nextInt();
        sc.nextLine();

        if (idx < 0 || idx >= usuarioLogado.getContas().size()) {
            System.out.println("Índice inválido!");
            return;
        }

        Conta conta = usuarioLogado.getContas().get(idx);

        int opcao;

        do {
            System.out.println("=== FinWork ===" +
                    "\n1 - Exibir resumo \n2 - Depositar \n3 - Sacar \n4 - Pix \n5 - Transferência  \n6 - Exibir transações \n7 - Cartões \n0 - Voltar");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println(conta.getResumo());
                    break;

                case 2:
                    System.out.println("Insira o valor que deseja depositar: ");
                    double valorDep = sc.nextDouble();
                    sc.nextLine();
                    conta.depositar(valorDep, "Depósito");
                    break;

                case 3:
                    System.out.println("Insira o valor que deseja sacar: ");
                    double valorSac = sc.nextDouble();
                    sc.nextLine();
                    conta.sacar(valorSac, "Saque");
                    System.out.println("Saque realizado com sucesso no valor de R$" + valorSac);
                    break;

                case 4:
                    System.out.println("Insira o valor do pix: ");
                    double valorPix = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Digite a chave pix destino: ");
                    String chavePix = sc.nextLine();
                    conta.pix(valorPix, "Pix", chavePix);
                    break;

                case 5:
                    System.out.println("Insira o valor da trasferência: ");
                    double valorTrans = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Insira a conta destino: ");
                    String contaDestino = sc.nextLine();
                    conta.transferencia(valorTrans, "Trasnferência", contaDestino);
                    break;

                case 6:
                    conta.getCarteira().exibirTransacoes();
                    break;

                case 7:
                    menuCartoes(conta);
                    break;

                case 0:
                    System.out.println("Voltando...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }
        } while (opcao != 0);


    }

    private static void listarContas() {

        System.out.println("\n=== FinWork ===");

        if (usuarioLogado.getContas().isEmpty()) {
            System.out.println("Você ainda não possui contas.");
            return;
        }
        usuarioLogado.getContas().forEach(c -> {
            System.out.println(c.getResumo());
            System.out.println("----------------------");
        });
    }

    private static void menuCartoes(Conta conta) {
        int opcao;
        do {
            System.out.println("=== FinWork ===" +
                    "\n1 - Criar cartão \n2 - Autorizar compra \n3 - Pagar fatura (crédito) \n4 - Exibir cartões \n0 - Voltar");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    criarCartao(conta);
                    break;

                case 2:
                    autorizarCompra(conta);
                    break;

                case 3:
                    pagarFatura(conta);
                    break;

                case 4:
                    exibirCartoes(conta);
                    break;

                case 0:
                    System.out.println("Voltando...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }
        } while (opcao != 0);

    }

    private static void criarCartao(Conta conta) {

        System.out.println("=== FinWork ===");

        System.out.println("Tipo de cartão: \n1 - Débito \n2 - Crédito");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o nome do titular: ");
        String titular = sc.nextLine();

        if (tipo == 1) {
            Debito debito = new Debito(titular, conta);
            conta.adicionarCartao(debito);
            System.out.println("Cartão de débito criado!");
        } else if (tipo == 2) {
            double limite = usuarioLogado.getSalario() * 0.5; // 50% do salário
            Credito credito = new Credito(titular, conta, limite);
            conta.adicionarCartao(credito);
            System.out.println("Cartão de crédito criado com limite de R$" + limite);
        } else {
            System.out.println("Opção inválida!");
        }
    }

    private static void autorizarCompra(Conta conta) {
        System.out.println("=== FinWork ===");

        if (conta.getCartoes().isEmpty()) {
            System.out.println("Não há cartões vinculados a esta conta.");
            return;
        }

        System.out.println("Escolha o cartão:");
        for (int i = 0; i < conta.getCartoes().size(); i++) {
            System.out.println(i + " - " + conta.getCartoes().get(i).getResumo());
        }
        int idx = sc.nextInt();
        sc.nextLine();

        if (idx < 0 || idx >= conta.getCartoes().size()) {
            System.out.println("Cartão inválido!");
            return;
        }

        Cartao cartao = conta.getCartoes().get(idx);
        System.out.println("Valor da compra: ");
        double valor = sc.nextDouble();
        sc.nextLine();
        System.out.println("Descrição: ");
        String descricao = sc.nextLine();

        cartao.autorizarCompra(valor, descricao);
    }

    private static void pagarFatura(Conta conta) {

        System.out.println("=== FinWork ===");

        List<Cartao> creditos = conta.getCartoes().stream()
                .filter(c -> c instanceof Credito)
                .toList();

        if (creditos.isEmpty()) {
            System.out.println("Não há cartões de crédito nesta conta.");
            return;
        }

        for (int i = 0; i < creditos.size(); i++) {
            System.out.println(i + " - " + creditos.get(i).getResumo());
        }

        System.out.println("Escolha o cartão para pagar a fatura: ");
        int idx = sc.nextInt();
        sc.nextLine();

        if (idx < 0 || idx >= creditos.size()) {
            System.out.println("Cartão inválido!");
            return;
        }

        Credito cartaoCredito = (Credito) creditos.get(idx);
        cartaoCredito.pagarFatura();
    }

    private static void exibirCartoes(Conta conta) {

        System.out.println("=== FinWork ===");

        if (conta.getCartoes().isEmpty()) {
            System.out.println("Nenhum cartão vinculado a esta conta.");
            return;
        }
        conta.getCartoes().forEach(c -> System.out.println(c.getResumo()));
    }


} //classe main
