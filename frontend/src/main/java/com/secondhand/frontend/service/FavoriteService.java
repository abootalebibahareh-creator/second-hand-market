package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.secondhand.frontend.dto.AddOrRemoveFavoriteResponse;
import com.secondhand.frontend.dto.response.ProductResponse;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.reflect.TypeToken;

public class FavoriteService {

    private final static HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public AddOrRemoveFavoriteResponse addOrRemoveFavorite(Long productId) {

        HttpRequest httpRequest = HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/users/favorites/" + productId))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();

        try {

            HttpResponse<String> response = httpClient.send(httpRequest,HttpResponse.BodyHandlers.ofString());

            AddOrRemoveFavoriteResponse favoriteResponse = gson.fromJson(response.body(), AddOrRemoveFavoriteResponse.class);

            return favoriteResponse;

        } catch (IOException | InterruptedException ex) {

            ex.printStackTrace();

            AddOrRemoveFavoriteResponse response =
                    new AddOrRemoveFavoriteResponse();

            response.setMessage("Error in connection");
            response.setStatus(403);

            return response;
        }
    }

    public List<ProductResponse> getMyFavorites() {

        HttpRequest httpRequest = HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/users/favorites"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .GET()
                .build();

        try {

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {

                ProductResponse[] products = gson.fromJson(response.body(), ProductResponse[].class);

                return List.of(products);
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }

        return List.of();
    }
}
