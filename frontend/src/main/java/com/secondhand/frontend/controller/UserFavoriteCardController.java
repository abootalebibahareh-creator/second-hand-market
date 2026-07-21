package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.AddOrRemoveFavoriteResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.service.FavoriteService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class UserFavoriteCardController {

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

    @FXML
    private Label errorField;

    private final FavoriteService favoriteService = new FavoriteService();

    private ProductResponse product;

    private Parent card;

    private VBox advertisementsContainer;


    public void setProduct(ProductResponse product) {

        this.product = product;

        titleLabel.setText(product.getTitle());
        priceLabel.setText(String.valueOf(product.getPrice()));
        ownerUsernameLabel.setText(product.getOwnerUsername());
        categoryNameLabel.setText(product.getCategoryName());
        cityLabel.setText(product.getCityName());
        conditionLabel.setText(String.valueOf(product.getCondition()));
        statusLabel.setText(String.valueOf(product.getStatus()));

        errorField.setText("");
    }


    public void setCard(Parent card) {
        this.card = card;
    }


    public void setAdvertisementsContainer(VBox advertisementsContainer) {
        this.advertisementsContainer = advertisementsContainer;
    }


    @FXML
    public void handleRemoveFromFavorite(ActionEvent event) {

        AddOrRemoveFavoriteResponse response =
                favoriteService.addOrRemoveFavorite(product.getId());

        if (response.getStatus() == 200) {

            advertisementsContainer.getChildren().remove(card);

        } else {

            errorField.setStyle("-fx-text-fill: red;");
            errorField.setText(response.getMessage());

        }
    }
}
