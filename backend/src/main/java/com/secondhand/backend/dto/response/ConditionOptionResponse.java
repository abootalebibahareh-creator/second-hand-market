package com.secondhand.backend.dto.response;

public class ConditionOptionResponse {
    private String value;
    private String label;

    public ConditionOptionResponse() {
    }

    public ConditionOptionResponse(String value, String label) {
        this.value = value;
        this.label = label;
    }

    public String getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }
}
