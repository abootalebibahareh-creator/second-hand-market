package com.secondhand.frontend.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SellerRatingSummaryResponse {

    private Double averageScore;
    private Long totalRatings;
    private String message;
    private int status;

    public SellerRatingSummaryResponse() {
    }
}
