package com.secondhand.frontend.service;

import com.google.gson.Gson;
import com.secondhand.frontend.dto.request.ChangePasswordRequest;
import com.secondhand.frontend.dto.request.EditProfileRequest;
import com.secondhand.frontend.dto.response.UserResponse;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class UserProfileService {

    private final static HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public UserResponse showProfile(){

        HttpRequest httpRequest =HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/users/profile"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .GET()
                .build();

        UserResponse userResponse = null;

        try {
            HttpResponse<String> response = httpClient.send(httpRequest , HttpResponse.BodyHandlers.ofString());
            userResponse = gson.fromJson(response.body() , UserResponse.class);

            if(response.statusCode() == 200 || response.statusCode() == 201){

                userResponse.setStatus(201);
                userResponse.setMessage("Success");
                return userResponse;

            }else{
                return userResponse;
            }
        }catch (IOException | InterruptedException ex){
            ex.printStackTrace();
            userResponse.setMessage("Error in Connection");
            userResponse.setStatus(403);
            return userResponse;

        }

    }

    public UserResponse editProfile(EditProfileRequest editProfileRequest){

        String json = gson.toJson(editProfileRequest);

        HttpRequest httpRequest =HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/users/profile"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        UserResponse userResponse = null;

        try {
            HttpResponse<String> response = httpClient.send(httpRequest , HttpResponse.BodyHandlers.ofString());

            System.out.println(response.statusCode());
            System.out.println(response.body());

            userResponse = gson.fromJson(response.body() , UserResponse.class);

            if(response.statusCode() == 200 || response.statusCode() == 201){
                userResponse.setStatus(201);
                userResponse.setMessage("Successfully");
                return userResponse;
            }else {
                return userResponse;
            }
        }catch (IOException | InterruptedException ex){
            ex.printStackTrace();
            userResponse.setStatus(403);
            userResponse.setMessage("Error in connection");
            return userResponse;
        }

    }

    public UserResponse editPassword(ChangePasswordRequest changePasswordRequest){

        String json = gson.toJson(changePasswordRequest);

        HttpRequest httpRequest =HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/users/password"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();

        UserResponse userResponse = null;

        try {
            HttpResponse<String> response = httpClient.send(httpRequest , HttpResponse.BodyHandlers.ofString());
            if(response.statusCode() == 200 || response.statusCode() == 201){
                userResponse = new UserResponse();
                userResponse.setMessage("Success");
                userResponse.setStatus(201);
                return userResponse;
            }else{
                userResponse = gson.fromJson(response.body() , UserResponse.class);
                return userResponse;
            }
        }catch (IOException | InterruptedException ex){
            ex.printStackTrace();
            userResponse = new UserResponse();
            userResponse.setMessage("Error in connection");
            userResponse.setStatus(403);
            return userResponse;
        }
    }
}
