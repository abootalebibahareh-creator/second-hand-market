package com.secondhand.frontend.controller;

import com.secondhand.frontend.session.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminController {

    @FXML
    private Button usersButton;
    @FXML
    private Button advertisementButton;

    public void handleUsers(ActionEvent event){

        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/users.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void handleAdvertisement(ActionEvent event){

        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/advertisementForAdmin.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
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
            return;
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }

    public void handleCategoryButton(ActionEvent event){
        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/category-list-for-admin.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void handleReportButton(ActionEvent event){
        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/report-for-admin.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}
