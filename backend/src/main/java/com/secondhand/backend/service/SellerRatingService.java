package com.secondhand.backend.service;

import com.secondhand.backend.dto.SellerRatingRequest;
import com.secondhand.backend.dto.SellerRatingResponse;
import com.secondhand.backend.dto.SellerRatingSummaryResponse;

public interface SellerRatingService {

    SellerRatingResponse addRating(String username, SellerRatingRequest request);

    SellerRatingSummaryResponse getSellerRatingSummary(Long sellerId);
}
