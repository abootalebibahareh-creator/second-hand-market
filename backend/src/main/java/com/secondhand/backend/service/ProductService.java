package com.secondhand.backend.service;


import com.secondhand.backend.dto.request.CreateProductRequest;
import com.secondhand.backend.dto.request.UpdateProductRequest;
import com.secondhand.backend.dto.response.DeleteImageResponse;
import com.secondhand.backend.dto.response.ProductResponse;
import com.secondhand.backend.enums.ProductCondition;
import com.secondhand.backend.enums.ProductStatus;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface ProductService {
    /**
     * ثبت محصول جدید در سیستم.
     *
     * @param username نام کاربری فرد ایجادکننده (استخراج شده از Security Context)
     * @param request اطلاعات ورودی محصول ارسالی از کلاینت
     * @return اطلاعات محصول ثبت شده به همراه شناسه‌های مربوطه
     */
    ProductResponse createProduct(String username, CreateProductRequest request);

    List<ProductResponse> getProductsByStatus(ProductStatus status);
    List<ProductResponse> getProductsByCondition(ProductCondition condition);
    List<ProductResponse> getProductsByTitleOrDescription(String text);
    List<ProductResponse> getProductsByCategory(Long id);
    List<ProductResponse> getProductsByCity(Long id);


    List<ProductResponse> getMyAds(String username);

    void deleteProduct(Long productId, String username);
    void soldProduct(Long productId, String username);
    ProductResponse updateProduct(Long productId, String username, UpdateProductRequest request);
    ProductResponse getProductForEdit(Long productId, String username);
    List<String> uploadImages(Long productId, String username, List<MultipartFile> files) throws IOException;
    DeleteImageResponse deleteImage(Long productId, String username, String imageUrl);

}
