package com.secondhand.backend.exception;

public class CannotUnBlockedAdminException extends RuntimeException{
    //constructor
    public CannotUnBlockedAdminException(String message){
        super(message);
    }
}
