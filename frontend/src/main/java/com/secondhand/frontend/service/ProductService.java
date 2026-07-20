package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.secondhand.frontend.dto.request.CreateProductRequest;
import com.secondhand.frontend.dto.response.CategoryOptionResponse;
import com.secondhand.frontend.dto.response.CityOptionResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ProductService {

    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public ProductResponse createProduct(CreateProductRequest createProductRequest) {
        ProductResponse productResponse = new ProductResponse();

        try {
            String json = gson.toJson(createProductRequest);

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/products"))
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


    public List<CityOptionResponse> getCities() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/api/options/cities"))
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
                    .uri(URI.create("http://localhost:8080/api/options/categories"))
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

}
