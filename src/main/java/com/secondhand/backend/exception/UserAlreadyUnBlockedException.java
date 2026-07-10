package com.secondhand.backend.exception;

public class UserAlreadyUnBlockedException extends RuntimeException{
    //constructor
    public UserAlreadyUnBlockedException(String message){
        super(message);
    }

}
