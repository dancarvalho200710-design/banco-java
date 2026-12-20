package br.com.banco.exception;

public class ValorDepositoInvalidoException extends RuntimeException{
    public ValorDepositoInvalidoException(String message){
        super(message);
    }
}
