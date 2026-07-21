package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.request.EditProfileRequest;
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
import java.util.regex.Pattern;

public class EditProfileController {

    @FXML
    private TextField emailField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField phoneNumberField;
    @FXML
    private Button editButton;
    @FXML
    private Label errorLabel;
    @FXML
    private Label successLabel;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile("^09\\d{9}$");
    private UserProfileService userProfileService = new UserProfileService();

    @FXML
    public void initialize(){

        errorLabel.setVisible(false);
        successLabel.setVisible(false);

    }

    public void handleEdit(){

        errorLabel.setVisible(false);
        successLabel.setVisible(false);

        String name = nameField.getText();
        String email = emailField.getText();
        String phoneNumber = phoneNumberField.getText();

        if(name.isBlank() && email.isBlank() && phoneNumber.isBlank()){
            errorLabel.setText("Nothing to edit !");
            errorLabel.setVisible(true);
            return;
        }

        if(!email.isBlank() && !EMAIL_PATTERN.matcher(email).matches()){
            errorLabel.setText("Please enter a valid email address");
            errorLabel.setVisible(true);
            return;
        }

        if(!phoneNumber.isBlank() && !PHONE_NUMBER_PATTERN.matcher(phoneNumber).matches()){
            errorLabel.setText("Please enter a valid phone number");
            errorLabel.setVisible(true);
            return;
        }

        EditProfileRequest editProfileRequest = new EditProfileRequest();

        if(name.isBlank()){
            editProfileRequest.setName(null);
        }else {
            editProfileRequest.setName(name);
        }

        if(phoneNumber.isBlank()){
            editProfileRequest.setPhoneNumber(null);
        }else{
            editProfileRequest.setPhoneNumber(phoneNumber);
        }

        if(email.isBlank()){
            editProfileRequest.setEmail(null);
        }else {
            editProfileRequest.setEmail(email);
        }

        UserResponse userResponse = userProfileService.editProfile(editProfileRequest);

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
