package banco.app;

import javax.swing.JOptionPane;

import banco.model.Cliente;
import banco.model.ContaBancaria;
import banco.model.ContaCorrente;
import banco.model.ContaPoupanca;
import banco.service.BancoService;

public class SistemaBanco {

    public static void main(String[] args) {

        BancoService banco = new BancoService();

        int opcao;

        do {

            String menu =
                    "===== SISTEMA BANCÁRIO =====\n\n"
                    + "1 - Cadastrar Conta Corrente\n"
                    + "2 - Cadastrar Conta Poupança\n"
                    + "3 - Depositar\n"
                    + "4 - Sacar\n"
                    + "5 - Consultar Saldo\n"
                    + "6 - Exibir Extrato\n"
                    + "7 - Exibir Histórico\n"
                    + "8 - Listar Contas\n"
                    + "9 - Relatório Geral\n"
                    + "0 - Sair";

            try {

                opcao = Integer.parseInt(
                        JOptionPane.showInputDialog(menu));

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite uma opção válida.");

                opcao = -1;
            }

            switch (opcao) {

                case 1:
                    cadastrarContaCorrente(banco);
                    break;

                case 2:
                    cadastrarContaPoupanca(banco);
                    break;

                case 3:
                    realizarDeposito(banco);
                    break;

                case 4:
                    realizarSaque(banco);
                    break;

                case 5:
                    consultarSaldo(banco);
                    break;

                case 6:
                    exibirExtrato(banco);
                    break;

                case 7:
                    exibirHistorico(banco);
                    break;

                case 8:
                    banco.listarTodasAsContas();
                    break;

                case 9:
                    banco.exibirRelatorioGeral();
                    break;

                case 0:
                    JOptionPane.showMessageDialog(
                            null,
                            "Sistema encerrado.");
                    break;

                default:
                    JOptionPane.showMessageDialog(
                            null,
                            "Opção inválida.");
            }

        } while (opcao != 0);
    }

    private static void cadastrarContaCorrente(
            BancoService banco) {

        String nome;

        do {

            nome = JOptionPane.showInputDialog(
                    "Nome:");

            if (nome == null) {
                return;
            }

            if (!nome.matches("[a-zA-ZÀ-ÿ ]+")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Nome inválido.\n\nDigite apenas letras.");
            }

        } while (!nome.matches("[a-zA-ZÀ-ÿ ]+"));

        String cpf;

        do {

            cpf = JOptionPane.showInputDialog(
                    "CPF (11 números):");

            if (cpf == null) {
                return;
            }

            if (!cpf.matches("\\d{11}")) {

                JOptionPane.showMessageDialog(
                        null,
                        "CPF inválido.\n\nDigite exatamente 11 números.");
            }

        } while (!cpf.matches("\\d{11}"));

        String telefone;

        do {

            telefone = JOptionPane.showInputDialog(
                    "Telefone (11 números):");

            if (telefone == null) {
                return;
            }

            if (!telefone.matches("\\d{11}")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Telefone inválido.\n\nDigite exatamente 11 números.");
            }

        } while (!telefone.matches("\\d{11}"));

        String numeroConta;

        do {

            numeroConta = JOptionPane.showInputDialog(
                    "Número da Conta:");

            if (numeroConta == null) {
                return;
            }

            if (!numeroConta.matches("\\d+")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Número da conta inválido.\n\nDigite apenas números.");
            }

        } while (!numeroConta.matches("\\d+"));

        double saldo;

        while (true) {

            try {

                saldo = Double.parseDouble(
                        JOptionPane.showInputDialog(
                                "Saldo Inicial:"));

                if (saldo < 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Saldo inválido.\n\nO saldo não pode ser negativo.");

                    continue;
                }

                break;

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite apenas números.");
            }
        }

        double chequeEspecial;

        while (true) {

            try {

                chequeEspecial =
                        Double.parseDouble(
                                JOptionPane.showInputDialog(
                                        "Limite do Cheque Especial:"));

                if (chequeEspecial < 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Cheque especial inválido.\n\nO valor não pode ser negativo.");

                    continue;
                }

                break;

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite apenas números.");
            }
        }

        Cliente cliente =
                new Cliente(
                        nome,
                        cpf,
                        telefone);

        ContaCorrente conta =
                new ContaCorrente(
                        numeroConta,
                        cliente,
                        saldo,
                        chequeEspecial);

        if (banco.cadastrarContaCorrente(conta)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Conta Corrente cadastrada com sucesso.");

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Número da conta já existe.");
        }
    }
        
