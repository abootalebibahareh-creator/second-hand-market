package com.secondhand.backend.exception;

public class UserAlreadyBlockedException extends RuntimeException{
    //constructor
    public UserAlreadyBlockedException(String message){
        super(message);
    }
}
