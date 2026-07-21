package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.UserResponse;
import com.secondhand.frontend.service.UserProfileService;
import com.secondhand.frontend.session.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class UserInfoController {

    @FXML
    private Label usernameLabel;
    @FXML
    private Label nameLabel;
    @FXML
    private Label phoneNumberLabel;
    @FXML
    private Label emailLabel;
    @FXML
    private  Button editProfileButton;
    @FXML
    private Button editPasswordButton;
    @FXML
    private Label errorField;

    private UserProfileService userProfileService = new UserProfileService();

    @FXML
    public void initialize(){
        errorField.setVisible(false);
        UserResponse userResponse = userProfileService.showProfile();

        if(userResponse.getStatus() == 200 || userResponse.getStatus() == 201){
            usernameLabel.setText(userResponse.getUsername());
            nameLabel.setText(userResponse.getName());
            phoneNumberLabel.setText(userResponse.getPhoneNumber());
            emailLabel.setText(userResponse.getEmail());
        }else {
            errorField.setText(userResponse.getMessage());
            errorField.setVisible(true);
        }

    }

    public void handleEditPassword(ActionEvent event){
        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/edit-password.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void handleEditProfile(ActionEvent event){
        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/edit-profile.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void handleFavorites(ActionEvent event){
        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/user-favorite.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }


    public void handleLogOut(ActionEvent event){

        SessionManager.clearSession();

        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/login.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
    public void handelMyAds(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/my-ads.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1366, 700));
            stage.show();
        } catch (IOException e) {
            System.err.println("خطا در بارگذاری صفحه: ");
            e.printStackTrace();
        }
    }

    public void handleBack(ActionEvent event){


        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/home.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}
