package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.PendingProductResponse;
import com.secondhand.frontend.service.AdminService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class AdvertisementForAdminController {

    @FXML
    private VBox advertisementsContainer;

    private final AdminService adminService = new AdminService();

    @FXML
    public void initialize() {
        loadPendingProducts();
    }

    private void loadPendingProducts() {

        List<PendingProductResponse> products = adminService.getAllPendingProduct();
        advertisementsContainer.getChildren().clear();

        for (PendingProductResponse product : products) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/advertisement-card.fxml"));

                AnchorPane card = loader.load();
                AdvertisementCardController controller = loader.getController();
                controller.setProduct(product);
                advertisementsContainer.getChildren().add(card);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void handleComeBack (ActionEvent event) throws IOException{

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/admin.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
}
