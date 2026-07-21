package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.AdminUserResponse;
import com.secondhand.frontend.dto.PendingProductResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.service.AdminService;
import com.secondhand.frontend.ui.ProductCell;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
    private boolean isFavorite = false; // وضعیت علاقه‌مندی موقت

    private ProductResponse currentProduct;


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



    public void setProduct(ProductResponse product) {
        this.currentProduct = product;

        // پر کردن فیلدهای محصول
        titleLabel.setText(product.getTitle());
        priceLabel.setText(String.format("%,.0f تومان", product.getPrice()));
        cityLabel.setText(product.getCityName() != null ? product.getCityName() : "نامشخص");
        descriptionTextArea.setText(product.getDescription() != null ? product.getDescription() : "توضیحی ثبت نشده است.");
        conditionLabel.setText(ProductCell.getConditionLabel(product.getCondition()));

        // پر کردن اطلاعات فروشنده (بر اساس DTO یا مقادیر پیش‌فرض در صورت خالی بودن)
        // اگر در ProductResponse فیلد نام فروشنده را داری، از آن استفاده کن.
        String sellerName = (product.getOwnerName() != null) ? product.getOwnerName() : "کاربر دست‌دوم";
        sellerNameLabel.setText(sellerName);

        //بهارررر اینو میذارم خودت کامل کنی
        /*
        double rating = (product.getOwnerRating() != null) ? product.getOwnerRating() : 4.5;
        int ratingCount = (product.getOwnerRatingCount() != null) ? product.getOwnerRatingCount() : 12;
*/

        double rating=4.9;
        int ratingCount=100;

        sellerRatingLabel.setText(String.format("%.1f از ۵", rating));
        sellerRatingCountLabel.setText(String.valueOf(ratingCount));

        // بارگذاری تصویر پیش‌فرض
        try {
            Image placeholder = new Image(getClass().getResourceAsStream("/com/secondhand/frontend/images/placeholder.png"));
            productImageView.setImage(placeholder);
        } catch (Exception e) {
            productImageView.setImage(null);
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
        if (favoriteButton.isSelected()) {
            favoriteButton.setText("♥");
            System.out.println("محصول به علاقه‌مندی‌ها اضافه شد.");
        } else {
            favoriteButton.setText("♡");
            System.out.println("محصول از علاقه‌مندی‌ها حذف شد.");
        }
    }

    @FXML
    public void handleSendMessage(ActionEvent event) {
        System.out.println("ارسال پیام به فروشنده: " + sellerNameLabel.getText() + " برای محصول: " + currentProduct.getTitle());
        // پیاده‌سازی متد ارسال پیام یا باز کردن چت روم در آینده
    }

    @FXML
    public void handleRateSeller(ActionEvent event) {
        System.out.println("ثبت امتیاز برای فروشنده: " + sellerNameLabel.getText());
        // پیاده‌سازی نمایش دیالوگ ثبت امتیاز ستاره‌ای در آینده
    }
}

