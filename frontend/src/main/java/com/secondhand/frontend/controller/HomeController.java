package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.CategoryOptionResponse;
import com.secondhand.frontend.dto.response.CityOptionResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.enums.ProductCondition;
import com.secondhand.frontend.enums.ProductStatus;
import com.secondhand.frontend.service.OptionService;
import com.secondhand.frontend.service.ProductService;
import com.secondhand.frontend.ui.CategoryCell;
import com.secondhand.frontend.ui.CityCell;
import com.secondhand.frontend.ui.ProductCell;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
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

    @FXML
    private Button cityButton;

    @FXML
    private ComboBox<String> sortComboBox;
    @FXML
    private ComboBox<ProductCondition> conditionComboBox;

    @FXML
    private TextField minPriceField;
    @FXML
    private TextField maxPriceField;

    @FXML
    private Button priceFilterButton;
    @FXML
    private Button clearFiltersButton;

    @FXML
    private VBox cityDialog;
    @FXML
    private ListView<CityOptionResponse> citiesListView;
    @FXML
    private Button cityConfirmButton;
    @FXML
    private Button cityCancelButton;


    private final ProductService productService = new ProductService();

    @FXML
    public void initialize() {

        sortComboBox.setItems(FXCollections.observableArrayList(
                "جدیدترین‌ها",
                "ارزان‌ترین‌ها",
                "گران‌ترین‌ها"
        ));

        conditionComboBox.setItems(FXCollections.observableArrayList(ProductCondition.values()));

        categoriesListView.setCellFactory(listView -> new CategoryCell());
        citiesListView.setCellFactory(listView -> new CityCell());
        productsListView.setCellFactory(listView -> new ProductCell());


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
                if (event.getClickCount() == 1) {
                    filterResultsByCategory(selectedCategory);
                }
            }
        });

        conditionComboBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue == null) {
                loadActiveProducts();
                return;
            }

            filterProductsByCondition(newValue);
        });


        // دریافت آگهی‌ها از سرور و نمایش
        loadActiveProducts();
        loadCategories();

    }

    @FXML
    public void handleSearchButton() {
        categoriesListView.getSelectionModel().clearSelection();
        if (searchField.getText() == null || searchField.getText().trim().isEmpty()) {
            loadActiveProducts();
            return;
        }
        loadSearchedProducts();
    }

    private void loadCategories() {
        List<CategoryOptionResponse> categories = OptionService.getCategories();
        categoriesListView.setItems(FXCollections.observableArrayList(categories));
    }

    private void loadCities() {
        List<CityOptionResponse> cities = OptionService.getCities();
        citiesListView.setItems(FXCollections.observableArrayList(cities));
    }

    private void filterResultsByCategory(CategoryOptionResponse category) {
        List<ProductResponse> products = productService.getProductsByCategory(category.getId());
        productsListView.setItems(FXCollections.observableArrayList(products));
    }
    private void filterResultsByCity(CityOptionResponse city) {
        List<ProductResponse> products = productService.getProductsByCity(city.getId());
        productsListView.setItems(FXCollections.observableArrayList(products));
    }

    private void loadActiveProducts() {
        List<ProductResponse> products = productService.getProductsByStatus(ProductStatus.ACTIVE);
        productsListView.setItems(FXCollections.observableArrayList(products));
    }

    private void filterProductsByCondition(ProductCondition condition) {
        List<ProductResponse> products = productService.getProductsByCondition(condition);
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


    @FXML
    public void handleCityButton() {
        loadCities();
        cityDialog.setVisible(true);
        cityDialog.setManaged(true);
        categoriesListView.getSelectionModel().clearSelection();

        citiesListView.setOnMouseClicked(event -> {
            CityOptionResponse selectedCity = citiesListView.getSelectionModel().getSelectedItem();

            if (citiesListView != null) {
                if (event.getClickCount() == 1) {
                    filterResultsByCity(selectedCity);
                }
            }
        });
    }

    @FXML
    public void handleCityConfirmButton(ActionEvent event) {
        CityOptionResponse selectedCity = citiesListView.getSelectionModel().getSelectedItem();
        if (selectedCity == null) {
            return;
        }

        cityDialog.setVisible(false);
        cityDialog.setManaged(false);
    }

    @FXML
    public void handleCityCancelButton(ActionEvent event) {
        cityDialog.setVisible(false);
        cityDialog.setManaged(false);
    }

    @FXML
    public void handlePriceFilterButton(ActionEvent event) {

        String minText = minPriceField.getText() == null ? "" : minPriceField.getText().trim();
        String maxText = maxPriceField.getText() == null ? "" : maxPriceField.getText().trim();

        Double min = minText.isEmpty() ? null : Double.valueOf(minText);
        Double max = maxText.isEmpty() ? null : Double.valueOf(maxText);

        categoriesListView.getSelectionModel().clearSelection();
        // اینجا متد فیلتر قیمت را صدا بزن
        // loadFilteredProducts(min, max, selectedCondition, selectedSort, selectedCity)
    }

    @FXML
    public void handleClearFiltersButton(ActionEvent event) {
        minPriceField.clear();
        maxPriceField.clear();
        sortComboBox.getSelectionModel().clearSelection();
        conditionComboBox.getSelectionModel().clearSelection();
        citiesListView.getSelectionModel().clearSelection();
        searchField.clear();
        categoriesListView.getSelectionModel().clearSelection();

        loadActiveProducts();
    }


}
