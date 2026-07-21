package com.secondhand.frontend.dto.response;

public class RegisterResponse {
    private String message;
    private int status;

    //constructor
    public RegisterResponse(String message , int status){
        this.message = message;
        this.status =status;
    }

    public RegisterResponse(){

    }

    //getter and setter method

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
