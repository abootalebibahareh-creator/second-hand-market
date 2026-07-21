package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.enums.ProductStatus;
import com.secondhand.frontend.service.ProductService;
import com.secondhand.frontend.ui.ProductCell;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class HomeController {

    @FXML
    private ListView<ProductResponse> productsListView;

    private final ProductService productService = new ProductService();

    @FXML
    public void initialize() {
        // اتصال کلاس سلول سفارشی به ListView
        productsListView.setCellFactory(listView -> new ProductCell());

        // دریافت آگهی‌ها از سرور و نمایش
        loadActiveProducts();
    }

    private void loadActiveProducts() {
        List<ProductResponse> products = productService.getProductsByStatus(ProductStatus.ACTIVE);
        productsListView.setItems(FXCollections.observableArrayList(products));
    }

    @FXML
    public void handleUserInfo(ActionEvent event) {
        navigate(event, "/com/secondhand/frontend/fxml/user-info.fxml");
    }

    @FXML
    public void handleCreateAd(ActionEvent event) {
        navigate(event, "/com/secondhand/frontend/fxml/create-ad.fxml");
    }

    // متد کمکی برای جابه‌جایی بین صفحات جهت جلوگیری از تکرار کد (DRY Principle)
    private void navigate(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1600, 900));
            stage.show();
        } catch (IOException e) {
            System.err.println("خطا در بارگذاری صفحه: " + fxmlPath);
            e.printStackTrace();
        }
    }
}
