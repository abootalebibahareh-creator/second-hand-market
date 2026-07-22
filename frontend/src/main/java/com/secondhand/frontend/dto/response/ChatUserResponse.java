package com.secondhand.frontend.dto.response;

public class ChatUserResponse {
    private Long id;
    private String username;
    private String name;

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getName() {
        return name;
    }

    public String getDisplayName() {
        return (name != null && !name.isBlank()) ? name : username;
    }
}
