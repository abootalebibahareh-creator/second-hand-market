package com.secondhand.backend.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

public class SellerRatingRequest {

    @Setter
    @Getter
    @NotNull(message = "Score is required")
    @Min(value = 1, message = "Score must be at least 1")
    @Max(value = 5, message = "Score must not exceed 5")
    private Integer score;

    @Getter
    @Setter
    @Size(max = 500, message = "Comment must not exceed 500 characters")
    private String comment;

    @Getter
    @Setter
    @NotNull(message = "Product id is required")
    private Long productId;

    //constructor
    public SellerRatingRequest(){

    }

}
