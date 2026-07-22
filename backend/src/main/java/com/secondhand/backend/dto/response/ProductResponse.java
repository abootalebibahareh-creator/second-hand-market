package com.secondhand.backend.dto.response;

import com.secondhand.backend.enums.ProductCondition;
import com.secondhand.backend.enums.ProductStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ProductResponse {

    private Long id;
    private String title;
    private String description;
    private Double price;
    private ProductStatus status;
    private ProductCondition condition;

    private Long ownerId;
    private String ownerUsername;
    private String ownerName;

    private Long categoryId;
    private String categoryName;

    private Long cityId;
    private String cityName;

    private List<String> imageUrls;
}
