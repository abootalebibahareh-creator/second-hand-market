package com.secondhand.backend.exception;

public class ConversationNotFoundException extends RuntimeException {
    //constructor
    public ConversationNotFoundException(String message){
        super(message);
    }
}
