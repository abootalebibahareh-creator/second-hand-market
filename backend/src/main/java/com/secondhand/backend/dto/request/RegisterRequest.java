package com.secondhand.backend.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
    //وقتی کسی می خواهد ثبت نام کند چه اطلاعاتی از اون بگیریم
    @NotBlank(message = "Username is required")
    @Size(min = 3 , max = 30 , message = "Username must be between 3 and 30 characters")
    private String username;
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min = 8 , message = "Password must be at least 8 characters")
    private String password;
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must not exceed 100 characters")
    private String name;
    @NotBlank(message = "PhoneNumber is required")
    @Pattern(regexp = "^09\\d{9}$" , message = "Phone number must be a valid Iranian mobile number") // ^  شروع رشته ، \\d یک رقم ، {9} تکرار 9 رقم،$ پایان رشته
    private String phoneNumber;

    //constructor
    public RegisterRequest(){

    }

    //getter and setter method
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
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
