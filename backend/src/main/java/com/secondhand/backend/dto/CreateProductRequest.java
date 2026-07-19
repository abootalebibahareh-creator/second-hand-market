package com.secondhand.backend.dto;

import com.secondhand.backend.enums.ProductCondition;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CreateProductRequest {

    @NotBlank(message = "Title is required")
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

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Double getPrice() {
        return price;
    }

    public ProductCondition getCondition() {
        return condition;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public Long getCityId() {
        return cityId;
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
