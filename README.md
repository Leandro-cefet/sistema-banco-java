# Sistema Bancário em Java

## Descrição do Projeto

O Sistema Bancário em Java é uma aplicação desenvolvida com Programação Orientada a Objetos (POO) que simula operações bancárias básicas por meio de uma interface 
gráfica utilizando JOptionPane.

O sistema permite o cadastro e gerenciamento de contas correntes e contas poupança, realizando operações como depósitos, saques, consulta de saldo, emissão de extratos, 
visualização de histórico de transações, listagem de contas e geração de relatórios gerais do banco.

Além das funcionalidades básicas, o sistema possui validações de entrada, controle de cheque especial para contas correntes, 
cálculo automático de rendimento para contas poupança e registro completo das movimentações realizadas pelos clientes.

## Funcionalidades

### Contas Correntes

* Cadastro de contas correntes.
* Controle de saldo.
* Controle de cheque especial.
* Saques utilizando saldo e cheque especial.
* Recomposição automática do cheque especial após depósitos.
* Consulta de saldo.
* Emissão de extrato.
* Histórico de transações.

### Contas Poupança

* Cadastro de contas poupança.
* Taxa de rendimento fixa de 0,5% ao mês.
* Aplicação automática do rendimento.
* Consulta de saldo.
* Emissão de extrato.
* Histórico de transações.

### Operações Gerais

* Depósitos.
* Saques.
* Consulta de saldo.
* Emissão de extratos.
* Consulta de histórico.
* Listagem de contas cadastradas.
* Relatório geral do banco.

## Tecnologias Utilizadas

* Java 21
* Java Swing (JOptionPane)
* Programação Orientada a Objetos (POO)
* Collections Framework (ArrayList)

### IDE Utilizada

* Eclipse IDE


## Como Compilar e Executar

### 1. Abrir o projeto

Abra a pasta do projeto no Visual Studio Code.

### 2. Verificar a instalação do Java

No terminal execute:

```bash
java --version
```

e

```bash
javac --version
```

A versão deve ser compatível com Java 21.

### 3. Compilar o projeto

Compile todos os arquivos Java do projeto.

Exemplo:

```bash
javac banco/interfaces/*.java banco/model/*.java banco/service/*.java banco/app/*.java
```

### 4. Executar o sistema

Execute a classe principal:

```bash
java banco.app.SistemaBanco
```

Após a execução será exibido o menu principal do sistema.

# Estrutura do Projeto

## Pacote banco.interfaces

### Operavel

Interface responsável por definir as operações básicas que toda conta bancária deve possuir:

* depositar()
* sacar()
* exibirSaldo()

## Pacote banco.model

### Cliente

Representa os dados do cliente.

Responsabilidades:

* Armazenar nome.
* Armazenar CPF.
* Armazenar telefone.
* Formatar CPF para exibição.
* Formatar telefone para exibição.

### ContaBancaria

Classe abstrata que representa uma conta bancária genérica.

Responsabilidades:

* Armazenar número da conta.
* Armazenar titular.
* Armazenar saldo.
* Armazenar histórico de transações.
* Implementar depósitos.
* Implementar saques básicos.
* Registrar transações.
* Exibir histórico.

### ContaCorrente

Classe que herda de ContaBancaria.

Responsabilidades:

* Controlar cheque especial.
* Permitir utilização do cheque especial.
* Recompor automaticamente o cheque especial após depósitos.
* Exibir saldo disponível.
* Gerar extrato da conta corrente.


### ContaPoupanca

Classe que herda de ContaBancaria.

Responsabilidades:

* Controlar rendimento da poupança.
* Calcular rendimento mensal.
* Aplicar rendimento automaticamente.
* Registrar rendimentos no histórico.
* Gerar extrato da conta poupança.

## Pacote banco.service

### BancoService

Classe responsável pelas regras de negócio do sistema.

Responsabilidades:

* Cadastrar contas correntes.
* Cadastrar contas poupança.
* Buscar contas.
* Listar contas.
* Gerar relatório geral.
* Controlar o patrimônio do banco.

## Pacote banco.app

### SistemaBanco

Classe principal do sistema.

Responsabilidades:

* Exibir menu principal.
* Receber dados do usuário.
* Validar entradas.
* Chamar os serviços responsáveis pelas operações.
* Controlar o fluxo da aplicação.


# Conceitos de Programação Orientada a Objetos Utilizados

## Encapsulamento

Os atributos das classes foram declarados como privados e acessados por meio de getters e setters.

## Herança

As classes ContaCorrente e ContaPoupanca herdam da classe abstrata ContaBancaria.

## Polimorfismo

Objetos ContaCorrente e ContaPoupanca podem ser tratados como ContaBancaria.

## Abstração

A classe ContaBancaria define comportamentos comuns para todos os tipos de conta.

## Interface

A interface Operavel define operações obrigatórias para as contas bancárias.


# Diagrama Textual da Hierarquia

```text
Operavel
    ▲
    │
ContaBancaria (abstrata)
    ▲
    ├───────────────┐
    │               │
ContaCorrente   ContaPoupanca

Cliente

BancoService

SistemaBanco
```


# Validações Implementadas

* Nome aceita apenas letras.
* CPF aceita exatamente 11 dígitos.
* Telefone aceita exatamente 11 dígitos.
* Número da conta aceita apenas números.
* Não permite saldo inicial negativo.
* Não permite cheque especial negativo.
* Não permite depósitos menores ou iguais a zero.
* Não permite saques menores ou iguais a zero.
* Não permite operações em contas inexistentes.
* Não permite cadastro de contas duplicadas.


# Relatório Geral

O relatório geral do banco exibe:

* Quantidade de contas correntes.
* Quantidade de contas poupança.
* Quantidade total de contas.
* Patrimônio total do banco.
* Conta com maior saldo.
* Conta com menor saldo.
* Tipo da conta com maior saldo.
* Tipo da conta com menor saldo.


# Autor

Aluno: Leandro Otávio de Almeida

Turma: 2 período de Informática

Disciplina: Programação Orientada a Objetos

