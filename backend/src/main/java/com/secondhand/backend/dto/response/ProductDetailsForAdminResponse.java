package com.secondhand.backend.dto.response;

import com.secondhand.backend.enums.ProductCondition;
import com.secondhand.backend.enums.ProductStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ProductDetailsForAdminResponse {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private ProductStatus status;
    private ProductCondition condition;
    private String ownerUsername;
    private String categoryName;
    private String cityName;
    private List<String> imagePaths;

    //constructor
    public ProductDetailsForAdminResponse(){

    }
}
