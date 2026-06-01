package banco.model;

import javax.swing.JOptionPane;

public class ContaCorrente extends ContaBancaria {

    private double limiteChequeEspecial;
    private double limiteDisponivel;

    public ContaCorrente(
            String numeroConta,
            Cliente titular,
            double saldo,
            double limiteChequeEspecial) {

        super(
                numeroConta,
                titular,
                saldo);

        this.limiteChequeEspecial =
                limiteChequeEspecial;

        this.limiteDisponivel =
                limiteChequeEspecial;
    }

    @Override
    public boolean sacar(double valor) {

        if (valor <= 0) {

            JOptionPane.showMessageDialog(null, "O valor do saque deve ser maior que zero.");

            return false;
        }

        if (valor <= getSaldo()) {
        	
        	setSaldo(getSaldo() - valor);

            registrarTransacao("SAQUE",valor);

            JOptionPane.showMessageDialog(null, "Saque realizado com sucesso.\n\n" + "Valor: R$ " + String.format("%.2f", valor));

            return true;
        }

        double valorChequeEspecial = valor - getSaldo();

        int resposta = JOptionPane.showConfirmDialog(null,"Saldo insuficiente.\n\n" + "Deseja utilizar o cheque especial?\n\n"
                      + "Valor necessário: R$ " + String.format("%.2f", valorChequeEspecial),"Cheque Especial", JOptionPane.YES_NO_OPTION);

        if (resposta != JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(null,"Operação cancelada.");

            return false;
        }

        return usarChequeEspecial(valorChequeEspecial,valor);
    }

    public boolean usarChequeEspecial(double valorChequeEspecial,double valorTotalSaque) {

        if (valorChequeEspecial > limiteDisponivel) {

            JOptionPane.showMessageDialog(null,"Limite do cheque especial insuficiente.");

            return false;
        }

        limiteDisponivel -= valorChequeEspecial;

        setSaldo(0);

        registrarTransacao("SAQUE COM CHEQUE ESPECIAL", valorTotalSaque);

        JOptionPane.showMessageDialog(null, "Saque realizado com sucesso.\n\n" + "Valor Sacado: R$ " + String.format( "%.2f",
                   valorTotalSaque)+ "\n\nCheque Especial Restante: R$ " + String.format("%.2f", limiteDisponivel));

        return true;
    }

    @Override
    public void exibirSaldo() {

        double totalDisponivel = getSaldo() + limiteDisponivel;

        JOptionPane.showMessageDialog(null,"Saldo Atual: R$ " + String.format("%.2f",getSaldo()) + "\n\nCheque Especial Disponível: R$ "
        		+ String.format("%.2f",limiteDisponivel)+ "\n\nTotal Disponível: R$ " + String.format("%.2f", totalDisponivel));
    }

    @Override
    public void gerarExtrato() {

        StringBuilder extrato = new StringBuilder();

        extrato.append("===== EXTRATO CONTA CORRENTE =====\n\n");

        extrato.append(getTitular()).append("\n\n");

        extrato.append("Número da Conta: ").append(getNumeroConta()).append("\n");

        extrato.append("Saldo Atual: R$ ").append(String.format("%.2f", getSaldo())).append("\n");

        extrato.append("Cheque Especial Disponível: R$ ").append(String.format("%.2f", limiteDisponivel)).append("\n\n");

       
        extrato.append("HISTÓRICO\n\n");

        if (getHistorico().isEmpty()) {

            extrato.append("Nenhuma transação realizada até o momento.\n");

        } else {

            for (String item :getHistorico()) {

                extrato.append(item).append("\n");
            }
        }

        JOptionPane.showMessageDialog(null,extrato.toString());
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {

        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public double getLimiteDisponivel() {
        return limiteDisponivel;
    }

    public void setLimiteDisponivel(double limiteDisponivel) {

        this.limiteDisponivel = limiteDisponivel;
    }
    
    @Override
    public void depositar(double valor) {

        if (valor <= 0) {

            JOptionPane.showMessageDialog(null,"O valor do depósito deve ser maior que zero.");

            return;
        }

        double valorOriginal = valor;

        double valorUtilizadoCheque = limiteChequeEspecial - limiteDisponivel;

        if (valorUtilizadoCheque > 0) {

            double valorParaRecompor = Math.min(valor, valorUtilizadoCheque);

            limiteDisponivel += valorParaRecompor;

            valor -= valorParaRecompor;
        }

        if (valor > 0) {

            setSaldo(getSaldo() + valor);
        }

        registrarTransacao("DEPÓSITO",valorOriginal);

        JOptionPane.showMessageDialog( null,"Depósito realizado com sucesso.\n\n" + "Valor: R$ " + String.format("%.2f",valorOriginal));
    }
}


