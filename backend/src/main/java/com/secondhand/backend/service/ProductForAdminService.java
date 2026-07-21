package com.secondhand.backend.service;

import com.secondhand.backend.dto.response.PendingProductResponse;
import com.secondhand.backend.dto.response.ProductDetailsForAdminResponse;
import com.secondhand.backend.dto.request.RejectProductRequest;
import com.secondhand.backend.dto.response.ActiveOrRejectedProductResponse;

import java.util.List;

public interface ProductForAdminService {

    ActiveOrRejectedProductResponse activeProduct (Long id);

    ActiveOrRejectedProductResponse rejectProduct (Long id , RejectProductRequest request);

    List<PendingProductResponse> getPendingProducts();

    ProductDetailsForAdminResponse getProductDetails(Long id);

}
