package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.request.SellerRatingRequest;
import com.secondhand.frontend.dto.response.SellerRatingResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.service.SellerRatingService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;

import java.io.IOException;

public class RatingDialogController {

    @FXML
    private Label sellerNameLabel;
    @FXML
    private ToggleButton rating1Button;
    @FXML
    private ToggleButton rating2Button;
    @FXML
    private ToggleButton rating3Button;
    @FXML
    private ToggleButton rating4Button;
    @FXML
    private ToggleButton rating5Button;
    @FXML
    private TextArea commentTextArea;
    @FXML
    private Label messageLabel;

    private final SellerRatingService sellerRatingService = new SellerRatingService();
    private ProductResponse currentProduct;
    private Integer selectedRating;


    @FXML
    public void initialize() {

        messageLabel.setText("");

        rating1Button.setOnAction(event -> selectRating(1));
        rating2Button.setOnAction(event -> selectRating(2));
        rating3Button.setOnAction(event -> selectRating(3));
        rating4Button.setOnAction(event -> selectRating(4));
        rating5Button.setOnAction(event -> selectRating(5));

    }


    public void setProduct(ProductResponse product) {

        this.currentProduct = product;
        String sellerName = product.getOwnerName();
        if (sellerName == null || sellerName.isEmpty()) {
            sellerName = product.getOwnerUsername();
        }
        sellerNameLabel.setText(sellerName);

    }


    private void selectRating(int rating) {

        selectedRating = rating;
        rating1Button.setSelected(false);
        rating2Button.setSelected(false);
        rating3Button.setSelected(false);
        rating4Button.setSelected(false);
        rating5Button.setSelected(false);

        if (rating == 1) {
            rating1Button.setSelected(true);
        } else if (rating == 2) {
            rating2Button.setSelected(true);
        } else if (rating == 3) {
            rating3Button.setSelected(true);
        } else if (rating == 4) {
            rating4Button.setSelected(true);
        } else if (rating == 5) {
            rating5Button.setSelected(true);
        }

    }


    @FXML
    public void handleSubmitRating(ActionEvent event) {
        messageLabel.setText("");

        if (currentProduct == null) {
            messageLabel.setText("اطلاعات آگهی پیدا نشد");
            return;
        }
        if (selectedRating == null) {
            messageLabel.setText("لطفاً امتیاز خود را انتخاب کنید");
            return;
        }
        SellerRatingRequest request = new SellerRatingRequest();

        request.setScore(selectedRating);
        request.setComment(commentTextArea.getText());
        request.setProductId(currentProduct.getId());
        SellerRatingResponse response = sellerRatingService.addRating(request);

        if (response.getStatus() == 200) {
            messageLabel.setText("امتیاز شما با موفقیت ثبت شد");
            closeWindow(event);

        } else {
            messageLabel.setText(response.getMessage());

        }

    }


    @FXML
    public void handleCancel(ActionEvent event) {

        closeWindow(event);

    }


    private void closeWindow(ActionEvent event) {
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