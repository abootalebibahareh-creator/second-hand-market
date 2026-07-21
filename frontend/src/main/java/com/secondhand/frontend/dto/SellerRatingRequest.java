package com.secondhand.frontend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SellerRatingRequest {

    private Integer score;
    private String comment;
    private Long productId;

    //constructor
    public SellerRatingRequest(){

    }
}
