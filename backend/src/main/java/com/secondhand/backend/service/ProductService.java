package com.secondhand.backend.service;


import com.secondhand.backend.dto.CreateProductRequest;
import com.secondhand.backend.dto.response.ProductResponse;

public interface ProductService {
    /**
     * ثبت محصول جدید در سیستم.
     *
     * @param username نام کاربری فرد ایجادکننده (استخراج شده از Security Context)
     * @param request اطلاعات ورودی محصول ارسالی از کلاینت
     * @return اطلاعات محصول ثبت شده به همراه شناسه‌های مربوطه
     */
    ProductResponse createProduct(String username, CreateProductRequest request);
}
