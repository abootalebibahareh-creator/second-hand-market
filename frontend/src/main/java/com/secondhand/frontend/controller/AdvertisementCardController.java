package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.AddOrRemoveFavoriteResponse;
import com.secondhand.frontend.dto.response.PendingProductResponse;
import com.secondhand.frontend.dto.response.SellerRatingSummaryResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.service.AdminService;
import com.secondhand.frontend.service.FavoriteService;
import com.secondhand.frontend.service.SellerRatingService;
import com.secondhand.frontend.ui.ImageLoader;
import com.secondhand.frontend.util.Translation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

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
    @FXML
    private Label labelErrorFavorite;

    @FXML
    private ImageView productImageView;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private ToggleButton favoriteButton;

    // فیلدهای مربوط به فروشنده
    @FXML
    private Label sellerNameLabel;
    @FXML
    private Label sellerRatingLabel;
    @FXML
    private Label sellerRatingCountLabel;
    private boolean isFavorite = false;

    private ProductResponse currentProduct;


    private FavoriteService favoriteService = new FavoriteService();
    private AdminService adminService = new AdminService();
    private SellerRatingService sellerRatingService = new SellerRatingService();

    private PendingProductResponse product;

    @FXML
    public void initialize(){
        if (labelErrorFavorite != null) {
            labelErrorFavorite.setVisible(false);
        }
    }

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



    public void setProduct(ProductResponse product) {
        this.currentProduct = product;

        // پر کردن فیلدهای محصول
        titleLabel.setText(product.getTitle());
        priceLabel.setText(String.format("%,.0f تومان", product.getPrice()));
        cityLabel.setText(product.getCityName() != null ? product.getCityName() : "نامشخص");
        descriptionTextArea.setText(product.getDescription() != null ? product.getDescription() : "توضیحی ثبت نشده است.");
        conditionLabel.setText(Translation.getConditionLabel(product.getCondition()));

        // پر کردن اطلاعات فروشنده (بر اساس DTO یا مقادیر پیش‌فرض در صورت خالی بودن)
        // اگر در ProductResponse فیلد نام فروشنده را داری، از آن استفاده کن.
        String sellerName = (product.getOwnerName() != null) ? product.getOwnerName() : "کاربر دست‌دوم";
        sellerNameLabel.setText(sellerName);

        SellerRatingSummaryResponse ratingResponse = sellerRatingService.getSellerRatingSummary(product.getOwnerId());
        if (ratingResponse.getStatus() == 200) {

            Double rating = ratingResponse.getAverageScore();
            Long ratingCount = ratingResponse.getTotalRatings();

            sellerRatingLabel.setText(String.format("%.1f از ۵", rating));

            sellerRatingCountLabel.setText(String.valueOf(ratingCount));

        } else {

            sellerRatingLabel.setText("نامشخص");
            sellerRatingCountLabel.setText("0");
        }

        loadFavoriteStatus();



        //بارگذاری تصویر آگهی
        loadProductImage(product);
    }

    private void loadPlaceholderImage() {

        try {
            Image placeholder = new Image(getClass().getResourceAsStream("/com/secondhand/frontend/images/placeholder.png"));
            productImageView.setImage(placeholder);

        } catch (Exception e) {
            productImageView.setImage(null);
        }
    }

    private void loadProductImage(ProductResponse product) {

        if (product.getImageUrls() == null || product.getImageUrls().isEmpty()) {
            loadPlaceholderImage();
            return;
        }

        String imageUrl = product.getImageUrls().get(0);
        Image image = ImageLoader.loadImage(imageUrl, 350, 350);

        if (image != null) {
            productImageView.setImage(image);
        } else {
            loadPlaceholderImage();
        }
    }


    @FXML
    public void handleBackToHome(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/home.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1366, 700)); // تنظیم سایز جدید برای صفحه هوم
            stage.show();
        } catch (IOException e) {
            System.err.println("خطا در بازگشت به صفحه اصلی");
            e.printStackTrace();
        }
    }

    @FXML
    public void handleContactSeller(ActionEvent event) {
        System.out.println("نمایش اطلاعات تماس فروشنده: " + sellerNameLabel.getText());
        // بهار جان، اینجا در آینده می‌توانی یک دیالوگ پاپ‌آپ باز کنی که شماره تماس را نشان دهد.
    }

    //بهارررر
    //وقتی میگه is selected یعنی انتخاب شده
    //else هم به معنی اینه که امتخاب نشده الان
    @FXML
    public void handleToggleFavorite(ActionEvent event) {

        labelErrorFavorite.setVisible(false);

        if (currentProduct == null) {
            return;
        }

        AddOrRemoveFavoriteResponse response = favoriteService.addOrRemoveFavorite(currentProduct.getId());

        if (response.getStatus() == 200) {

            if (favoriteButton.isSelected()) {
                favoriteButton.setText("♥");
            } else {
                favoriteButton.setText("♡");
            }

            System.out.println(response.getMessage());

        } else {

            System.out.println("Favorite Error: " + response.getMessage());

            labelErrorFavorite.setText(response.getMessage());
            labelErrorFavorite.setVisible(true);

            favoriteButton.setSelected(!favoriteButton.isSelected());
        }

    }

    @FXML
    public void handleSendMessage(ActionEvent event) {
        System.out.println("ارسال پیام به فروشنده: " + sellerNameLabel.getText() + " برای محصول: " + currentProduct.getTitle());
        // پیاده‌سازی متد ارسال پیام یا باز کردن چت روم در آینده
    }

    @FXML
    public void handleRateSeller(ActionEvent event) {
        if (currentProduct == null) {
            System.out.println("اطلاعات آگهی پیدا نشد");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/rating-dialog.fxml"));

            Parent root = loader.load();
            RatingDialogController controller = loader.getController();
            controller.setProduct(currentProduct);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1366, 700));
            stage.show();

        } catch (IOException e) {

            System.err.println("خطا در باز کردن صفحه امتیازدهی");
            e.printStackTrace();

        }
    }

    private void loadFavoriteStatus() {

        if (currentProduct == null) {
            return;
        }

        List<ProductResponse> favorites = favoriteService.getMyFavorites();
        boolean isFavorite = false;

        for (ProductResponse favorite : favorites) {
            if (favorite.getId().equals(currentProduct.getId())) {
                isFavorite = true;
                break;
            }
        }

        favoriteButton.setSelected(isFavorite);
        if (isFavorite) {
            favoriteButton.setText("♥");
        } else {
            favoriteButton.setText("♡");
        }
    }
}

