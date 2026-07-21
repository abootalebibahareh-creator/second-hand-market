package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.secondhand.frontend.dto.SellerRatingRequest;
import com.secondhand.frontend.dto.SellerRatingResponse;
import com.secondhand.frontend.dto.SellerRatingSummaryResponse;
import com.secondhand.frontend.dto.UserResponse;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SellerRatingService {

    private final static HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();


    public SellerRatingResponse addRating(SellerRatingRequest request){

        String json = gson.toJson(request);

        HttpRequest httpRequest =HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/rating"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        SellerRatingResponse sellerRatingResponse = null;
        try {
            HttpResponse<String> response = httpClient.send(httpRequest , HttpResponse.BodyHandlers.ofString());

            if(response.statusCode() == 200 || response.statusCode() == 201){
                sellerRatingResponse = new SellerRatingResponse();
                sellerRatingResponse.setMessage("Success");
                sellerRatingResponse.setStatus(200);
                return sellerRatingResponse;
            }else {
                sellerRatingResponse = gson.fromJson(response.body() , SellerRatingResponse.class);
                return sellerRatingResponse;
            }
        } catch (IOException | InterruptedException e) {
            sellerRatingResponse = new SellerRatingResponse();
            sellerRatingResponse.setMessage("Error in connection");
            sellerRatingResponse.setStatus(403);
            return sellerRatingResponse;
        }


    }

    public SellerRatingSummaryResponse getSellerRatingSummary(Long sellerId){

        HttpRequest httpRequest = HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/rating/seller/" + sellerId))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .GET()
                .build();

        SellerRatingSummaryResponse sellerRatingSummaryResponse = null;

        try {

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if(response.statusCode() == 200){
                sellerRatingSummaryResponse = gson.fromJson(response.body(), SellerRatingSummaryResponse.class);
                sellerRatingSummaryResponse.setStatus(200);
                return sellerRatingSummaryResponse;

            }else {

                sellerRatingSummaryResponse = gson.fromJson(response.body(), SellerRatingSummaryResponse.class);
                sellerRatingSummaryResponse.setStatus(response.statusCode());
                return sellerRatingSummaryResponse;
            }

        } catch (IOException | InterruptedException e) {

            sellerRatingSummaryResponse = new SellerRatingSummaryResponse();
            sellerRatingSummaryResponse.setMessage("Error in connection");
            sellerRatingSummaryResponse.setStatus(403);

            return sellerRatingSummaryResponse;
        }
    }
}
