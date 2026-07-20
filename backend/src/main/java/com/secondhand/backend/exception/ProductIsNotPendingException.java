package com.secondhand.backend.exception;

public class ProductIsNotPendingException extends RuntimeException{

    //constructor
    public ProductIsNotPendingException(String message){
        super(message);
    }
}
