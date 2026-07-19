package com.secondhand.backend.dto.response;

public class CategoryOptionResponse {
    private Long id;
    private String name;

    public CategoryOptionResponse() {
    }

    public CategoryOptionResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
