package com.secondhand.frontend.dto.response;


import java.time.LocalDateTime;

public class MessageResponse {
    private Long id;
    private ChatUserResponse sender;
    private String content;
    private LocalDateTime sentAt;

    public Long getId() {
        return id;
    }

    public ChatUserResponse getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }
}

