package com.secondhand.backend.service.impl;


import com.secondhand.backend.dto.CreateProductRequest;
import com.secondhand.backend.dto.ProductResponse;
import com.secondhand.backend.entity.Category;
import com.secondhand.backend.entity.City;
import com.secondhand.backend.entity.Product;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.enums.ProductStatus;
import com.secondhand.backend.repository.CategoryRepository;
import com.secondhand.backend.repository.CityRepository;
import com.secondhand.backend.repository.ProductRepository;
import com.secondhand.backend.repository.UserRepository;
import com.secondhand.backend.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final CityRepository cityRepository;

    public ProductServiceImpl(
            ProductRepository productRepository,
            UserRepository userRepository,
            CategoryRepository categoryRepository,
            CityRepository cityRepository) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.categoryRepository = categoryRepository;
        this.cityRepository = cityRepository;
    }

    @Override
    @Transactional
    public ProductResponse createProduct(String username, CreateProductRequest request) {
        // ۱. پیدا کردن کاربر ایجادکننده
        User owner = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("کاربر با نام کاربری " + username + " یافت نشد."));

        // ۲. پیدا کردن دسته‌بندی
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("دسته‌بندی با شناسه وارد شده یافت نشد."));

        // ۳. پیدا کردن شهر
        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new IllegalArgumentException("شهر با شناسه وارد شده یافت نشد."));

        // ۴. ساخت و تنظیم ویژگی‌های محصول جدید
        Product product = new Product();
        product.setTitle(request.getTitle());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCondition(request.getCondition());
        product.setStatus(ProductStatus.PENDING);
        product.setOwner(owner);
        product.setCategory(category);
        product.setCity(city);

        // ۵. ذخیره‌سازی در پایگاه داده
        Product savedProduct = productRepository.save(product);

        // ۶. نگاشت به DTO
        ProductResponse response = new ProductResponse();
        response.setId(savedProduct.getId());
        response.setTitle(savedProduct.getTitle());
        response.setDescription(savedProduct.getDescription());
        response.setPrice(savedProduct.getPrice());
        response.setStatus(savedProduct.getStatus());
        response.setCondition(savedProduct.getCondition());
        response.setOwnerId(owner.getId());
        response.setCategoryId(category.getId());
        response.setCityId(city.getId());

        return response;
    }
}
