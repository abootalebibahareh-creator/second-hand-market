package com.secondhand.frontend.controller;




import com.secondhand.frontend.dto.request.CreateProductRequest;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.service.ProductService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class ProductController {
    @FXML private TextField titleField;
    @FXML private TextArea descriptionField;
    @FXML private TextField priceField;
    @FXML private ComboBox<String> conditionComboBox;
    @FXML private ComboBox<String> categoryComboBox; // فعلا برای سادگی String، بعدا باید داینامیک شه
    @FXML private ComboBox<String> cityComboBox;

    private final ProductService productService = new ProductService();

    @FXML
    public void initialize() {
        // پر کردن مقادیر وضعیت کالا مطابق با Enum بک‌اِند
        conditionComboBox.getItems().addAll("NEW", "LIKE_NEW", "GOOD", "ACCEPTABLE");

        // نکته: برای category و city، فعلا به صورت تستی چندتا آیتم می‌ذاریم
        // در ورژن نهایی باید از Service بگیریم
        categoryComboBox.getItems().addAll("Digital", "Home", "Fashion");
        cityComboBox.getItems().addAll("Tehran", "Isfahan", "Shiraz");
    }

    @FXML
    private void handleCreateAd() {
        // ۱. جمع‌آوری داده‌ها از فرم
        String title = titleField.getText().trim();
        String description = descriptionField.getText();
        String priceText = priceField.getText();
        String condition = conditionComboBox.getValue();


        if (!title.matches(".*\\p{L}.*")) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid title",
                    "The title must contain at least one letter."
            );
            return;
        }

        // تذکر: اینجا باید آیدی‌ها رو بر اساس انتخاب کاربر پیدا کنی
        // فعلا برای تست آیدی ۱ رو می‌فرستیم
        Long categoryId = 1L;
        Long cityId = 1L;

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

            // ۴. ارسال به سرویس
            ProductResponse response = productService.createProduct(request);

            // ۵. مدیریت پاسخ
            if (response.getHttpStatus() == 201) {
                showAlert(Alert.AlertType.INFORMATION, "موفقیت", "آگهی شما با موفقیت ثبت شد و در انتظار تایید است.");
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
    }
}
