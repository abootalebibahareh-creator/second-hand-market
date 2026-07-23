package com.secondhand.frontend.controller;




import com.secondhand.frontend.dto.request.CreateProductRequest;
import com.secondhand.frontend.dto.response.CategoryOptionResponse;
import com.secondhand.frontend.dto.response.CityOptionResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.enums.ProductCondition;
import com.secondhand.frontend.service.OptionService;
import com.secondhand.frontend.service.ProductService;
import com.secondhand.frontend.session.SessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.List;

public class ProductController {
    @FXML private TextField titleField;
    @FXML private TextArea descriptionField;
    @FXML private TextField priceField;
    @FXML private ComboBox<ProductCondition> conditionComboBox;
    @FXML private ComboBox<CategoryOptionResponse> categoryComboBox;
    @FXML private ComboBox<CityOptionResponse> cityComboBox;
    @FXML private ImageView imagePreview;
    @FXML private Label imageNameLabel;

    private File selectedImage;


    private final ProductService productService = new ProductService();

    @FXML
    public void initialize() {
        // پر کردن مقادیر وضعیت کالا مطابق با Enum بک‌اِند
        conditionComboBox.getItems().setAll(ProductCondition.values());


        List<CategoryOptionResponse> categories = OptionService.getCategories();
        categoryComboBox.getItems().addAll(categories);

        categoryComboBox.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(CategoryOptionResponse item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });

        //این تعیین می‌کند که آیتم انتخاب شده (وقتی منو بسته است) چطور روی بدنه ComboBox نمایش داده شود.
        categoryComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(CategoryOptionResponse item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });


        List<CityOptionResponse> cities = OptionService.getCities();
        cityComboBox.getItems().addAll(cities);

        cityComboBox.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(CityOptionResponse item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });

        //این تعیین می‌کند که آیتم انتخاب شده (وقتی منو بسته است) چطور روی بدنه ComboBox نمایش داده شود.
        cityComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(CityOptionResponse item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getName());
            }
        });
    }

    @FXML
    private void handleCreateAd() {
        // ۱. جمع‌آوری داده‌ها از فرم
        String title = titleField.getText().trim();
        String description = descriptionField.getText();
        String priceText = priceField.getText();
        ProductCondition condition = conditionComboBox.getValue();



        if (!title.matches(".*\\p{L}.*")) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid title",
                    "The title must contain at least one letter."
            );
            return;
        }

        CategoryOptionResponse selectedCategory = categoryComboBox.getValue();
        Long categoryId = selectedCategory != null ? selectedCategory.getId() : null;
        if (selectedCategory == null) {
            showAlert(Alert.AlertType.ERROR, "خطا", "لطفاً دسته بندی را انتخاب کنید.");
            return;
        }


        CityOptionResponse selectedCity = cityComboBox.getValue();
        Long cityId = selectedCity != null ? selectedCity.getId() : null;
        if (selectedCity == null) {
            showAlert(Alert.AlertType.ERROR, "خطا", "لطفاً شهر را انتخاب کنید.");
            return;
        }


        // ۲. اعتبار سنجی ساده (Validation)
        if (title.isEmpty() || priceText.isEmpty() || condition == null) {
            showAlert(Alert.AlertType.ERROR, "خطا", "لطفاً تمامی فیلدهای اجباری را پر کنید.");
            return;
        }

        try {
            Double price = Double.parseDouble(priceText);

            // ۳. ساختن Request
            CreateProductRequest request = new CreateProductRequest();
            request.setTitle(title);
            request.setDescription(description);
            request.setPrice(price);
            request.setCondition(condition);
            request.setCategoryId(categoryId);
            request.setCityId(cityId);

            ProductResponse response = productService.createProduct(request);

            if (response.getHttpStatus() == 201) {
                // اگر کاربر عکس انتخاب کرده باشد
                if (selectedImage != null) {

                    boolean imageUploaded = productService.uploadImage(response.getId(), selectedImage);

                    if (!imageUploaded) {
                        showAlert(Alert.AlertType.WARNING, "هشدار", "آگهی ثبت شد اما آپلود تصویر با مشکل مواجه شد.");
                        return;
                    }
                }

                showAlert(Alert.AlertType.INFORMATION, "موفقیت", "آگهی و تصویر با موفقیت ثبت شدند و آگهی در انتظار تایید است.");
                clearFields();

            } else {
                showAlert(Alert.AlertType.ERROR, "خطا در ثبت", response.getMessage());
            }

        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "خطا در قیمت", "لطفاً برای قیمت فقط عدد وارد کنید.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void clearFields() {
        titleField.clear();
        descriptionField.clear();
        priceField.clear();
        conditionComboBox.getSelectionModel().clearSelection();
        cityComboBox.getSelectionModel().clearSelection();
        categoryComboBox.getSelectionModel().clearSelection();
        selectedImage = null;
        imagePreview.setImage(null);
        imageNameLabel.setText("");
    }

    @FXML
    public void handleBackToHome(javafx.event.ActionEvent event) {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/home.fxml"));
            javafx.scene.Parent root = loader.load();
            javafx.stage.Stage stage = (javafx.stage.Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new javafx.scene.Scene(root, 1366, 700));
            stage.show();
        } catch (java.io.IOException e) {
            System.err.println("خطا در بازگشت به صفحه اصلی از ثبت آگهی!");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleChooseImage() {

        // فقط اجازه انتخاب یک تصویر را می‌دهیم
        if (selectedImage != null) {
            showAlert(Alert.AlertType.WARNING, "تصویر انتخاب شده", "برای هر آگهی فقط یک تصویر می‌توانید انتخاب کنید. ابتدا تصویر فعلی را حذف کنید.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("انتخاب تصویر آگهی");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));

        Stage stage = (Stage) titleField.getScene().getWindow();

        File image = fileChooser.showOpenDialog(stage);

        if (image != null) {
            selectedImage = image;

            // نمایش عکس
            Image previewImage = new Image(image.toURI().toString(), 150, 150, true, true);

            imagePreview.setImage(previewImage);

            // نمایش نام فایل
            imageNameLabel.setText(image.getName());

            System.out.println("Selected image: " + image.getAbsolutePath());
        }
    }

    @FXML
    private void handleRemoveImage() {
        selectedImage = null;
        // حذف عکس از Preview
        imagePreview.setImage(null);
        // پاک کردن نام فایل
        imageNameLabel.setText("");

        System.out.println("Selected image removed.");
    }



}
