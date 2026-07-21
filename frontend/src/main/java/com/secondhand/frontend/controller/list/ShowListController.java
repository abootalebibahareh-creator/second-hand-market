package com.secondhand.frontend.controller.list;


import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.service.ProductService;
import com.secondhand.frontend.ui.MyAdsProductCell;
import com.secondhand.frontend.ui.ProductCell;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;

public abstract class ShowListController {

    @FXML
    protected ListView<ProductResponse> productsView;

    protected final ProductService productService = new ProductService();


    protected void loadActiveProducts() {
    }


    protected void openProductDetails(ProductResponse product) {

    }

    // متد کمکی برای جابه‌جایی بین صفحات جهت جلوگیری از تکرار کد (DRY Principle)
    protected void navigate(ActionEvent event, String fxmlPath) {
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


}
