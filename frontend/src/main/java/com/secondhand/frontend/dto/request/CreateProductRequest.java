package com.secondhand.frontend.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreateProductRequest {
    private String title;
    private String description;
    private Double price;
    private String condition;
    private Long categoryId;
    private Long cityId;
}

