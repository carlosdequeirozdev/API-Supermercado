package br.com.supermarket.v1.exception;

public class NotFoundException extends RuntimeException{

    public NotFoundException(String mesage){
        super(mesage);
    }
}
