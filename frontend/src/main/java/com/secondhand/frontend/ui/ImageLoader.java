package com.secondhand.frontend.ui;

import javafx.scene.image.Image;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class ImageLoader {

    private static final String BASE_URL = "http://localhost:8080";

    public static Image loadImage(String imageUrl, double width, double height) {

        try {
            String fullUrl = BASE_URL + imageUrl;

            HttpURLConnection connection = (HttpURLConnection) new URL(fullUrl).openConnection();

            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) {
                return null;
            }

            try (var inputStream = connection.getInputStream()) {
                byte[] imageBytes = inputStream.readAllBytes();
                Image image = new Image(new ByteArrayInputStream(imageBytes), width, height, true, true);
                return image.isError() ? null : image;
            }

        } catch (IOException e) {
            return null;
        }
    }
}

