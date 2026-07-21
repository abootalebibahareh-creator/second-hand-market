package com.secondhand.frontend.dto.response;

public class BlockOrUnBlockResponse {

    private String message;
    private int status;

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
