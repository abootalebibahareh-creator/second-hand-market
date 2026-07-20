package com.secondhand.backend.dto;

import com.secondhand.backend.enums.ProductCondition;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Getter;

@Getter
public class CreateProductRequest {

    @NotBlank(message = "Title is required")
    @Pattern(
            regexp = ".*\\p{L}.*",
            message = "Product title must contain at least one letter."
    )
    private String title;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be greater than 0")
    private Double price;

    @NotNull(message = "Condition is required")
    private ProductCondition condition;

    @NotNull(message = "Category id is required")
    private Long categoryId;

    @NotNull(message = "City id is required")
    private Long cityId;

    public CreateProductRequest() {
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setCondition(ProductCondition condition) {
        this.condition = condition;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public void setCityId(Long cityId) {
        this.cityId = cityId;
    }
}
