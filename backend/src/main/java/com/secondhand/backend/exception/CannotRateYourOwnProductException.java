package com.secondhand.backend.exception;

public class CannotRateYourOwnProductException extends RuntimeException{

    //constructor
    public CannotRateYourOwnProductException(String message){
        super(message);
    }
}
