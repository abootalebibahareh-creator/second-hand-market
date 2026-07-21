package com.secondhand.frontend.dto.response;

import com.secondhand.frontend.enums.ProductCondition;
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
    public PendingProductResponse() {

    }
}
