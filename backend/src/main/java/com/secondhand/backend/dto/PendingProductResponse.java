package com.secondhand.backend.dto;

import com.secondhand.backend.enums.ProductCondition;
import com.secondhand.backend.enums.ProductStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PendingProductResponse {

    private Long id;
    private String title;
    private Double price;
    private String ownerUsername;
    private String categoryName;
    private String cityName;
    private ProductCondition condition;

    //constructor
    public PendingProductResponse(){

    }
}
