package com.secondhand.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

public class RejectProductRequest {

    @Getter
    @Setter
    @NotBlank
    private String reason;

    //constructor
    public RejectProductRequest(){

    }
}
