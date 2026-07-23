package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.CategoryOptionResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.enums.ProductStatus;
import com.secondhand.frontend.service.OptionService;
import com.secondhand.frontend.service.ProductService;
import com.secondhand.frontend.ui.CategoryCell;
import com.secondhand.frontend.ui.ProductCell;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HomeController {

    @FXML
    private ListView<ProductResponse> productsListView;

    @FXML
    private ListView<CategoryOptionResponse> categoriesListView;

    @FXML
    private TextField searchField;

    @FXML
    private Button cancelButton;

    @FXML
    private Button searchButton;

    private final ProductService productService = new ProductService();

    @FXML
    public void initialize() {
        productsListView.setCellFactory(listView -> new ProductCell());
        categoriesListView.setCellFactory(listView -> new CategoryCell());


        productsListView.setOnMouseClicked(event -> {
            ProductResponse selectedProduct = productsListView.getSelectionModel().getSelectedItem();

            if (selectedProduct != null) {
                if (event.getClickCount() == 2) {
                    openProductDetails(selectedProduct);
                }
            }
        });
        categoriesListView.setOnMouseClicked(event -> {
            CategoryOptionResponse selectedCategory = categoriesListView.getSelectionModel().getSelectedItem();

            if (selectedCategory != null) {
                if (event.getClickCount() == 2) {
                    filterResultsByCategory(selectedCategory);
                }
            }
        });

        // دریافت آگهی‌ها از سرور و نمایش
        loadActiveProducts();
        loadCategories();

    }
    @FXML
    public void handleSearchButton(){
        if (searchField.getText() == null || searchField.getText().trim().isEmpty()) {
            loadActiveProducts();
            return;
        }
        loadSearchedProducts();
    }

    @FXML void handleCancelButton(){
        searchField.clear();
        loadActiveProducts();

    }

    private void loadCategories() {
        List<CategoryOptionResponse> categories = OptionService.getCategories();
        categoriesListView.setItems(FXCollections.observableArrayList(categories));
    }
    private void filterResultsByCategory(CategoryOptionResponse category){
        String text = searchField.getText().trim();
        List<ProductResponse> products = productService.getProductsByCategory(category.getId());
        productsListView.setItems(FXCollections.observableArrayList(products));
    }
    private void loadActiveProducts() {
        List<ProductResponse> products = productService.getProductsByStatus(ProductStatus.ACTIVE);
        productsListView.setItems(FXCollections.observableArrayList(products));
    }
    private void loadSearchedProducts() {
        String text = searchField.getText().trim();
        List<ProductResponse> products = productService.getProductsByTitleOrDescription(text);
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

    @FXML
    public void handleChatButton(ActionEvent event) {
        navigate(event, "/com/secondhand/frontend/fxml/chat-room.fxml");
    }

    // متد کمکی برای جابه‌جایی بین صفحات جهت جلوگیری از تکرار کد (DRY Principle)
    private void navigate(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root, 1366, 700));
            stage.show();
        } catch (IOException e) {
            System.err.println("خطا در بارگذاری صفحه: " + fxmlPath);
            e.printStackTrace();
        }
    }

    private void openProductDetails(ProductResponse product) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/ad.fxml"));
            Parent root = loader.load();

            // دریافت کنترلر جدید با اسم اصلاح‌شده
            AdvertisementCardController adController = loader.getController();
            adController.setProduct(product);

            // نمایش صفحه جدید با سایز هماهنگ شده (1366 در 700)
            Stage stage = (Stage) productsListView.getScene().getWindow();
            stage.setScene(new Scene(root, 1366, 700));
            stage.show();

        } catch (IOException e) {
            System.err.println("خطا در باز کردن صفحه جزئیات آگهی!");
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.setHeaderText(null); // ساده‌تر کردن رابط گرافیکی آلرت
        alert.showAndWait();
    }


}
