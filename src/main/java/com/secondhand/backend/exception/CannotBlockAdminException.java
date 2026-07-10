package com.secondhand.backend.exception;

public class CannotBlockAdminException extends RuntimeException{
    //constructor
    public CannotBlockAdminException(String message){
        super(message);
    }
}
