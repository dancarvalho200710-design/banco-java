package br.com.banco;

import br.com.banco.exception.SaldoInsufucienteException;

public class ContaCorrente extends ContaBancaria{
    private double taxaSaque;

    public ContaCorrente(String titular, int numeroConta) {
        super(titular, numeroConta);
        this.ativarConta();
        this.depositar(50);
    }

    @Override 
    public void exibirDados() {
        System.out.println(getSaldo());
        System.out.println(getTitular());
        System.out.println(getNumeroConta());
        System.out.println(isStatus());
    }
    
    @Override
    public void sacar(double valor) {
        if (valor + taxaSaque > getSaldo() || !isStatus() || valor <= 0) {
            throw new SaldoInsufucienteException("Erro: Saldo insuficiente na Conta Corrente!");
        }
        this.saldo -= (valor + taxaSaque);
    }
    
    public double getTaxaSaque() {
        return taxaSaque;
    }
    public void setTaxaSaque(double taxaSaque) {
        if (taxaSaque < 0) {
            return;
        }
        this.taxaSaque = taxaSaque;
    }
}
