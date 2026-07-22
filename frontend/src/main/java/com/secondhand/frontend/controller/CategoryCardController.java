package com.secondhand.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CategoryCardController {

    @FXML
    private Label categoryLabel;

    public void setCategoryName(String categoryName) {
        categoryLabel.setText(categoryName);
    }
}
