package com.secondhand.frontend.dto.response;


import java.time.LocalDateTime;
import java.util.List;

public class ConversationResponse {
    private Long id;
    private ProductResponse product;
    private ChatUserResponse currentUser;
    private ChatUserResponse otherUser;
    private List<MessageResponse> messages;
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public ProductResponse getProduct() {
        return product;
    }

    public ChatUserResponse getCurrentUser() {
        return currentUser;
    }

    public ChatUserResponse getOtherUser() {
        return otherUser;
    }

    public List<MessageResponse> getMessages() {
        return messages;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
