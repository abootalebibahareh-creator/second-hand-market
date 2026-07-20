package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.CreateProductRequest;
import com.secondhand.backend.dto.response.ProductResponse;
import com.secondhand.backend.entity.Category;
import com.secondhand.backend.entity.City;
import com.secondhand.backend.entity.Product;
import com.secondhand.backend.enums.ProductStatus;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.exception.CategoryNotFoundException;
import com.secondhand.backend.exception.CityNotFoundException;
import com.secondhand.backend.exception.DuplicateProductException;
import com.secondhand.backend.exception.UserNotFoundException;
import com.secondhand.backend.repository.CategoryRepository;
import com.secondhand.backend.repository.CityRepository;
import com.secondhand.backend.repository.ProductRepository;
import com.secondhand.backend.repository.UserRepository;
import com.secondhand.backend.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final CityRepository cityRepository;

    public ProductServiceImpl(ProductRepository productRepository,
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
        User owner = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException(username));

        if (productRepository.existsByOwnerAndTitle(owner, request.getTitle())) {
            throw new DuplicateProductException();
        }

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException(request.getCategoryId()));

        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new CityNotFoundException(request.getCityId()));

        Product product = new Product();
        product.setTitle(request.getTitle());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setCondition(request.getCondition());
        product.setStatus(ProductStatus.PENDING);
        product.setOwner(owner);
        product.setCategory(category);
        product.setCity(city);

        Product savedProduct = productRepository.save(product);

        ProductResponse response = new ProductResponse();
        response.setId(savedProduct.getId());
        response.setTitle(savedProduct.getTitle());
        response.setDescription(savedProduct.getDescription());
        response.setPrice(savedProduct.getPrice());
        response.setStatus(savedProduct.getStatus());
        response.setCondition(savedProduct.getCondition());
        response.setOwnerId(savedProduct.getOwner().getId());
        response.setCategoryId(savedProduct.getCategory().getId());
        response.setCityId(savedProduct.getCity().getId());
        response.setOwnerUsername(owner.getUsername());
        response.setOwnerName(owner.getName());
        response.setCategoryName(category.getName());
        response.setCityName(city.getName());


        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByStatus(ProductStatus status) {
        List<Product> products = productRepository.findByStatus(status);
        return products.stream()
                .map(this::mapToResponse)
                .toList();
    }

    // مپر دقیق برای تبدیل Entity به Response
    private ProductResponse mapToResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setTitle(product.getTitle());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());

        if (product.getStatus() != null) {
            response.setStatus(product.getStatus());
        }

        if (product.getCondition() != null) {
            response.setCondition(product.getCondition());
        }

        if (product.getOwner() != null) {
            response.setOwnerId(product.getOwner().getId());
            response.setOwnerUsername(product.getOwner().getUsername());
            response.setOwnerName(product.getOwner().getName());
        }

        if (product.getCategory() != null) {
            response.setCategoryId(product.getCategory().getId());
            response.setCategoryName(product.getCategory().getName());
        }

        if (product.getCity() != null) {
            response.setCityId(product.getCity().getId());
            response.setCityName(product.getCity().getName());
        }

        return response;
    }


}
