package com.secondhand.backend.controller;

import com.secondhand.backend.dto.request.AddCategoryRequest;
import com.secondhand.backend.dto.request.RejectProductRequest;
import com.secondhand.backend.dto.response.*;
import com.secondhand.backend.service.CategoryService;
import com.secondhand.backend.service.ProductForAdminService;
import com.secondhand.backend.service.ReportService;
import com.secondhand.backend.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final ProductForAdminService productForAdminService;
    private final CategoryService categoryService;
    private final ReportService reportService;

    //constructor
    public AdminController(UserService userService ,ProductForAdminService productForAdminService , CategoryService categoryService ,ReportService reportService) {
        this.userService = userService;
        this.productForAdminService = productForAdminService;
        this.categoryService = categoryService;
        this.reportService =reportService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<AdminUserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsersForAdmin());
    }

    @PutMapping("/users/{id}/block")
    public ResponseEntity<BlockOrUnBlockResponse> blockUser(@PathVariable Long id){
        BlockOrUnBlockResponse response = userService.blockUser(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/users/{id}/unblock")
    public ResponseEntity<BlockOrUnBlockResponse> unblockUser(@PathVariable Long id) {
        BlockOrUnBlockResponse response = userService.unblockUser(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/products/{id}/active")
    public ResponseEntity<ActiveOrRejectedProductResponse> activationProduct(@PathVariable Long id){
        ActiveOrRejectedProductResponse response = productForAdminService.activeProduct(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/products/{id}/reject")
    public ResponseEntity<ActiveOrRejectedProductResponse> rejectProduct(@PathVariable Long id, @RequestBody RejectProductRequest request) {

        ActiveOrRejectedProductResponse response = productForAdminService.rejectProduct(id, request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/pending")
    public ResponseEntity<List<PendingProductResponse>> getPendingProducts() {

        List<PendingProductResponse> response = productForAdminService.getPendingProducts();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDetailsForAdminResponse> getProductDetails(@PathVariable Long id) {

        return ResponseEntity.ok(productForAdminService.getProductDetails(id));
    }

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {

        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @PostMapping("/categories")
    public ResponseEntity<CategoryResponse> addCategory(@Valid @RequestBody AddCategoryRequest request) {

        return ResponseEntity.ok(categoryService.addCategory(request));

    }

    @GetMapping("/report")
    public ResponseEntity<ReportResponse> report(){
        return ResponseEntity.ok(reportService.reportForAdmin());
    }

}
