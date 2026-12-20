package br.com.banco;

import java.util.Scanner;

import br.com.banco.exception.NomeInvalidoException;
import br.com.banco.exception.ValorDepositoInvalidoException;

public abstract class ContaBancaria {
    private String titular;
    private int numeroConta;
    protected double saldo;
    private boolean status;

    public ContaBancaria(String titular, int numeroConta) {
        if (titular.matches(".*\\d.*")) {
            throw new NomeInvalidoException("O nome titular nao pode conter números!");
        }
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0;
        this.status = false;
    }

    public void ativarConta(){
        this.status = true;
    };
    public void desativarConta(){
        if (isStatus()) {
            this.status = false;
        }
        return;
    };
    public void depositar(double valor){
        if (valor <= 0 || isStatus() == false) {
            throw new ValorDepositoInvalidoException("Valor do saque menor ou igual a zero!");
        }
        this.saldo += valor;
    };
    public abstract void sacar(double valor);
    public abstract void exibirDados();
    
    public boolean isStatus() {
        return status;
    }
    
    public String getTitular() {
        return titular;
    }
    public void setTitular(String titular) {
        this.titular = titular;
    }
    public int getNumeroConta() {
        return numeroConta;
    }
    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }
    public double getSaldo() {
        return saldo;
    }
}
