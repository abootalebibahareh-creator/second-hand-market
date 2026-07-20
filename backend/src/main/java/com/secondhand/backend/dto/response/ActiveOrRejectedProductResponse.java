package com.secondhand.backend.dto.response;

import lombok.Getter;
import lombok.Setter;

public class ActiveOrRejectedProductResponse {

    @Getter
    @Setter
    private String message;

    @Getter
    @Setter
    private int status;

    //constructor
    public ActiveOrRejectedProductResponse(){

    }
}
