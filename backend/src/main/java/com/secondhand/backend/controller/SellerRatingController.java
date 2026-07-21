package com.secondhand.backend.controller;

import com.secondhand.backend.dto.request.SellerRatingRequest;
import com.secondhand.backend.dto.response.SellerRatingResponse;
import com.secondhand.backend.dto.response.SellerRatingSummaryResponse;
import com.secondhand.backend.security.CustomUserDetails;
import com.secondhand.backend.service.SellerRatingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rating")
public class SellerRatingController {

    private final SellerRatingService sellerRatingService;

    //constructor
    public SellerRatingController(SellerRatingService sellerRatingService){
        this.sellerRatingService = sellerRatingService;
    }

    @PostMapping
    public ResponseEntity<SellerRatingResponse> addRating(@Valid @RequestBody SellerRatingRequest request , @AuthenticationPrincipal CustomUserDetails customUserDetails){
        String username = customUserDetails.getUsername();

        SellerRatingResponse response = sellerRatingService.addRating(username ,request);

        return ResponseEntity.ok(response);

    }

    @GetMapping("/seller/{sellerId}")
    public ResponseEntity<SellerRatingSummaryResponse> getSellerRatingSummery(@PathVariable Long sellerId){

        SellerRatingSummaryResponse response = sellerRatingService.getSellerRatingSummary(sellerId);

        return ResponseEntity.ok(response);
    }
}
