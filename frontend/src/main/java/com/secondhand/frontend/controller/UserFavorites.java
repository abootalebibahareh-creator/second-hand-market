package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.service.FavoriteService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class UserFavorites {

    @FXML
    private VBox advertisementsContainer;

    private final FavoriteService favoriteService = new FavoriteService();

    @FXML
    public void initialize() {

        loadFavorites();

    }

    private void loadFavorites() {

        List<ProductResponse> products = favoriteService.getMyFavorites();

        for (ProductResponse product : products) {

            try {

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/advertisement-favorite-card.fxml"));

                Parent card = loader.load();
                UserFavoriteCardController controller = loader.getController();
                controller.setProduct(product);
                controller.setCard(card);
                controller.setAdvertisementsContainer(advertisementsContainer);

                advertisementsContainer.getChildren().add(card);

            } catch (IOException e) {

                e.printStackTrace();

            }
        }
    }

    public void handleComeBack (ActionEvent event) throws IOException{

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/user-info.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
}
