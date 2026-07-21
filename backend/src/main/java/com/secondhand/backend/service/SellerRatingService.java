package com.secondhand.backend.service;

import com.secondhand.backend.dto.request.SellerRatingRequest;
import com.secondhand.backend.dto.response.SellerRatingResponse;
import com.secondhand.backend.dto.response.SellerRatingSummaryResponse;

public interface SellerRatingService {

    SellerRatingResponse addRating(String username, SellerRatingRequest request);

    SellerRatingSummaryResponse getSellerRatingSummary(Long sellerId);
}
