package com.secondhand.backend.exception;

public class WrongConfirmNewPasswordException extends RuntimeException{

    //constructor
    public WrongConfirmNewPasswordException(String message){
        super(message);
    }
}
