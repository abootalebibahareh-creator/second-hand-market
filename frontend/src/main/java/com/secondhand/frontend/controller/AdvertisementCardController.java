package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.AdminUserResponse;
import com.secondhand.frontend.dto.PendingProductResponse;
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

public class AdvertisementCardController {

    @FXML
    private Label idLabel;
    @FXML
    private Label titleLabel;
    @FXML
    private Label priceLabel;
    @FXML
    private Label ownerUsernameLabel;
    @FXML
    private Label categoryNameLabel;
    @FXML
    private Label cityLabel;
    @FXML
    private Label conditionLabel;
    @FXML
    private Label statusLabel;

    private AdminService adminService = new AdminService();

    private PendingProductResponse product;

    public void setProduct(PendingProductResponse response){

        this.product = response;

        idLabel.setText(String.valueOf(response.getId()));
        titleLabel.setText(response.getTitle());
        priceLabel.setText(String.valueOf(response.getPrice()));
        ownerUsernameLabel.setText(response.getOwnerUsername());
        categoryNameLabel.setText(response.getCategoryName());
        cityLabel.setText(response.getCityName());
        conditionLabel.setText(String.valueOf(response.getCondition()));

        statusLabel.setText("Pending");

    }

    @FXML
    private void handleViewDetails(ActionEvent event) {

        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/advertisement-info-for-admin.fxml"));

            Parent root = loader.load();

            AdvertisementInfoForAdminController controller = loader.getController();

            controller.loadProduct(product.getId());

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
