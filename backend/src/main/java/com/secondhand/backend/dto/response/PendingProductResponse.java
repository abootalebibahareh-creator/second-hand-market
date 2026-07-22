package com.secondhand.backend.dto.response;

import com.secondhand.backend.enums.ProductCondition;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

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

    private List<String> imageUrls;

    //constructor
    public PendingProductResponse(){

    }
}
