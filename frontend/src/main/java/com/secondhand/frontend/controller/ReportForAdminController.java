package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.ReportResponse;
import com.secondhand.frontend.service.AdminService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class ReportForAdminController {

    @FXML private Label usersLabel;
    @FXML private Label blockUsersLabel;
    @FXML private Label adsLabel;
    @FXML private Label pendingAdsLabel;
    @FXML private Label rejectedAdsLabel;
    @FXML private Label activeAdsLabel;
    @FXML private Label errorLabel;

    AdminService adminService = new AdminService();

    @FXML
    public void initialize(){
        errorLabel.setVisible(false);

        ReportResponse response = adminService.reportForAdmin();
        if(response.getStatus() == 200) {
            usersLabel.setText(String.valueOf(response.getNumberOfUsers()));
            blockUsersLabel.setText(String.valueOf(response.getNumberOfBlockedUser()));
            adsLabel.setText(String.valueOf(response.getNumberOfAds()));
            pendingAdsLabel.setText(String.valueOf(response.getNumberOfPendingAds()));
            rejectedAdsLabel.setText(String.valueOf(response.getNumberOfRejectedAds()));
            activeAdsLabel.setText(String.valueOf(response.getNumberOfActiveAds()));
        }else {
            errorLabel.setText(response.getMessage());
            errorLabel.setVisible(true);
        }

    }

    public void handleBack(ActionEvent event){
        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/admin.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }


}
