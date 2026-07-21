package com.secondhand.frontend.service;

import com.secondhand.frontend.dto.request.LoginRequest;
import com.secondhand.frontend.dto.response.LoginResponse;
import com.secondhand.frontend.dto.request.RegisterRequest;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.Gson;
import com.secondhand.frontend.dto.response.RegisterResponse;

public class AuthenticationService {

    private final static HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public RegisterResponse register(RegisterRequest registerRequest){

        String json = gson.toJson(registerRequest);

        HttpRequest httpRequest =HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/auth/register"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        RegisterResponse registerResponse = new RegisterResponse() ;

        try {
            HttpResponse<String> response = httpClient.send(httpRequest ,HttpResponse.BodyHandlers.ofString());
            System.out.println(response.statusCode());
            System.out.println(response.body());
            if(response.statusCode()==200 || response.statusCode() == 201){
                registerResponse.setMessage("Registration successful");
                registerResponse.setStatus(201);
                return registerResponse;
            }else {
                registerResponse = gson.fromJson(response.body() , RegisterResponse.class);
                return registerResponse;
            }
        } catch (IOException e) {
            e.printStackTrace();
            registerResponse.setMessage("Error in Connection");
            registerResponse.setStatus(403);
            return registerResponse;
        } catch (InterruptedException e) {
            e.printStackTrace();
            registerResponse.setMessage("Error in connection");
            registerResponse.setStatus(403);
            return registerResponse;
        }
    }

    public LoginResponse login(LoginRequest loginRequest)  {

        String json = gson.toJson(loginRequest);

        HttpRequest httpRequest = HttpRequest
                .newBuilder()
                .uri(URI.create("http://localhost:8080/auth/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        LoginResponse loginResponse = new LoginResponse();

        try {
            HttpResponse<String> response = httpClient.send(httpRequest ,HttpResponse.BodyHandlers.ofString());
            loginResponse = gson.fromJson(response.body() ,LoginResponse.class);
            if(response.statusCode() ==200 || response.statusCode() == 201){
                loginResponse.setMessage("Login successful");
                loginResponse.setStatus(response.statusCode());
                return loginResponse;
            }else{
                return loginResponse;
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            loginResponse.setMessage("Connection Error");
            loginResponse.setStatus(403);
            return loginResponse;
        }
    }
}
