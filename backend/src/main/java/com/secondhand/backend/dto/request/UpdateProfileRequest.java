package com.secondhand.backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class UpdateProfileRequest {

    @Size(min = 3, message = "Minimum character for name is 3")
    private String name;
    @Email(message = "Email is invalid")
    private String email;
    @Pattern(regexp = "^09\\d{9}$",message = "Phone number must be a valid Iranian mobile number")
    private String phoneNumber;

    //constructor
    public UpdateProfileRequest(){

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
}
