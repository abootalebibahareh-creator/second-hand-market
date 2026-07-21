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

    public void handleUsers(ActionEvent event) throws IOException{

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/users.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void handleAdvertisement(ActionEvent event) throws IOException{

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/advertisementForAdmin.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    public void handleLogOut(ActionEvent event) throws IOException{

        SessionManager.clearSession();

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/login.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
}
