package com.secondhand.frontend.ui;

import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.enums.ProductCondition;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class ParentProductCell extends ListCell<ProductResponse> {

    protected final HBox cardLayout = new HBox(12);
    protected final ImageView imageView = new ImageView();
    protected final VBox textLayout = new VBox(5);
    protected final Label titleLabel = new Label();
    protected final Label priceLabel = new Label();
    protected final Label detailsLabel = new Label();
    protected final Region spacer = new Region();

    public ParentProductCell() {
        cardLayout.getStyleClass().add("product-card-container");
        imageView.getStyleClass().add("product-card-image");
        titleLabel.getStyleClass().add("product-card-title");
        priceLabel.getStyleClass().add("product-card-price");
        detailsLabel.getStyleClass().add("product-card-details");

        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(true);

        HBox.setHgrow(spacer, Priority.ALWAYS);

        textLayout.getChildren().addAll(titleLabel, priceLabel, detailsLabel);
        cardLayout.getChildren().addAll(imageView, textLayout, spacer);
    }

    @Override
    protected void updateItem(ProductResponse item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setText(null);
            setGraphic(null);
            return;
        }

        titleLabel.setText(item.getTitle());
        priceLabel.setText(String.format("%,.0f تومان", item.getPrice()));

        String conditionPersian = getConditionLabel(item.getCondition());
        String city = item.getCityName() != null ? item.getCityName() : "نامشخص";
        detailsLabel.setText("وضعیت: " + conditionPersian + " | شهر: " + city);

        try {
            Image placeholder = new Image(
                    getClass().getResourceAsStream("/com/secondhand/frontend/images/placeholder.png")
            );
            imageView.setImage(placeholder);
        } catch (Exception e) {
            imageView.setImage(null);
        }

        updateExtraContent(item);
        setGraphic(cardLayout);
    }

    protected void updateExtraContent(ProductResponse item) {
        // child classes can override
    }

    public static String getConditionLabel(ProductCondition condition) {
        if (condition == null) return "نامشخص";
        return switch (condition) {
            case NEW -> "نو";
            case LIKE_NEW -> "در حد نو";
            case GOOD -> "خوب";
            case FAIR -> "کارکرده";
            case POOR -> "خراب / نیازمند تعمیر";
        };
    }
}
