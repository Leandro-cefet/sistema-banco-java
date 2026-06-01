package banco.model;

import javax.swing.JOptionPane;

public class ContaPoupanca extends ContaBancaria {

    private static final double TAXA_RENDIMENTO_MENSAL = 0.005;

    public ContaPoupanca(String numeroConta,Cliente titular,double saldo) {

        super(numeroConta,titular,saldo);
    }

    public double calcularRendimento() {

        return getSaldo() * TAXA_RENDIMENTO_MENSAL;
    }

    public void aplicarRendimento() {

        double rendimento = calcularRendimento();

        setSaldo(getSaldo()+ rendimento);

        registrarTransacao("RENDIMENTO",rendimento);
    }

    @Override
    public void depositar(double valor) {

        super.depositar(valor);
    }

    @Override
    public boolean sacar(double valor) {

        return super.sacar(valor);
    }

    @Override
    public void gerarExtrato() {

        aplicarRendimento();

        StringBuilder extrato = new StringBuilder();

        extrato.append("===== EXTRATO CONTA POUPANÇA =====\n\n");

        extrato.append(getTitular()).append("\n\n");

        extrato.append("Número da Conta: ").append(getNumeroConta()).append("\n");

        extrato.append("Saldo Atual: R$ ").append(String.format("%.2f",getSaldo())).append("\n");

        extrato.append("Taxa de Rendimento Mensal: ").append(String.format("%.2f",TAXA_RENDIMENTO_MENSAL * 100)).append("%\n");

        extrato.append("Rendimento Estimado Próximo Mês: R$ ").append(String.format("%.2f",calcularRendimento())).append("\n\n");

        extrato.append("HISTÓRICO\n\n");

        if (getHistorico().isEmpty()) {

            extrato.append("Nenhuma transação realizada até o momento.\n");

        } else {

            for (String item : getHistorico()) {extrato.append(item).append("\n");
            }
        }

        JOptionPane.showMessageDialog(null, extrato.toString());
    }

    public double getTaxaRendimentoMensal() {

        return TAXA_RENDIMENTO_MENSAL;
    }
}

