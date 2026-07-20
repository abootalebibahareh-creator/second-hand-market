package com.secondhand.frontend.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeController {

    public void handleUserInfo (ActionEvent event){

        Parent root = null;
        try {
            root = FXMLLoader.load(getClass().getResource("/com/secondhand/frontend/fxml/user-info.fxml"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();

    }
    @FXML
    public void handleCreateAd(ActionEvent event) {
        try {
            // 1. بارگذاری فایل FXML صفحه ثبت آگهی
            // دقت کن که مسیر رو دقیقاً مثل ساختار پروژه (com/secondhand/frontend/fxml/...) بنویسی
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/secondhand/frontend/fxml/create-ad.fxml"));
            Parent root = loader.load();

            // 2. پیدا کردن پنجره (Stage) فعلی
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // 3. قرار دادن صفحه جدید در پنجره و نمایش آن
            Scene scene = new Scene(root, 1600, 900); // ابعاد رو مطابق HelloApplication گذاشتم
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            System.err.println("بهار جان، فایل create-ad.fxml پیدا نشد یا مشکلی در لود کردنش هست!");
            e.printStackTrace();
        }
    }
}
