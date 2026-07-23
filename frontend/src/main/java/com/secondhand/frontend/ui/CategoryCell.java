package com.secondhand.frontend.ui;

import com.secondhand.frontend.dto.response.CategoryOptionResponse;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.StackPane;

public class CategoryCell extends ListCell<CategoryOptionResponse> {

    private final StackPane root = new StackPane();
    private final Label nameLabel = new Label();

    public CategoryCell() {
        root.getStyleClass().add("category-cell");
        nameLabel.getStyleClass().add("category-cell-label");
        root.setAlignment(Pos.CENTER_LEFT);
        root.setPadding(new Insets(10, 14, 10, 14));
        root.getChildren().add(nameLabel);
    }

    @Override
    protected void updateItem(CategoryOptionResponse item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setText(null);
            setGraphic(null);
        } else {
            nameLabel.setText(item.getName());
            setGraphic(root);
        }
    }
}
