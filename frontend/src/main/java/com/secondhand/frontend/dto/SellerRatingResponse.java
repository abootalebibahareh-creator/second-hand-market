package com.secondhand.frontend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SellerRatingResponse {

    private int status;
    private String message;
    private Integer score;

    //constructor
    public SellerRatingResponse(){

    }
}
