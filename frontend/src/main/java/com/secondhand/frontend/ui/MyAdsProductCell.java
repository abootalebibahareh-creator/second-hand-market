package com.secondhand.frontend.ui;

import com.secondhand.frontend.dto.response.ProductResponse;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class MyAdsProductCell extends ParentProductCell {

    private final Button editButton = new Button("ویرایش");
    private final Button deleteButton = new Button("حذف");
    private final VBox actionsBox = new VBox(10);

    private final Consumer<ProductResponse> onEdit;
    private final Consumer<ProductResponse> onDelete;

    public MyAdsProductCell(
            Consumer<ProductResponse> onEdit,
            Consumer<ProductResponse> onDelete
    ) {
        this.onEdit = onEdit;
        this.onDelete = onDelete;

        configureButtons();
        configureActionsBox();

        cardLayout.getChildren().add(actionsBox);
    }

    private void configureButtons() {
        editButton.getStyleClass().add("my-ad-edit-button");
        deleteButton.getStyleClass().add("my-ad-delete-button");

        editButton.setPrefWidth(100);
        deleteButton.setPrefWidth(100);

        editButton.setMaxWidth(Double.MAX_VALUE);
        deleteButton.setMaxWidth(Double.MAX_VALUE);

        editButton.setTooltip(new Tooltip("ویرایش اطلاعات آگهی"));
        deleteButton.setTooltip(new Tooltip("حذف این آگهی"));
    }

    private void configureActionsBox() {
        actionsBox.getStyleClass().add("my-ad-actions");
        actionsBox.setAlignment(Pos.CENTER_RIGHT);
        actionsBox.setPadding(new Insets(8));
        actionsBox.getChildren().addAll(editButton, deleteButton);
    }

    @Override
    protected void updateExtraContent(ProductResponse item) {
        editButton.setOnAction(event -> {
            event.consume();

            if (onEdit != null) {
                onEdit.accept(item);
            }
        });

        deleteButton.setOnAction(event -> {
            event.consume();

            if (onDelete != null) {
                onDelete.accept(item);
            }
        });
    }
}
