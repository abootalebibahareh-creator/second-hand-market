package com.secondhand.backend.exception;

public class DuplicateSellerRatingException extends RuntimeException{
    //constructor
    public DuplicateSellerRatingException(String message){
        super(message);
    }
}
