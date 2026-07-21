package com.secondhand.backend.exception;

public class UnauthorizedChatAccessException extends RuntimeException {
    //constructor
    public UnauthorizedChatAccessException(String message){
        super(message);
    }
}
