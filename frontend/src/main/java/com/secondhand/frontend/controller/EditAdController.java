package com.secondhand.frontend.controller;

import com.secondhand.frontend.dto.request.UpdateProductRequest;
import com.secondhand.frontend.dto.response.*;
import com.secondhand.frontend.enums.ProductCondition;
import com.secondhand.frontend.service.OptionService;
import com.secondhand.frontend.service.ProductService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.util.Objects;

public class EditAdController {

    @FXML private TextField titleField;
    @FXML private TextField priceField;
    @FXML private TextArea descriptionField;
    @FXML private ComboBox<ProductCondition> conditionComboBox;
    @FXML private ComboBox<CategoryOptionResponse> categoryComboBox;
    @FXML private ComboBox<CityOptionResponse> cityComboBox;
    @FXML private ImageView productImageView;
    @FXML private Button deleteImageButton;
    @FXML private Button chooseImageButton;
    private File selectedImage;
    private String currentImageUrl;


    private final ProductService productService = new ProductService();
    private ProductResponse originalProduct;

    public void initialize() {

        deleteImageButton.setDisable(true);
        chooseImageButton.setDisable(false);
        // پر کردن کامبو باکس‌ها
        conditionComboBox.getItems().setAll(ProductCondition.values());
        categoryComboBox.getItems().addAll(OptionService.getCategories());
        cityComboBox.getItems().addAll(OptionService.getCities());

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

        // نمایش تصویر فعلی آگهی
        if (product.getImageUrls() != null && !product.getImageUrls().isEmpty()) {
            currentImageUrl = product.getImageUrls().get(0);
            String fullImageUrl = "http://localhost:8080" + currentImageUrl;
            Image image = new Image(fullImageUrl, true);
            productImageView.setImage(image);
            // عکس وجود دارد، پس:
            // حذف فعال
            // انتخاب عکس جدید غیرفعال
            deleteImageButton.setDisable(false);
            chooseImageButton.setDisable(true);
        } else {

            currentImageUrl = null;
            productImageView.setImage(null);
            // عکس وجود ندارد، پس:
            // حذف غیرفعال
            // انتخاب عکس جدید فعال
            deleteImageButton.setDisable(true);
            chooseImageButton.setDisable(false);
        }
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

            if (response.getHttpStatus() == 200) {
                if (selectedImage != null) {
                    boolean imageUploaded = productService.uploadImage(originalProduct.getId(), selectedImage);

                    if (!imageUploaded) {
                        showAlert(Alert.AlertType.WARNING, "هشدار", "اطلاعات آگهی ذخیره شد اما آپلود تصویر با مشکل مواجه شد.");
                        return;
                    }
                }

                showAlert(Alert.AlertType.INFORMATION, "موفقیت", "آگهی با موفقیت ویرایش شد.");

                handleBackToMyAds();
            }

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

        // تغییرات مربوط به تصویر
        boolean imageChanged = selectedImage != null || currentImageUrl == null;

        return textChanged || conditionChanged || categoryChanged || cityChanged || imageChanged;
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

    @FXML
    private void handleChooseImage() {
        if (currentImageUrl != null) {
            showAlert(Alert.AlertType.WARNING, "امکان انتخاب تصویر نیست", "ابتدا باید تصویر فعلی را حذف کنید.");
            return;
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("انتخاب تصویر آگهی");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));

        Stage stage = (Stage) productImageView.getScene().getWindow();

        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            selectedImage = selectedFile;
            Image image = new Image(selectedFile.toURI().toString());
            productImageView.setImage(image);
            deleteImageButton.setDisable(false);
            System.out.println("Selected image: " + selectedFile.getAbsolutePath());
        }
    }

    @FXML
    private void handleDeleteImage() {

        // حالت اول:
        // کاربر یک عکس جدید انتخاب کرده ولی هنوز آپلود نشده
        if (selectedImage != null) {
            selectedImage = null;
            productImageView.setImage(null);
            deleteImageButton.setDisable(true);
            chooseImageButton.setDisable(false);

            showAlert(Alert.AlertType.INFORMATION, "حذف تصویر", "تصویر انتخاب‌شده حذف شد.");

            return;
        }

        // حالت دوم:
        // عکس از قبل در بک‌اند وجود دارد
        if (currentImageUrl != null && originalProduct != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("حذف تصویر");
            confirmation.setHeaderText(null);
            confirmation.setContentText("آیا مطمئن هستید که می‌خواهید این تصویر را حذف کنید؟");
            ButtonType result = confirmation.showAndWait().orElse(ButtonType.CANCEL);

            if (result != ButtonType.OK) {
                return;
            }


            DeleteImageResponse response = productService.deleteImage(originalProduct.getId(), currentImageUrl);
            if (response.getStatus() == 200) {
                currentImageUrl = null;
                productImageView.setImage(null);
                deleteImageButton.setDisable(true);
                //حالا اجازه ی انتخاب عکس جدید داده میشه اگر وقت شد این بخش رو چند تصویره می کنیم
                chooseImageButton.setDisable(false);
                showAlert(Alert.AlertType.INFORMATION, "موفقیت", "تصویر با موفقیت حذف شد.");

            } else {
                showAlert(Alert.AlertType.ERROR, "خطا", response.getMessage());
            }
        }
    }
}
