package com.secondhand.frontend.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CategoryOptionResponse {
    private Long id;
    private String name;
    private String message;
    private int status;
}
