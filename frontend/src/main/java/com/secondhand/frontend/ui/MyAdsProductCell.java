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
    private final Button soldButton = new Button("فروخته شد");
    private final VBox actionsBox = new VBox(10);

    private final Consumer<ProductResponse> onEdit;
    private final Consumer<ProductResponse> onDelete;
    private final Consumer<ProductResponse> onSold;

    public MyAdsProductCell(
            Consumer<ProductResponse> onEdit,
            Consumer<ProductResponse> onDelete,
            Consumer<ProductResponse> onSold
    ) {
        this.onEdit = onEdit;
        this.onDelete = onDelete;
        this.onSold = onSold;

        configureButtons();
        configureActionsBox();

        cardLayout.getChildren().add(actionsBox);
    }

    private void configureButtons() {
        editButton.getStyleClass().add("my-ad-edit-button");
        deleteButton.getStyleClass().add("my-ad-delete-button");
        soldButton.getStyleClass().add("my-ad-sold-button");

        editButton.setPrefWidth(100);
        deleteButton.setPrefWidth(100);
        soldButton.setPrefWidth(100);

        editButton.setMaxWidth(Double.MAX_VALUE);
        deleteButton.setMaxWidth(Double.MAX_VALUE);
        soldButton.setMaxWidth(Double.MAX_VALUE);

        editButton.setTooltip(new Tooltip("ویرایش اطلاعات آگهی"));
        deleteButton.setTooltip(new Tooltip("حذف این آگهی"));
        soldButton.setTooltip(new Tooltip("ثبت این آگهی به عنوان فروخته شده"));
    }

    private void configureActionsBox() {
        actionsBox.getStyleClass().add("my-ad-actions");
        actionsBox.setAlignment(Pos.CENTER_RIGHT);
        actionsBox.setPadding(new Insets(8));
        actionsBox.getChildren().addAll(editButton, deleteButton,soldButton);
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
        soldButton.setOnAction(event -> {
            event.consume();

            if (onSold != null) {
                onSold.accept(item);
            }
        });
    }
}
