package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.AdminUserResponse;
import com.secondhand.frontend.service.AdminService;
import com.secondhand.frontend.userRole.Role;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class UsersController {

    @FXML
    private VBox usersContainer;

    private AdminService adminService = new AdminService();

    @FXML
    public void initialize() {

        try {

            for(AdminUserResponse user : adminService.getAllUser()){
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/user-card.fxml"));
                AnchorPane card = loader.load();

                UserCardController controller = loader.getController();
                controller.setUser(user);
                usersContainer.getChildren().add(card);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void handleLogOut(ActionEvent event) throws IOException{

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/login.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }

    public void handleComeBack (ActionEvent event) throws IOException{

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/admin.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }


}
