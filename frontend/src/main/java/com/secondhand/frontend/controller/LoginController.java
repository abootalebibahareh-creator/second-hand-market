package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.request.LoginRequest;
import com.secondhand.frontend.dto.response.LoginResponse;
import com.secondhand.frontend.service.AuthenticationService;
import com.secondhand.frontend.session.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private Button loginButton;
    @FXML
    private Hyperlink registerLink;
    @FXML
    private Label messageLabel;
    private final AuthenticationService authenticationService = new AuthenticationService();

    @FXML
    public void initialize() {
        messageLabel.setVisible(false);
    }

    @FXML
    public void handleLogin() throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if(username.isBlank() || password.isBlank()){
            messageLabel.setText("Please fill all field");
            messageLabel.setVisible(true);
            return;
        }

        if(password.length() <8){
            messageLabel.setText("Password must be at least 8 characters");
            messageLabel.setVisible(true);
            return;
        }


        LoginRequest loginRequest = new LoginRequest(username, password);
        LoginResponse loginResponse = authenticationService.login(loginRequest);

        if (loginResponse == null || loginResponse.getStatus() == 200) {

            SessionManager.setId(loginResponse.getId());
            SessionManager.setUsername(loginResponse.getUsername());
            SessionManager.setToken(loginResponse.getToken());

            Parent root ;

            if(loginResponse.getUsername().equals("admin")) {
                root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/admin.fxml"));
            }else {
                root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/home.fxml"));
            }

                Stage stage = (Stage) loginButton.getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();

                return;

        }

        messageLabel.setText(loginResponse.getMessage());
        messageLabel.setVisible(true);

    }

    @FXML
    public void handleRegister(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/register.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
}
