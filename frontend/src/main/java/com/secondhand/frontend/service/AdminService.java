package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.secondhand.frontend.dto.AdminUserResponse;
import com.secondhand.frontend.dto.BlockOrUnBlockResponse;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class AdminService {

    private final static HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public List<AdminUserResponse> getAllUser(){

        HttpRequest httpRequest =HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/admin/users"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest ,HttpResponse.BodyHandlers.ofString());
            Type listType = new TypeToken<List<AdminUserResponse>>() {}.getType();

            return gson.fromJson(response.body(),listType);
        } catch (IOException  | InterruptedException e) {
            e.printStackTrace();
            return List.of(); // لیست خالی برگردان
        }
    }

    public BlockOrUnBlockResponse blocking(Long id){

        HttpRequest httpRequest = HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/admin/users/" + id + "/block"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .PUT(HttpRequest.BodyPublishers.noBody())
                .build();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest , HttpResponse.BodyHandlers.ofString());
            BlockOrUnBlockResponse blockOrUnBlockResponse = new BlockOrUnBlockResponse();
            blockOrUnBlockResponse = gson.fromJson(response.body() , BlockOrUnBlockResponse.class);

            return blockOrUnBlockResponse;
        }catch (IOException  | InterruptedException e){
            e.printStackTrace();
            return null;
        }

    }

    public BlockOrUnBlockResponse unBlocking(Long id){

        HttpRequest httpRequest = HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/admin/users/" + id + "/unblock"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .PUT(HttpRequest.BodyPublishers.noBody())
                .build();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest , HttpResponse.BodyHandlers.ofString());
            BlockOrUnBlockResponse blockOrUnBlockResponse = new BlockOrUnBlockResponse();
            blockOrUnBlockResponse = gson.fromJson(response.body() , BlockOrUnBlockResponse.class);

            return blockOrUnBlockResponse;
        }catch (IOException  | InterruptedException e){
            e.printStackTrace();
            return null;
        }

    }
}
