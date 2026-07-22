package com.secondhand.backend.exception;

public class CannotAccessThisAdException extends RuntimeException{
    //constructor
    public CannotAccessThisAdException(String message){
        super(message);
    }
}
