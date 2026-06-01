package banco.model;

import banco.interfaces.Operavel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.swing.JOptionPane;

public abstract class ContaBancaria implements Operavel {

    private String numeroConta;
    private Cliente titular;
    private double saldo;
    private List<String> historico;

    public ContaBancaria(String numeroConta,Cliente titular,double saldo) {

        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldo;

        historico = new ArrayList<String>();
    }

    @Override
    public void depositar(double valor) {

        if (valor <= 0) {

            JOptionPane.showMessageDialog(null,"O valor do depósito deve ser maior que zero.");

            return;
        }

        saldo += valor;

        registrarTransacao("DEPÓSITO",valor);

        JOptionPane.showMessageDialog(null,"Depósito realizado com sucesso.\n\n" + "Valor: R$ " + String.format("%.2f",valor));
    }

    @Override
    public boolean sacar(double valor) {

        if (valor <= 0) {

            JOptionPane.showMessageDialog(null,"O valor do saque deve ser maior que zero.");

            return false;
        }

        if (valor > saldo) {

            JOptionPane.showMessageDialog(null, "Saldo insuficiente.");

            return false;
        }

        saldo -= valor;

        registrarTransacao( "SAQUE", valor);

        JOptionPane.showMessageDialog( null, "Saque realizado com sucesso.\n\n" + "Valor: R$ "+ String.format("%.2f",valor));

        return true;
    }

    @Override
    public void exibirSaldo() { 

        JOptionPane.showMessageDialog(null,"Saldo Atual: R$ " + String.format("%.2f",saldo));
    }

    protected void registrarTransacao(String tipoOperacao,double valor) {

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        String registro = formato.format(new Date()) + " | " + tipoOperacao + " | R$ " + String.format("%.2f",valor);

        historico.add(registro);
    }

    public void exibirHistorico() {

        if (historico.isEmpty()) {

            JOptionPane.showMessageDialog(null, "Nenhuma transação encontrada.");

            return;
        }

        StringBuilder texto = new StringBuilder();

        for (String item :historico) {texto.append(item).append("\n");
        }

        JOptionPane.showMessageDialog(null,texto.toString());
    }

    public abstract void gerarExtrato();

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {

        this.numeroConta = numeroConta;
    }

    public Cliente getTitular() {
        return titular;
    }

    public void setTitular(Cliente titular) {

        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {

        this.saldo = saldo;
    }

    public List<String> getHistorico() {
        return historico;
    }

    public void setHistorico(List<String> historico) {

        this.historico = historico;
    }
}