    private static void cadastrarContaPoupanca(
            BancoService banco) {

        String nome;

        do {

            nome = JOptionPane.showInputDialog(
                    "Nome:");

            if (nome == null) {
                return;
            }

            if (!nome.matches("[a-zA-ZÀ-ÿ ]+")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Nome inválido.\n\nDigite apenas letras.");
            }

        } while (!nome.matches("[a-zA-ZÀ-ÿ ]+"));

        String cpf;

        do {

            cpf = JOptionPane.showInputDialog(
                    "CPF (11 números):");

            if (cpf == null) {
                return;
            }

            if (!cpf.matches("\\d{11}")) {

                JOptionPane.showMessageDialog(
                        null,
                        "CPF inválido.\n\nDigite exatamente 11 números.");
            }

        } while (!cpf.matches("\\d{11}"));

        String telefone;

        do {

            telefone = JOptionPane.showInputDialog(
                    "Telefone (11 números):");

            if (telefone == null) {
                return;
            }

            if (!telefone.matches("\\d{11}")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Telefone inválido.\n\nDigite exatamente 11 números.");
            }

        } while (!telefone.matches("\\d{11}"));

        String numeroConta;

        do {

            numeroConta = JOptionPane.showInputDialog(
                    "Número da Conta:");

            if (numeroConta == null) {
                return;
            }

            if (!numeroConta.matches("\\d+")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Número da conta inválido.\n\nDigite apenas números.");
            }

        } while (!numeroConta.matches("\\d+"));

        double saldo;

        while (true) {

            try {

                saldo = Double.parseDouble(
                        JOptionPane.showInputDialog(
                                "Saldo Inicial:"));

                if (saldo < 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Saldo inválido.\n\nO saldo não pode ser negativo.");

                    continue;
                }

                break;

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite apenas números.");
            }
        }

        Cliente cliente =
                new Cliente(
                        nome,
                        cpf,
                        telefone);

        ContaPoupanca conta =
                new ContaPoupanca(
                        numeroConta,
                        cliente,
                        saldo);

        if (banco.cadastrarContaPoupanca(
                conta)) {

            JOptionPane.showMessageDialog(
                    null,
                    "Conta Poupança cadastrada com sucesso.\n\n"
                    + "Taxa de rendimento mensal fixa: 0,5%");

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Número da conta já existe.");
        }
    }    
    
    private static void realizarDeposito(
            BancoService banco) {

        ContaBancaria conta = null;

        while (conta == null) {

            String numeroConta =
                    JOptionPane.showInputDialog(
                            "Número da conta:");

            if (numeroConta == null) {
                return;
            }

            conta =
                    banco.buscarConta(
                            numeroConta);

            if (conta == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Conta inexistente.");
            }
        }

        while (true) {

            try {

                double valor =
                        Double.parseDouble(
                                JOptionPane.showInputDialog(
                                        "Valor do depósito:"));

                if (valor <= 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "O valor do depósito deve ser maior que zero.");

                    continue;
                }

                conta.depositar(valor);

                break;

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite apenas números.");
            }
        }
    }

    private static void realizarSaque(
            BancoService banco) {

        ContaBancaria conta = null;

        while (conta == null) {

            String numeroConta =
                    JOptionPane.showInputDialog(
                            "Número da conta:");

            if (numeroConta == null) {
                return;
            }

            conta =
                    banco.buscarConta(
                            numeroConta);

            if (conta == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Conta inexistente.");
            }
        }

        while (true) {

            try {

                double valor =
                        Double.parseDouble(
                                JOptionPane.showInputDialog(
                                        "Valor do saque:"));

                if (valor <= 0) {

                    JOptionPane.showMessageDialog(
                            null,
                            "O valor do saque deve ser maior que zero.");

                    continue;
                }

                conta.sacar(valor);

                break;

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite apenas números.");
            }
        }
    }

    private static void consultarSaldo(
            BancoService banco) {

        ContaBancaria conta = null;

        while (conta == null) {

            String numeroConta =
                    JOptionPane.showInputDialog(
                            "Número da conta:");

            if (numeroConta == null) {
                return;
            }

            conta =
                    banco.buscarConta(
                            numeroConta);

            if (conta == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Conta inexistente.");
            }
        }

        conta.exibirSaldo();
    }

    private static void exibirExtrato(
            BancoService banco) {

        ContaBancaria conta = null;

        while (conta == null) {

            String numeroConta =
                    JOptionPane.showInputDialog(
                            "Número da conta:");

            if (numeroConta == null) {
                return;
            }

            conta =
                    banco.buscarConta(
                            numeroConta);

            if (conta == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Conta inexistente.");
            }
        }

        conta.gerarExtrato();
    }

    private static void exibirHistorico(
            BancoService banco) {

        ContaBancaria conta = null;

        while (conta == null) {

            String numeroConta =
                    JOptionPane.showInputDialog(
                            "Número da conta:");

            if (numeroConta == null) {
                return;
            }

            conta =
                    banco.buscarConta(
                            numeroConta);

            if (conta == null) {

                JOptionPane.showMessageDialog(
                        null,
                        "Conta inexistente.");
            }
        }

        conta.exibirHistorico();
    }
}


