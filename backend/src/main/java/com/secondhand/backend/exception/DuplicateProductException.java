package com.secondhand.backend.exception;

public class DuplicateProductException extends RuntimeException {
    public DuplicateProductException() {
        super("You have already registered an ad with this name.");
    }
}
