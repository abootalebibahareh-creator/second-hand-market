package com.secondhand.backend.dto.response;

import lombok.Getter;
import lombok.Setter;

public class SellerRatingResponse {

    @Getter
    @Setter
    private int status;

    @Getter
    @Setter
    private String message;

    @Getter
    @Setter
    private Integer score;

    //constructor
    public SellerRatingResponse(){

    }
}
