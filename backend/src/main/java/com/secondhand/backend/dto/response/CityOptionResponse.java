package com.secondhand.backend.dto.response;

public class CityOptionResponse {
    private Long id;
    private String name;

    public CityOptionResponse() {
    }

    public CityOptionResponse(Long id, String name) {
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
