package com.secondhand.backend.controller;

import com.secondhand.backend.dto.request.CreateProductRequest;
import com.secondhand.backend.dto.request.UpdateProductRequest;
import com.secondhand.backend.dto.response.ProductResponse;
import com.secondhand.backend.enums.ProductStatus;
import com.secondhand.backend.security.CustomUserDetails;
import com.secondhand.backend.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
//This Lombok annotation automatically creates a constructor for
// private final ProductService productService, which Spring uses for Constructor Injection.
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            //Instead of manually looking up the security context, Spring directly gives us the
            //CustomUserDetails object of the person who sent the request.
            @AuthenticationPrincipal CustomUserDetails userDetails,
            //maps the incoming JSON from the client’s POST request to your CreateProductRequest DTO.
            @Valid @RequestBody CreateProductRequest request) {

        // We pass the username from the authenticated principal to the service
        ProductResponse response = productService.createProduct(userDetails.getUsername(), request);

        // Return 201 Created with the created product details
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<ProductResponse>> getProductsByStatus(@RequestParam ProductStatus status) {
        return ResponseEntity.ok(productService.getProductsByStatus(status));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> getProductsByTitleOrDescription(
            @RequestParam String text) {
        return ResponseEntity.ok(productService.getProductsByTitleOrDescription(text));
    }


    @GetMapping("/my-ads")
    public ResponseEntity<List<ProductResponse>> getMyAds(
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        List<ProductResponse> myAds = productService.getMyAds(userDetails.getUsername());
        return ResponseEntity.ok(myAds);
    }
    @PutMapping("/{id}/delete")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        productService.deleteProduct(id, userDetails.getUsername());
        return ResponseEntity.ok().build();
    }
    @PutMapping("/{id}/sold")
    public ResponseEntity<Void> soldProduct(@PathVariable Long id, @AuthenticationPrincipal CustomUserDetails userDetails) {
        productService.soldProduct(id, userDetails.getUsername());
        return ResponseEntity.ok().build();
    }
    @GetMapping("/{id}/edit")
    public ResponseEntity<ProductResponse> getProductForEdit(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails userDetails) {
        return ResponseEntity.ok(productService.getProductForEdit(id, userDetails.getUsername()));
    }

    // در ProductController.java
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable("id") Long id,
            @RequestBody UpdateProductRequest request,
            java.security.Principal principal) {

        String username = principal.getName();
        ProductResponse response = productService.updateProduct(id, username, request);
        return ResponseEntity.ok(response);
    }

}

