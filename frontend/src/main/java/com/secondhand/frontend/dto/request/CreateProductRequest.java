package com.secondhand.frontend.dto.request;

import com.secondhand.frontend.enums.ProductCondition;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreateProductRequest {
    private String title;
    private String description;
    private Double price;
    private ProductCondition condition;
    private Long categoryId;
    private Long cityId;
}

