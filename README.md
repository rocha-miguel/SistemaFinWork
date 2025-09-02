FinWork App
Descrição

FinWork é um sistema bancário em Java que permite gerenciar usuários, contas e cartões diretamente pelo terminal. O projeto suporta operações como depósito, saque, transferência, Pix e gerenciamento de cartões de débito e crédito.

Funcionalidades

Cadastro e autenticação de usuários.

Criação de contas: Corrente e Poupança.

Acesso às contas para:

Visualizar resumo da conta

Depositar e sacar

Realizar Pix e transferências

Consultar histórico de transações e última transação

Gestão de cartões:

Criar cartões de débito e crédito

Autorizar compras

Pagar fatura (cartão de crédito)

Listar cartões vinculados à conta

Exibição de dados do usuário com valores formatados.

Tecnologias Utilizadas

Java 24 (ou superior)

Orientação a Objetos (OO)

Collections (List, ArrayList)

Manipulação de datas (LocalDate)

Entrada de dados via Scanner

Estrutura de dados do projeto:

br.com.miguel.finwork
│
├── model
│   ├── login
│   │   └── Usuario.java
│   ├── contas
│   │   ├── Conta.java
│   │   ├── Corrente.java
│   │   └── Poupanca.java
│   └── cartao
│       ├── Cartao.java
│       ├── Debito.java
│       └── Credito.java
│
├── util
│   └── Formatador.java
│
└── view
    └── Menu.java

Como Rodar

Clone o repositório:

git clone <URL_DO_REPOSITORIO>


Abra o projeto em sua IDE (IntelliJ, Eclipse, VS Code etc.).

Compile e execute a classe principal Menu.java.

Siga as instruções no terminal para criar usuários, contas e gerenciar cartões.

Observações

O salário do usuário define o limite do cartão de crédito.

Valores monetários são exibidos formatados via a classe Formatador.

Sistema desenvolvido para uso em terminal, sem interface gráfica.
