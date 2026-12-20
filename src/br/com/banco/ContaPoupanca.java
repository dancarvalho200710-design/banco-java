package br.com.banco;

import br.com.banco.exception.SaldoInsufucienteException;

public class ContaPoupanca extends ContaBancaria{
    
    public ContaPoupanca(String titular, int numeroConta) {
        super(titular, numeroConta);
        this.ativarConta();
    }
    public void aplicarRendimento(double rendimento){
        if (rendimento < 0) {
            return;
        }
        this.depositar(rendimento);
    }

    @Override 
    public void exibirDados() {
        System.out.println("NUMERO DA CONTA: " + getNumeroConta());
        System.out.println("TITULAR: " + getTitular());
        System.out.println("STATUS: " + isStatus());
        System.out.println("SALDO: " + getSaldo());
    }

    @Override
    public void sacar(double valor) {
        if (valor > getSaldo() || valor <= 0 || !isStatus()) {
            throw new SaldoInsufucienteException("Erro: Saldo insuficiente na Conta Poupanca!");
        } 
        this.saldo -= valor;
        
    }

}
