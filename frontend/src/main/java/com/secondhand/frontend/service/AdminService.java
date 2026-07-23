package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.secondhand.frontend.dto.request.RejectProductRequest;
import com.secondhand.frontend.dto.response.*;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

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

    public List<PendingProductResponse> getAllPendingProduct(){

        HttpRequest httpRequest =HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/admin/products/pending"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest ,HttpResponse.BodyHandlers.ofString());
            Type listType = new TypeToken<List<PendingProductResponse>>() {}.getType();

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

    public ProductDetailsForAdminResponse getProductDetails(Long id) {

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/admin/products/" + id))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .GET()
                .build();

        try {

            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            return gson.fromJson(response.body(), ProductDetailsForAdminResponse.class);

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public ActiveOrRejectedProductResponse activeProduct(Long id){

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/admin/products/" + id + "/active"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .PUT(HttpRequest.BodyPublishers.noBody())
                .build();

        ActiveOrRejectedProductResponse activeOrRejectedProductResponse = new ActiveOrRejectedProductResponse();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest , HttpResponse.BodyHandlers.ofString());
            activeOrRejectedProductResponse = gson.fromJson(response.body() , ActiveOrRejectedProductResponse.class);

            if(response.statusCode() == 200 || response.statusCode() == 201){
                activeOrRejectedProductResponse.setMessage("Successfully");
                activeOrRejectedProductResponse.setStatus(200);
                return activeOrRejectedProductResponse;
            }else {
                return activeOrRejectedProductResponse;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            activeOrRejectedProductResponse.setMessage("Error in connection");
            activeOrRejectedProductResponse.setStatus(403);
            return null;
        }
    }

    public ActiveOrRejectedProductResponse rejectProduct(Long id ,String reason){

        RejectProductRequest request = new RejectProductRequest();
        request.setReason(reason);

        String json = gson.toJson(request);

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/admin/products/" + id + "/reject"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        ActiveOrRejectedProductResponse activeOrRejectedProductResponse = new ActiveOrRejectedProductResponse();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest , HttpResponse.BodyHandlers.ofString());
            activeOrRejectedProductResponse = gson.fromJson(response.body(), ActiveOrRejectedProductResponse.class);

            if(response.statusCode() == 200 || response.statusCode() == 201){
                activeOrRejectedProductResponse.setMessage("Successfully");
                activeOrRejectedProductResponse.setStatus(200);
                return activeOrRejectedProductResponse;
            }else {
                return activeOrRejectedProductResponse;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            activeOrRejectedProductResponse.setMessage("Error in connection");
            activeOrRejectedProductResponse.setStatus(403);
            return null;
        }
    }

    public List<CategoryOptionResponse> getAllCategory(){
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/admin/categories"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .GET()
                .build();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest ,HttpResponse.BodyHandlers.ofString());
            Type listType = new TypeToken<List<CategoryOptionResponse>>() {}.getType();

            return gson.fromJson(response.body(),listType);
        } catch (IOException  | InterruptedException e) {
            e.printStackTrace();
            return List.of(); // لیست خالی برگردان
        }
    }

    public CategoryOptionResponse addCategory(String name){
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/admin/categories"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(Map.of("name", name))))
                .build();

        CategoryOptionResponse categoryOptionResponse =null;
        try {
            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            categoryOptionResponse = gson.fromJson(response.body(), CategoryOptionResponse.class);

            if(response.statusCode() == 200 || response.statusCode() ==201){
                categoryOptionResponse.setStatus(200);
                categoryOptionResponse.setMessage("Added Successfully");
                return categoryOptionResponse;
            }else {
                return categoryOptionResponse;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            categoryOptionResponse.setStatus(403);
            categoryOptionResponse.setMessage("Error in connection");

            return categoryOptionResponse;
        }


    }

    public ReportResponse reportForAdmin(){

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/admin/report"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .GET()
                .build();

        ReportResponse reportResponse = null;

        try {
            HttpResponse<String> response = httpClient.send(httpRequest ,HttpResponse.BodyHandlers.ofString());
            reportResponse = gson.fromJson(response.body(), ReportResponse.class);

            if(response.statusCode() == 200 || response.statusCode() ==201){
                reportResponse.setMessage("Success");
                reportResponse.setStatus(200);
                return reportResponse;
            }else {
                return reportResponse;
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            reportResponse = new ReportResponse();
            reportResponse.setMessage("Error in connection");
            reportResponse.setStatus(403);
            return reportResponse;

        }
    }
}
