package com.secondhand.backend.exception;

public class CannotRemoveFileException extends RuntimeException{
    //constructor
    public CannotRemoveFileException(String message){
        super(message);
    }
}
