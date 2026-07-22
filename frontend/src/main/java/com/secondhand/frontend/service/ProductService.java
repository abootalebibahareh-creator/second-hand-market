package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.secondhand.frontend.dto.request.CreateProductRequest;
import com.secondhand.frontend.dto.request.UpdateProductRequest;
import com.secondhand.frontend.dto.response.CategoryOptionResponse;
import com.secondhand.frontend.dto.response.CityOptionResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.enums.ProductStatus;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ProductService {

    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final String BASE_URL = "http://localhost:8080";

    private final Gson gson = new Gson();

    public ProductResponse createProduct(CreateProductRequest createProductRequest) {
        ProductResponse productResponse = new ProductResponse();

        try {
            String json = gson.toJson(createProductRequest);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            productResponse = gson.fromJson(response.body(), ProductResponse.class);

            if (productResponse == null) {
                productResponse = new ProductResponse();
            }
            productResponse.setHttpStatus(response.statusCode());

            if (response.statusCode() == 201 && (productResponse.getMessage() == null || productResponse.getMessage().isBlank())) {
                productResponse.setMessage("Product created successfully");
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            productResponse.setHttpStatus(403);
            productResponse.setMessage("Connection Error");
        }

        return productResponse;
    }

    // متد جدید جهت دریافت لیست آگهی‌های اختصاصی کاربر لاگین شده
    public List<ProductResponse> getMyAds() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products/my-ads"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<ProductResponse>>() {}.getType();
                return gson.fromJson(response.body(), listType);
            } else {
                System.out.println("Failed to fetch my ads: " + response.statusCode() + " - " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }

    public List<CityOptionResponse> getCities() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/options/cities"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return gson.fromJson(
                        response.body(),
                        new com.google.gson.reflect.TypeToken<List<CityOptionResponse>>() {}.getType()
                );
            } else {
                System.out.println("Failed to fetch cities: " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }

    public List<CategoryOptionResponse> getCategories() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/options/categories"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return gson.fromJson(
                        response.body(),
                        new com.google.gson.reflect.TypeToken<List<CategoryOptionResponse>>() {}.getType()
                );
            } else {
                System.out.println("Failed to fetch categories: " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }

    public List<ProductResponse> getProductsByStatus(ProductStatus status) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products?status=" + status.name()))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<ProductResponse>>() {}.getType();
                return gson.fromJson(response.body(), listType);
            } else {
                System.out.println("Failed to fetch products: " + response.statusCode() + " - " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }

    public List<ProductResponse> getProductsByTitleOrDescription(String text) {
        try {
            String encodedText = URLEncoder.encode(text, StandardCharsets.UTF_8);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/products/search?text=" + encodedText))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Type listType = new TypeToken<List<ProductResponse>>() {
                }.getType();
                return gson.fromJson(response.body(), listType);
            } else {
                System.out.println("Failed to fetch products: " + response.statusCode() + " - " + response.body());
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }

    public boolean deleteProduct(Long productId) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/products/" + productId + "/delete"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.noBody()) // ارسال درخواست بدون بادی به متد PUT
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // بازگرداندن وضعیت موفقیت (کد وضعیت ۲۰۰)
            return response.statusCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean soldProduct(Long productId) {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/products/" + productId + "/sold"))
                    .header("Authorization", "Bearer " + SessionManager.getToken())
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.noBody()) // ارسال درخواست بدون بادی به متد PUT
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            // بازگرداندن وضعیت موفقیت (کد وضعیت ۲۰۰)
            return response.statusCode() == 200;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ProductResponse updateProduct(Long productId, UpdateProductRequest request) {
        ProductResponse productResponse = new ProductResponse();

        try {
            String json = gson.toJson(request);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/api/products/" + productId))
                    .header("Authorization", "Bearer " + SessionManager.getToken()) // استفاده درست و استاتیک از SessionManager
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(json))
                    .build();

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            productResponse = gson.fromJson(response.body(), ProductResponse.class);

            if (productResponse == null) {
                productResponse = new ProductResponse();
            }
            productResponse.setHttpStatus(response.statusCode());

            if (response.statusCode() == 200 && (productResponse.getMessage() == null || productResponse.getMessage().isBlank())) {
                productResponse.setMessage("Product updated successfully");
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            productResponse.setHttpStatus(403); // یا هر کد خطای اتصالی که مد نظرت است
            productResponse.setMessage("Connection Error");
        }

        return productResponse;
    }



}
