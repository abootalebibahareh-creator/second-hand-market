package com.secondhand.backend.exception;

public class PhoneNumberAlreadyExistsException extends RuntimeException {

    //constructor
    public PhoneNumberAlreadyExistsException(String message){
        super(message);
    }

}
