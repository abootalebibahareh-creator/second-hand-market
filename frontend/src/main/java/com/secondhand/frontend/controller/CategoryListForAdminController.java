package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.response.CategoryOptionResponse;
import com.secondhand.frontend.service.AdminService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class CategoryListForAdminController {

    @FXML
    private VBox categoryContainer;
    @FXML
    private Label errorLabel;
    @FXML
    private Label successLabel;
    @FXML
    private TextField addNameField;

    private final AdminService adminService= new AdminService();


    @FXML
    public void initialize() {
        errorLabel.setVisible(false);
        successLabel.setVisible(false);
        loadCategories();
    }

    @FXML
    private void handleAdd() {

        errorLabel.setVisible(false);
        successLabel.setVisible(false);

        String categoryName = addNameField.getText().trim();

        if (categoryName.isEmpty()) {
            errorLabel.setText("Please enter the category name");
            errorLabel.setVisible(true);
            return;
        }

        CategoryOptionResponse categoryOptionResponse = adminService.addCategory(categoryName);

        if (categoryOptionResponse.getStatus() == 200) {

            successLabel.setText("Category '" + categoryOptionResponse.getName() + "' added successfully");
            successLabel.setVisible(true);
            addNameField.clear();

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/category-card-for-admin.fxml"));
                Node categoryCard = loader.load();
                CategoryCardController controller = loader.getController();
                controller.setCategoryName(categoryOptionResponse.getName());
                categoryContainer.getChildren().add(categoryCard);

            } catch (IOException e) {
                e.printStackTrace();
                errorLabel.setText("Error in connection");
                errorLabel.setVisible(true);
            }

        } else {

            errorLabel.setText(categoryOptionResponse.getMessage());
            errorLabel.setVisible(true);
        }
    }

    private void loadCategories() {

        List<CategoryOptionResponse> categories = adminService.getAllCategory();
        for (CategoryOptionResponse category : categories) {
            try {

                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/category-card-for-admin.fxml"));
                Node categoryCard = loader.load();
                CategoryCardController controller = loader.getController();
                controller.setCategoryName(category.getName());

                categoryContainer.getChildren().add(categoryCard);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void handleComeBack(ActionEvent event){
        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/admin.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}
