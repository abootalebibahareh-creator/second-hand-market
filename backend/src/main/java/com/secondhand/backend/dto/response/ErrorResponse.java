package com.secondhand.backend.dto.response;

public class ErrorResponse {

    private String message;
    private int status;

    //constructor
    public ErrorResponse(String message, int status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }
}
