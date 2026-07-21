package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.request.RegisterRequest;
import com.secondhand.frontend.dto.response.RegisterResponse;
import com.secondhand.frontend.service.AuthenticationService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.regex.Pattern;

public class RegisterController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPasswordField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField phoneNumberField;
    @FXML
    private Button registerButton;
    @FXML
    private Hyperlink loginLink;
    @FXML
    private Label messageLabel;

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern PHONE_NUMBER_PATTERN = Pattern.compile("^09\\d{9}$");
    private final AuthenticationService authenticationService = new AuthenticationService();


    @FXML
    public void initialize() {
        messageLabel.setVisible(false);
    }

    @FXML
    public void handleLogin(ActionEvent event) throws IOException{
        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/login.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    public void handleRegister(){

        String username = usernameField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String email = emailField.getText();
        String name = nameField.getText();
        String phoneNumber = phoneNumberField.getText();

        if(username.isBlank() || password.isBlank() || confirmPassword.isBlank() || email.isBlank() || name.isBlank() || phoneNumber.isBlank()){
            messageLabel.setText("Please fill all fields");
            messageLabel.setVisible(true);
            return;
        }

        if (!(password.length() >= 8)) {
            messageLabel.setText("Password must be at least 8 characters");
            messageLabel.setVisible(true);
            return;
        }

        if (!password.equals(confirmPassword)) {
            messageLabel.setText("Passwords do not match");
            messageLabel.setVisible(true);
            return;
        }

        if (!EMAIL_PATTERN.matcher(email).matches()){
            messageLabel.setText("Please enter a valid email address");
            messageLabel.setVisible(true);
            return;
        }

        if(!PHONE_NUMBER_PATTERN.matcher(phoneNumber).matches()){
            messageLabel.setText("Please enter a valid phone number");
            messageLabel.setVisible(true);
            return;
        }

        RegisterRequest registerRequest = new RegisterRequest(username , email , password , name , phoneNumber);
        RegisterResponse registerResponse = authenticationService.register(registerRequest);
        messageLabel.setText(registerResponse.getMessage());
        messageLabel.setVisible(true);

        Parent root  = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/login.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        Stage stage = (Stage) registerButton.getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
}
