package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.secondhand.frontend.dto.response.CategoryOptionResponse;
import com.secondhand.frontend.dto.response.CityOptionResponse;
import com.secondhand.frontend.enums.ProductCondition;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class OptionService {

    private static final HttpClient httpClient = HttpClient.newHttpClient();
    private static final String BASE_URL = "http://localhost:8080";
    private static final Gson gson = new Gson();

    public static List<CategoryOptionResponse> getCategories() {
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
    public static List<CityOptionResponse> getCities() {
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
}
