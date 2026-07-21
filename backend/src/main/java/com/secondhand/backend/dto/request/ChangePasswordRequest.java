package com.secondhand.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChangePasswordRequest {

    @NotBlank(message = "Password is required")
    @Size(min = 8 , message = "Password must be at least 8 characters")
    private String currentPassword;
    @NotBlank(message = "Password is required")
    @Size(min = 8 , message = "Password must be at least 8 characters")
    private String newPassword;
    @NotBlank(message = "Password confirmation is required")
    private String confirmNewPassword;

    //constructor
    public ChangePasswordRequest(){

    }

    //getter and setter method

    public String getConfirmNewPassword() {
        return confirmNewPassword;
    }

    public void setConfirmNewPassword(String confirmNewPassword) {
        this.confirmNewPassword = confirmNewPassword;
    }

    public String getCurrentPassword() {
        return currentPassword;
    }

    public void setCurrentPassword(String currentPassword) {
        this.currentPassword = currentPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }
}
