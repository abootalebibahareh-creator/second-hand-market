package com.secondhand.backend.exception;

public class OnlyActiveProductCanBeAddToFavoriteException extends RuntimeException {

    //constructor
    public OnlyActiveProductCanBeAddToFavoriteException(String message){
        super(message);
    }
}
