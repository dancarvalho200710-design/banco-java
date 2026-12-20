package br.com.banco.exception;

public class SaldoInsufucienteException extends  RuntimeException{
    public SaldoInsufucienteException(String message){
        super(message);
    }
}
