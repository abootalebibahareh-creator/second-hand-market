package com.secondhand.backend.controller;


import com.secondhand.backend.dto.request.LoginRequest;
import com.secondhand.backend.dto.response.LoginResponse;
import com.secondhand.backend.dto.request.RegisterRequest;
import com.secondhand.backend.dto.response.RegisterResponse;
import com.secondhand.backend.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    //constructor
    public AuthenticationController(AuthenticationService authenticationService){
        this.authenticationService =authenticationService;

    }

    @PostMapping("/register")
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request){
        return authenticationService.register(request);

    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request){
        return authenticationService.login(request);
    }

}
