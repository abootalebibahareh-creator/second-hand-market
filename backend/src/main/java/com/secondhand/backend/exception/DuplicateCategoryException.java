package com.secondhand.backend.exception;

public class DuplicateCategoryException extends RuntimeException{
    //constructor
    public DuplicateCategoryException(String message){
        super(message);
    }
}
