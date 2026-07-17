package com.secondhand.backend.exception;

public class UserBlockedException extends RuntimeException{
    //constructor
    public UserBlockedException(String message){
        super(message);
    }
}
