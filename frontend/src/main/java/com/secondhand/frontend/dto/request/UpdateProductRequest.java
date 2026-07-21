package com.secondhand.frontend.dto.request;

import com.secondhand.frontend.enums.ProductCondition;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateProductRequest {
    private String title;
    private String description;
    private Double price;
    private ProductCondition condition;
    private Long categoryId;
    private Long cityId;

}