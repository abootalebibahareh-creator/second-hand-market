package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.response.PendingProductResponse;
import com.secondhand.backend.dto.response.ProductDetailsForAdminResponse;
import com.secondhand.backend.dto.request.RejectProductRequest;
import com.secondhand.backend.dto.response.ActiveOrRejectedProductResponse;
import com.secondhand.backend.entity.Image;
import com.secondhand.backend.entity.Product;
import com.secondhand.backend.enums.ProductStatus;
import com.secondhand.backend.exception.ProductIsNotPendingException;
import com.secondhand.backend.exception.ProductNotFoundException;
import com.secondhand.backend.repository.AdminProductRepository;
import com.secondhand.backend.service.ProductForAdminService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductForAdminServiceImpl implements ProductForAdminService {

    private final AdminProductRepository adminProductRepository;

    //constructor
    public ProductForAdminServiceImpl(AdminProductRepository adminProductRepository){
        this.adminProductRepository = adminProductRepository;
    }

    @Override
    public ActiveOrRejectedProductResponse activeProduct(Long id) {

        Optional<Product> optionalProduct = adminProductRepository.findById(id);

        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product not found");
        }

        Product product = optionalProduct.get();

        if(product.getStatus() != ProductStatus.PENDING){
            throw new ProductIsNotPendingException("Product is not pending");
        }

        product.setStatus(ProductStatus.ACTIVE);
        adminProductRepository.save(product);

        ActiveOrRejectedProductResponse activeOrRejectedProductResponse = new ActiveOrRejectedProductResponse();
        activeOrRejectedProductResponse.setMessage("Ad activation was successful");
        activeOrRejectedProductResponse.setStatus(200);

        return activeOrRejectedProductResponse;

    }

    @Override
    public ActiveOrRejectedProductResponse rejectProduct(Long id , RejectProductRequest request) {

        Optional<Product> optionalProduct = adminProductRepository.findById(id);

        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product not found");
        }

        Product product = optionalProduct.get();

        if(product.getStatus() != ProductStatus.PENDING){
            throw new ProductIsNotPendingException("Product is not pending");
        }

        product.setStatus(ProductStatus.REJECTED);
        product.setRejectRequest(request.getReason());
        adminProductRepository.save(product);

        ActiveOrRejectedProductResponse activeOrRejectedProductResponse = new ActiveOrRejectedProductResponse();
        activeOrRejectedProductResponse.setMessage("Ad rejection was successful");
        activeOrRejectedProductResponse.setStatus(200);

        return activeOrRejectedProductResponse;
    }

    @Override
    public List<PendingProductResponse> getPendingProducts() {

        List<Product> pendingProduct = adminProductRepository.findByStatus(ProductStatus.PENDING);

        List<PendingProductResponse> pendingProductResponses = new ArrayList<>();

        for(Product product : pendingProduct){

            PendingProductResponse response = new PendingProductResponse();

            response.setId(product.getId());
            response.setTitle(product.getTitle());
            response.setPrice(product.getPrice());
            response.setOwnerUsername(product.getOwner().getUsername());
            response.setCategoryName(product.getCategory().getName());
            response.setCityName(product.getCity().getName());
            response.setCondition(product.getCondition());

            List<String> imageUrls = new ArrayList<>();
            if (product.getImages() != null) {
                for (Image image : product.getImages()) {
                    String imageUrl = "/uploads/products/" + image.getFileName();
                    imageUrls.add(imageUrl);
                }
            }
            response.setImageUrls(imageUrls);


            pendingProductResponses.add(response);
        }

        return pendingProductResponses;
    }

    @Override
    public ProductDetailsForAdminResponse getProductDetails(Long id) {

        Optional<Product> optionalProduct = adminProductRepository.findById(id);

        if(optionalProduct.isEmpty()){
            throw new ProductNotFoundException("Product not found");
        }

        Product product = optionalProduct.get();

        ProductDetailsForAdminResponse response = new ProductDetailsForAdminResponse();

        response.setId(product.getId());
        response.setTitle(product.getTitle());
        response.setDescription(product.getDescription());
        response.setPrice(product.getPrice());
        response.setStatus(product.getStatus());
        response.setCondition(product.getCondition());
        response.setOwnerUsername(product.getOwner().getUsername());
        response.setCategoryName(product.getCategory().getName());
        response.setCityName(product.getCity().getName());

        List<String> imageUrls = new ArrayList<>();
        if (product.getImages() != null) {
            for (Image image : product.getImages()) {
                String imageUrl = "/uploads/products/" + image.getFileName();
                imageUrls.add(imageUrl);
            }
        }
        response.setImagePaths(imageUrls);

        return response;
    }
}
