package com.secondhand.frontend.controller.list;


import com.secondhand.frontend.controller.AdvertisementCardController;
import com.secondhand.frontend.controller.EditAdController;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.enums.ProductStatus;
import com.secondhand.frontend.ui.MyAdsProductCell;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;

public class MyAdsController extends ShowListController {
    public MyAdsController (){
        super();
    }

    @FXML
    public void initialize() {
        // اتصال کلاس سلول سفارشی به ListView
        productsView.setCellFactory(listView -> new MyAdsProductCell(
                this::handleEditAd,
                this::handleDeleteAd,
                this::handleSoldAd));

        // ۲. گوش‌به‌زنگ شدن برای کلیک روی آیتم‌های لیست
        productsView.setOnMouseClicked(event -> {

            // چک می‌کنیم که اولاً روی یک آیتم معتبر کلیک شده باشد (نه فضای خالی لیست)
            ProductResponse selectedProduct = productsView.getSelectionModel().getSelectedItem();

            if (selectedProduct != null) {
                // برای تجربه کاربری بهتر، می‌توانیم تعیین کنیم با "دابل کلیک" وارد صفحه آگهی شود
                if (event.getClickCount() == 2) {
                    openProductDetails(selectedProduct);
                }
            }
        });

        // دریافت آگهی‌ها از سرور و نمایش
        loadActiveProducts();
    }

    protected void loadActiveProducts(){
        List<ProductResponse> products = productService.getMyAds();
        productsView.setItems(FXCollections.observableArrayList(products));
    }

    protected void openProductDetails(ProductResponse product) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/ad.fxml"));
            Parent root = loader.load();

            // دریافت کنترلر جدید با اسم اصلاح‌شده
            AdvertisementCardController adController = loader.getController();
            adController.setProduct(product);

            // نمایش صفحه جدید با سایز هماهنگ شده (1366 در 700)
            Stage stage = (Stage) productsView.getScene().getWindow();
            stage.setScene(new Scene(root, 1366, 700));
            stage.show();

        } catch (IOException e) {
            System.err.println("خطا در باز کردن صفحه جزئیات آگهی!");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBack(ActionEvent event) {
        navigate(event, "/com/secondhand/frontend/fxml/user-info.fxml");
    }


    private void handleEditAd(ProductResponse product) {
        try {
            // ۱. آدرس‌دهی دقیق و کامل از ریشه‌ی resources به پوشه fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/edit-ad.fxml"));
            Parent root = loader.load();

            // ۲. گرفتن کنترلر جدید (EditAdController) و انتقال اطلاعات محصول به آن
            EditAdController controller = loader.getController();
            controller.setProduct(product);

            // ۳. تغییر صحنه
            Stage stage = (Stage) productsView.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            // چاپ دقیق استک‌تریس برای دیباگ راحت‌تر در کنسول
            System.err.println("خطا در باز کردن صفحه ویرایش: " + e.getMessage());
        }
    }




    private void handleDeleteAd(ProductResponse product) {
        boolean success = productService.deleteProduct(product.getId());
        if (success) {
            productsView.getItems().remove(product); // حذف فوری از لیست گرافیکی
        } else {
            // هندل کردن نمایش پیغام خطا به کاربر (مثلا با یک Alert)
            System.err.println("خطا در حذف آگهی در سمت سرور رخ داده است.");
        }
    }
    private void handleSoldAd(ProductResponse product) {
        boolean success = productService.soldProduct(product.getId());
        if (success) {
            productsView.getItems().remove(product); // حذف فوری از لیست گرافیکی
        } else {
            // هندل کردن نمایش پیغام خطا به کاربر (مثلا با یک Alert)
            System.err.println("خطا در ثبت آگهی به عنوان فروخته شده، در سمت سرور رخ داده است.");
        }
    }

}
