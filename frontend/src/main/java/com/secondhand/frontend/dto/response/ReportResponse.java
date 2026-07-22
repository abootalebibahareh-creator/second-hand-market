package com.secondhand.frontend.dto.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class ReportResponse {

    private int numberOfUsers;
    private int numberOfBlockedUser;
    private int numberOfAds;
    private int numberOfPendingAds;
    private int numberOfActiveAds;
    private int numberOfRejectedAds;

    private int status;
    private String message;
}
