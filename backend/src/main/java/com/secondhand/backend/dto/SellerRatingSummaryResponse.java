package com.secondhand.backend.dto;

import lombok.Getter;
import lombok.Setter;

public class SellerRatingSummaryResponse {

    @Getter
    @Setter
    private Double averageScore;

    @Getter
    @Setter
    private Long totalRatings;

    // constructor
    public SellerRatingSummaryResponse() {

    }
}
