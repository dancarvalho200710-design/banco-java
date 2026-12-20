package br.com.banco.exception;

public class ContaNaoCriadaException extends RuntimeException{
    public ContaNaoCriadaException(String message){
        super(message);
}
}
