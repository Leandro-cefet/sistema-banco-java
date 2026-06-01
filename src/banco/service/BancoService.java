package banco.service;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import banco.model.ContaBancaria;
import banco.model.ContaCorrente;
import banco.model.ContaPoupanca;

public class BancoService {

    private List<ContaCorrente> contasCorrentes;
    private List<ContaPoupanca> contasPoupanca;

    public BancoService() {

        contasCorrentes = new ArrayList<ContaCorrente>();

        contasPoupanca = new ArrayList<ContaPoupanca>();
    }

    public boolean cadastrarContaCorrente(
            ContaCorrente conta) {

        if (buscarConta(conta.getNumeroConta()) != null) {

            return false;
        }

        contasCorrentes.add(conta);

        return true;
    }

    public boolean cadastrarContaPoupanca(
            ContaPoupanca conta) {

        if (buscarConta(conta.getNumeroConta()) != null) {

            return false;
        }

        contasPoupanca.add(conta);

        return true;
    }

    public ContaBancaria buscarConta(String numeroConta) {

        for (ContaCorrente conta : contasCorrentes) {

            if (conta.getNumeroConta().equals(numeroConta)) {

                return conta;
            }
        }

        for (ContaPoupanca conta : contasPoupanca) {

            if (conta.getNumeroConta().equals(numeroConta)) {

                return conta;
            }
        }

        return null;
    }

    public void listarTodasAsContas() {

        StringBuilder lista =
                new StringBuilder();

        lista.append(
                "===== CONTAS CADASTRADAS =====\n\n");

        for (ContaCorrente conta :
                contasCorrentes) {

            lista.append(
                    "CONTA CORRENTE\n");

            lista.append(
                    "Número: ")
                 .append(
                         conta.getNumeroConta())
                 .append("\n");

            lista.append("Titular: ").append(conta.getTitular().getNome()) .append("\n");

            lista.append("Saldo: R$ ").append( String.format("%.2f", conta.getSaldo())).append("\n");

            lista.append("Cheque Especial: R$ ").append(String.format( "%.2f", conta.getLimiteDisponivel())).append("\n\n");
        }

        for (ContaPoupanca conta :contasPoupanca) {

            lista.append( "CONTA POUPANÇA\n");

            lista.append("Número: ").append(conta.getNumeroConta()).append("\n");

            lista.append("Titular: ").append( conta.getTitular().getNome()) .append("\n");

            lista.append("Saldo: R$ ").append(String.format("%.2f",conta.getSaldo())).append("\n");

            lista.append("Taxa de Rendimento: ").append(String.format("%.2f",conta.getTaxaRendimentoMensal() * 100)).append("%\n\n");
        }

        JOptionPane.showMessageDialog(null,lista.toString());
    }

    public double calcularPatrimonioTotal() {

        double total = 0;

        for (ContaCorrente conta :
                contasCorrentes) {

            total += conta.getSaldo();
        }

        for (ContaPoupanca conta :
                contasPoupanca) {

            total += conta.getSaldo();
        }

        return total;
    }

    public void exibirRelatorioGeral() {

        int totalCC =
                contasCorrentes.size();

        int totalCP =
                contasPoupanca.size();

        double patrimonioTotal = 0;

        ContaBancaria maiorSaldo = null;
        ContaBancaria menorSaldo = null;

        for (ContaCorrente conta :
                contasCorrentes) {

            patrimonioTotal +=
                    conta.getSaldo();

            if (maiorSaldo == null
                    || conta.getSaldo() >
                    maiorSaldo.getSaldo()) {

                maiorSaldo = conta;
            }

            if (menorSaldo == null
                    || conta.getSaldo() <
                    menorSaldo.getSaldo()) {

                menorSaldo = conta;
            }
        }

        for (ContaPoupanca conta :
                contasPoupanca) {

            patrimonioTotal +=
                    conta.getSaldo();

            if (maiorSaldo == null
                    || conta.getSaldo() >
                    maiorSaldo.getSaldo()) {

                maiorSaldo = conta;
            }

            if (menorSaldo == null
                    || conta.getSaldo() <
                    menorSaldo.getSaldo()) {

                menorSaldo = conta;
            }
        }

        String tipoMaior = "";
        String tipoMenor = "";

        if (maiorSaldo != null) {

            if (maiorSaldo instanceof ContaCorrente) {

                tipoMaior = "Conta Corrente";

            } else {

                tipoMaior = "Conta Poupança";
            }
        }

        if (menorSaldo != null) {

            if (menorSaldo instanceof ContaCorrente) {

                tipoMenor = "Conta Corrente";

            } else {

                tipoMenor = "Conta Poupança";
            }
        }

        StringBuilder relatorio =
                new StringBuilder();

        relatorio.append(
                "===== RELATÓRIO GERAL =====\n\n");

        relatorio.append(
                "Total de Contas Correntes: ")
                 .append(totalCC)
                 .append("\n");

        relatorio.append(
                "Total de Contas Poupança: ")
                 .append(totalCP)
                 .append("\n");

        relatorio.append(
                "Total de Contas: ")
                 .append(totalCC + totalCP)
                 .append("\n\n");

        relatorio.append(
                "Patrimônio Total do Banco: R$ ")
                 .append(
                         String.format(
                                 "%.2f",
                                 patrimonioTotal))
                 .append("\n\n");

        if (maiorSaldo != null) {

            relatorio.append(
                    "Conta com Maior Saldo\n");

            relatorio.append(
                    "Tipo: ")
                     .append(tipoMaior)
                     .append("\n");

            relatorio.append(
                    "Conta: ")
                     .append(
                             maiorSaldo.getNumeroConta())
                     .append("\n");

            relatorio.append(
                    "Saldo: R$ ")
                     .append(
                             String.format(
                                     "%.2f",
                                     maiorSaldo.getSaldo()))
                     .append("\n\n");
        }

        if (menorSaldo != null) {

            relatorio.append(
                    "Conta com Menor Saldo\n");

            relatorio.append(
                    "Tipo: ")
                     .append(tipoMenor)
                     .append("\n");

            relatorio.append(
                    "Conta: ")
                     .append(
                             menorSaldo.getNumeroConta())
                     .append("\n");

            relatorio.append(
                    "Saldo: R$ ")
                     .append(
                             String.format(
                                     "%.2f",
                                     menorSaldo.getSaldo()))
                     .append("\n");
        }

        JOptionPane.showMessageDialog(
                null,
                relatorio.toString());
    }

    public List<ContaCorrente>
            getContasCorrentes() {

        return contasCorrentes;
    }

    public void setContasCorrentes(
            List<ContaCorrente> contasCorrentes) {

        this.contasCorrentes =
                contasCorrentes;
    }

    public List<ContaPoupanca>
            getContasPoupanca() {

        return contasPoupanca;
    }

    public void setContasPoupanca(
            List<ContaPoupanca> contasPoupanca) {

        this.contasPoupanca =
                contasPoupanca;
    }
}

