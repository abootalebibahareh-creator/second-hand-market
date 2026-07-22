package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.ActiveOrRejectedProductResponse;
import com.secondhand.frontend.dto.response.ProductDetailsForAdminResponse;
import com.secondhand.frontend.service.AdminService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;

public class AdvertisementInfoForAdminController {
    @FXML
    private Label idLabel;

    @FXML
    private Label titleLabel;

    @FXML
    private Label descriptionLabel;

    @FXML
    private Label priceLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label conditionLabel;

    @FXML
    private Label ownerUsernameLabel;

    @FXML
    private Label categoryLabel;

    @FXML
    private Label cityLabel;

    @FXML
    private TextField descriptionField;

    @FXML
    private Label errorLabel;

    @FXML
    private Label errorLabel2;

    @FXML
    private ImageView productImageView;

    private ProductDetailsForAdminResponse product;

    private final AdminService adminService = new AdminService();

    @FXML
    public void initialize(){
        errorLabel.setVisible(false);
        errorLabel2.setVisible(false);
    }

    public void setProduct(ProductDetailsForAdminResponse product) {

        this.product = product;

        idLabel.setText(String.valueOf(product.getId()));
        titleLabel.setText(product.getTitle());
        descriptionLabel.setText(product.getDescription());
        priceLabel.setText(String.valueOf(product.getPrice()));
        statusLabel.setText(product.getStatus().name());
        conditionLabel.setText(product.getCondition().name());
        ownerUsernameLabel.setText(product.getOwnerUsername());
        categoryLabel.setText(product.getCategoryName());
        cityLabel.setText(product.getCityName());

        loadProductImage(product);
    }

    private void loadProductImage(ProductDetailsForAdminResponse product) {

        if (product.getImagePaths() == null || product.getImagePaths().isEmpty()) {
            loadPlaceholderImage();
            return;
        }

        String imageUrl = product.getImagePaths().get(0);
        Image image = com.secondhand.frontend.ui.ImageLoader.loadImage(imageUrl, 540, 550);

        if (image != null) {
            productImageView.setImage(image);
        } else {
            loadPlaceholderImage();
        }
    }



    private void loadPlaceholderImage() {

        try {
            Image placeholder = new Image(getClass().getResourceAsStream("/com/secondhand/frontend/images/placeholder.png"));
            productImageView.setImage(placeholder);

        } catch (Exception e) {
            productImageView.setImage(null);
        }
    }

    public void loadProduct(Long id){

        ProductDetailsForAdminResponse response = adminService.getProductDetails(id);

        if(response != null){
            setProduct(response);
        }
    }

    public void handleAccept(){

        ActiveOrRejectedProductResponse response = adminService.activeProduct(product.getId());

        if(response.getStatus() == 200){
            errorLabel2.setStyle("-fx-text-fill: green;");
            errorLabel2.setText(response.getMessage());
            errorLabel2.setVisible(true);
        }else{

            errorLabel2.setStyle("-fx-text-fill: red;");
            errorLabel2.setText("Operation failed.");
            errorLabel2.setVisible(false);

        }
    }

    public void handleReject(){

        String description = descriptionField.getText();

        if(description.isEmpty()){
            errorLabel.setText("Please enter description");
            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setVisible(true);
            return;

        }

        ActiveOrRejectedProductResponse response = adminService.rejectProduct(product.getId() ,description);

        if(response.getStatus() == 200){
            errorLabel.setStyle("-fx-text-fill: green;");
            errorLabel.setText(response.getMessage());
            errorLabel.setVisible(true);
        }else{

            errorLabel.setStyle("-fx-text-fill: red;");
            errorLabel.setText("Operation failed.");
            errorLabel.setVisible(false);

        }
    }

    public void handleComeBack (ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/admin.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
}
