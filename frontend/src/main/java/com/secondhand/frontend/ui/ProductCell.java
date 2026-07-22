package com.secondhand.frontend.ui;

import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.enums.ProductCondition;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class ProductCell extends ListCell<ProductResponse> {

    private final HBox cardLayout = new HBox();
    private final ImageView imageView = new ImageView();
    private final VBox textLayout = new VBox(5);
    private final Label titleLabel = new Label();
    private final Label priceLabel = new Label();
    private final Label detailsLabel = new Label();

    public ProductCell() {
        // اختصاص دادن کلاس‌های CSS تعریف شده در مرحله دوم
        cardLayout.getStyleClass().add("product-card-container");
        imageView.getStyleClass().add("product-card-image");
        titleLabel.getStyleClass().add("product-card-title");
        priceLabel.getStyleClass().add("product-card-price");
        detailsLabel.getStyleClass().add("product-card-details");

        // تنظیمات تصویر
        imageView.setFitWidth(100);
        imageView.setFitHeight(100);
        imageView.setPreserveRatio(true);

        // چیدمان
        textLayout.getChildren().addAll(titleLabel, priceLabel, detailsLabel);
        cardLayout.getChildren().addAll(imageView, textLayout);
    }

    @Override
    protected void updateItem(ProductResponse item, boolean empty) {
        super.updateItem(item, empty);

        if (empty || item == null) {
            setText(null);
            setGraphic(null);
            //هانا این کار رو کردم تا عکس قبلی باقی نمونه
            imageView.setImage(null);
        } else {
            titleLabel.setText(item.getTitle());
            priceLabel.setText(String.format("%,.0f تومان", item.getPrice()));

            String conditionPersian = getConditionLabel(item.getCondition());
            String city = item.getCityName() != null ? item.getCityName() : "نامشخص";
            detailsLabel.setText("وضعیت: " + conditionPersian + " | شهر: " + city);

            loadProductImage(item);

            setGraphic(cardLayout);
        }
    }

    private void loadPlaceholderImage() {
        try {
            Image placeholder = new Image(getClass().getResourceAsStream("/com/secondhand/frontend/images/placeholder.png"));
            imageView.setImage(placeholder);
        } catch (Exception e) {
            imageView.setImage(null);
        }
    }

    private void loadProductImage(ProductResponse item) {

        if (item.getImageUrls() == null || item.getImageUrls().isEmpty()) {
            loadPlaceholderImage();
            return;
        }

        String imageUrl = item.getImageUrls().get(0);
        Image image = ImageLoader.loadImage(imageUrl, 100, 100);

        if (image != null) {
            imageView.setImage(image);
        } else {
            loadPlaceholderImage();
        }
    }

    public static String getConditionLabel(ProductCondition condition) {
        if (condition == null) return "نامشخص";
        return switch (condition) {
            case NEW -> "نو";
            case LIKE_NEW -> "در حد نو";
            case GOOD -> "خوب";
            case FAIR -> "کارکرده";
            case POOR -> "خراب / نیازمند تعمیر";
            default -> condition.name();
        };
    }
}
