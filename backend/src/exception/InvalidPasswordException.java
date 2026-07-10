package com.secondhand.backend.exception;

public class InvalidPasswordException extends RuntimeException{

    //constructor
    public InvalidPasswordException(String message){
        super(message);
    }
}
