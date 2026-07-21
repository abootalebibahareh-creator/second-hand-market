package com.secondhand.frontend.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ActiveOrRejectedProductResponse {

    private String message;
    private int status;

    //constructor
    public ActiveOrRejectedProductResponse() {
    }
}
