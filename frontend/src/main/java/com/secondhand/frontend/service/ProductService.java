package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.secondhand.frontend.dto.request.CreateProductRequest;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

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

            if (response.statusCode() == 201) {
                productResponse.setMessage("Product created successfully");
            } else {
                productResponse.setMessage("Failed to create product");
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            productResponse.setHttpStatus(403);
            productResponse.setMessage("Connection Error");
        }

        return productResponse;
    }
}
