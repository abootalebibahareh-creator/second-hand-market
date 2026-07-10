package com.secondhand.backend.exception;

public class InvalidUsernameException extends RuntimeException{

    //constructor
    public InvalidUsernameException(String message){
        super(message);
    }
}
