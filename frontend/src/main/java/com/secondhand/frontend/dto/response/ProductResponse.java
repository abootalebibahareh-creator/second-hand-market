package com.secondhand.frontend.dto.response;

import com.secondhand.frontend.enums.ProductCondition;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {
    private Long id;
    private String title;
    private String description;
    private Double price;
    private String status;
    private ProductCondition condition;
    private Long ownerId;
    private String ownerUsername;
    private String ownerName;
    private Long categoryId;
    private String categoryName;
    private Long cityId;
    private String cityName;

    // فقط برای UI داخلی frontend
    private Integer httpStatus;
    private String message;
}
