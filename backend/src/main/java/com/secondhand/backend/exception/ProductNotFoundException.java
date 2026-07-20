package com.secondhand.backend.exception;

public class ProductNotFoundException extends RuntimeException{
    //constructor
    public ProductNotFoundException(String message){
        super(message);
    }
}
