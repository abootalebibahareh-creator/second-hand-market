package com.secondhand.backend.exception;

public class ImageNotFoundException extends RuntimeException{
    //constructor
    public ImageNotFoundException(String message){
        super(message);
    }
}
