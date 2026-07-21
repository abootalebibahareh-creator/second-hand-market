package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.request.UpdateProductRequest;
import com.secondhand.frontend.dto.response.*;
import com.secondhand.frontend.enums.ProductCondition;
import com.secondhand.frontend.service.ProductService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class EditAdController {

    @FXML private TextField titleField;
    @FXML private TextField priceField;
    @FXML private TextArea descriptionField;
    @FXML private ComboBox<ProductCondition> conditionComboBox;
    @FXML private ComboBox<CategoryOptionResponse> categoryComboBox;
    @FXML private ComboBox<CityOptionResponse> cityComboBox;

    private final ProductService productService = new ProductService();
    private ProductResponse originalProduct;

    public void initialize() {
        // پر کردن کامبو باکس‌ها
        conditionComboBox.getItems().setAll(ProductCondition.values());
        categoryComboBox.getItems().addAll(productService.getCategories());
        cityComboBox.getItems().addAll(productService.getCities());

        // تنظیم CellFactory برای نمایش صحیح نام گزینه‌ها
        setupCellFactories();
    }

    public void setProduct(ProductResponse product) {
        this.originalProduct = product;

        titleField.setText(product.getTitle());
        priceField.setText(String.valueOf(product.getPrice()));
        descriptionField.setText(product.getDescription());
        conditionComboBox.setValue(product.getCondition());

        // انتخاب خودکار دسته بندی در کامبو باکس بر اساس شناسه
        categoryComboBox.getItems().stream()
                .filter(c -> Objects.equals(c.getId(), product.getCategoryId()))
                .findFirst()
                .ifPresent(categoryComboBox::setValue);

        // انتخاب خودکار شهر در کامبو باکس بر اساس شناسه
        cityComboBox.getItems().stream()
                .filter(c -> Objects.equals(c.getId(), product.getCityId()))
                .findFirst()
                .ifPresent(cityComboBox::setValue);
    }

    @FXML
    private void handleUpdate() {
        // ۱. بررسی پر بودن فیلدهای الزامی
        if (titleField.getText() == null || titleField.getText().trim().isEmpty() ||
                priceField.getText() == null || priceField.getText().trim().isEmpty() ||
                conditionComboBox.getValue() == null ||
                categoryComboBox.getValue() == null ||
                cityComboBox.getValue() == null) {

            showAlert(Alert.AlertType.ERROR, "خطا", "لطفاً تمامی فیلدهای الزامی را پر کنید.");
            return;
        }

        // ۲. اعتبارسنجی فرمت قیمت عددی
        Double enteredPrice;
        try {
            // حذف کاماها یا فواصل احتمالی که کاربر برای خوانایی وارد کرده است
            String cleanPrice = priceField.getText().trim().replace(",", "");
            enteredPrice = Double.valueOf(cleanPrice);
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "خطا در فرمت قیمت", "لطفاً قیمت معتبری به صورت عددی وارد کنید.");
            return;
        }

        // ۳. بررسی اعمال تغییرات نسبت به حالت اولیه
        if (!isFormChanged(enteredPrice)) {
            showAlert(Alert.AlertType.ERROR, "خطا", "تغییری در اطلاعات ایجاد نشده است.");
            return;
        }

        // ۴. ارسال درخواست بروزرسانی
        try {
            UpdateProductRequest request = new UpdateProductRequest();
            request.setTitle(titleField.getText().trim());
            request.setPrice(enteredPrice);
            request.setDescription(descriptionField.getText() != null ? descriptionField.getText().trim() : "");
            request.setCondition(conditionComboBox.getValue());
            request.setCategoryId(categoryComboBox.getValue().getId());
            request.setCityId(cityComboBox.getValue().getId());

            // فراخوانی سرویس بک‌اند
            ProductResponse response = productService.updateProduct(originalProduct.getId(), request);

            showAlert(Alert.AlertType.INFORMATION, "موفقیت", "آگهی با موفقیت ویرایش شد و در انتظار تأیید است.");
            handleBackToMyAds(); // بازگشت به لیست آگهی‌های من

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "خطا", "خطا در ثبت تغییرات: " + e.getMessage());
        }
    }

    private boolean isFormChanged(Double enteredPrice) {
        if (originalProduct == null) return false;

        // مقایسه فیلدهای متنی و عددی
        boolean textChanged = !Objects.equals(titleField.getText().trim(), originalProduct.getTitle()) ||
                !Objects.equals(enteredPrice, originalProduct.getPrice()) ||
                !Objects.equals(descriptionField.getText() != null ? descriptionField.getText().trim() : "",
                        originalProduct.getDescription() != null ? originalProduct.getDescription().trim() : "");

        // مقایسه کامبو باکس‌ها با مدیریت مقادیر نال
        ProductCondition currentCondition = conditionComboBox.getValue();
        CategoryOptionResponse currentCategory = categoryComboBox.getValue();
        CityOptionResponse currentCity = cityComboBox.getValue();

        boolean conditionChanged = currentCondition != originalProduct.getCondition();
        boolean categoryChanged = currentCategory == null || !Objects.equals(currentCategory.getId(), originalProduct.getCategoryId());
        boolean cityChanged = currentCity == null || !Objects.equals(currentCity.getId(), originalProduct.getCityId());

        return textChanged || conditionChanged || categoryChanged || cityChanged;
    }

    // متد کمکی قدیمی بدون نیاز به ورودی برای بررسی‌های ثانویه در صورت لزوم
    private boolean isFormChanged() {
        try {
            String cleanPrice = priceField.getText().trim().replace(",", "");
            Double enteredPrice = Double.valueOf(cleanPrice);
            return isFormChanged(enteredPrice);
        } catch (NumberFormatException e) {
            return true; // اگر فرمت عدد غلط باشد یعنی فرم قطعاً تغییر کرده/نابود شده است
        }
    }

    private void setupCellFactories() {
        // تنظیم نمایش برای دسته بندی (منوی باز شده)
        categoryComboBox.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(CategoryOptionResponse item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getName());
                }
            }
        });
        // تنظیم نمایش برای دسته بندی (بدنه کامبواباکس)
        categoryComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(CategoryOptionResponse item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getName());
                }
            }
        });

        // تنظیم نمایش برای شهر (منوی باز شده)
        cityComboBox.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(CityOptionResponse item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getName());
                }
            }
        });
        // تنظیم نمایش برای شهر (بدنه کامبواباکس)
        cityComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(CityOptionResponse item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getName());
                }
            }
        });
    }

    @FXML
    private void handleBackToMyAds() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/my-ads.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) titleField.getScene().getWindow();
            stage.setScene(new Scene(root, 1366, 700));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "خطا", "عدم توانایی در بارگذاری صفحه آگهی‌های من");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.setHeaderText(null); // ساده‌تر کردن رابط گرافیکی آلرت
        alert.showAndWait();
    }
}
