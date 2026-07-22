package com.secondhand.frontend.service;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.secondhand.frontend.dto.response.ChatListResponse;
import com.secondhand.frontend.dto.response.ConversationResponse;
import com.secondhand.frontend.dto.response.MessageResponse;
import com.secondhand.frontend.session.SessionManager;

import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ChatService {

    private static final String BASE_URL = "http://localhost:8080/chat";
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public List<ChatListResponse> getChatList() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/conversations"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        Type listType = new TypeToken<List<ChatListResponse>>() {}.getType();
        return gson.fromJson(response.body(), listType);
    }

    public ConversationResponse getConversation(Long conversationId) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/conversations" + conversationId+"/messages"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return gson.fromJson(response.body(), ConversationResponse.class);
    }

    public MessageResponse sendMessage(Long conversationId, String content) throws IOException, InterruptedException {
        SendMessageRequest requestBody = new SendMessageRequest(content);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL +"s" + conversationId + "/messages"))
                .header("Authorization", "Bearer " + SessionManager.getToken())
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(requestBody)))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return gson.fromJson(response.body(), MessageResponse.class);
    }

    private static class SendMessageRequest {
        private final String content;

        private SendMessageRequest(String content) {
            this.content = content;
        }
    }
}
