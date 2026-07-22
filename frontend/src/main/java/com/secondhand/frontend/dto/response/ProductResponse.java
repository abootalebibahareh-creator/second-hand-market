package com.secondhand.frontend.dto.response;

import com.secondhand.frontend.enums.ProductCondition;
import com.secondhand.frontend.enums.ProductStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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

    // فقط برای UI داخلی frontend
    private Integer httpStatus;
    private String message;

    // آدرس تصاویر محصول
    private List<String> imageUrls;
}
