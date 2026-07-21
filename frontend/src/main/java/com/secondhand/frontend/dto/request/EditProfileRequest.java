package com.secondhand.frontend.dto.request;

public class EditProfileRequest {

    private String name;
    private String email;
    private String phoneNumber;
    private  int status;
    private String message;

    //constructor
    public EditProfileRequest(String email , String name , String phoneNumber){
        this.email = email;
        this.name = name;
        this.phoneNumber = phoneNumber;

    }

    public EditProfileRequest(){

    }

    //getter and setter method
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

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
