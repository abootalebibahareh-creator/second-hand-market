package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.request.ChangePasswordRequest;
import com.secondhand.frontend.dto.response.UserResponse;
import com.secondhand.frontend.service.UserProfileService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class EditPasswordController {

    @FXML
    private TextField currentPasswordLabel;
    @FXML
    private TextField passwordLabel;
    @FXML
    private TextField confirmPassword;
    @FXML
    private Button editButton;
    @FXML
    private Label errorLabel;
    @FXML
    private Label successLabel;

    private UserProfileService userProfileService = new UserProfileService();

    @FXML
    public void initialize(){

        errorLabel.setVisible(false);
        successLabel.setVisible(false);

    }

    public void handleEdit(){

        errorLabel.setVisible(false);
        successLabel.setVisible(false);

        String currentPassword = currentPasswordLabel.getText();
        String newPassword = passwordLabel.getText();
        String confirmNewPassword = confirmPassword.getText();

        if (currentPassword.length() < 8 || newPassword.length() <8 || confirmNewPassword.length() <8) {
            errorLabel.setText("Password must be at least 8 characters");
            errorLabel.setVisible(true);
            return;
        }

        if (!newPassword.equals(confirmNewPassword)) {
            errorLabel.setText("Passwords do not match");
            errorLabel.setVisible(true);
            return;
        }

        ChangePasswordRequest changePasswordRequest = new ChangePasswordRequest();
        changePasswordRequest.setCurrentPassword(currentPassword);
        changePasswordRequest.setNewPassword(newPassword);
        changePasswordRequest.setConfirmNewPassword(confirmNewPassword);
        UserResponse userResponse = userProfileService.editPassword(changePasswordRequest);

        if(userResponse.getStatus() == 200 || userResponse.getStatus() == 201){
            successLabel.setVisible(true);
            return;
        }else {
            errorLabel.setText(userResponse.getMessage());
            errorLabel.setVisible(true);
        }

    }

    public void handleComeBack(ActionEvent event){

        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/home.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Error in connection");
            return;
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
}
