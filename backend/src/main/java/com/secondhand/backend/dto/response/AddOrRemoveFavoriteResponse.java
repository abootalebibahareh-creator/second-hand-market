package com.secondhand.backend.dto.response;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddOrRemoveFavoriteResponse {

    private String message;
    private int status;

    //constructor
    public AddOrRemoveFavoriteResponse(){

    }
}
