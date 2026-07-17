package com.secondhand.backend.exception;

public class UsernameAlreadyExistsException extends RuntimeException{

    //constructor
    public UsernameAlreadyExistsException(String message){
        super(message);
    }
}
