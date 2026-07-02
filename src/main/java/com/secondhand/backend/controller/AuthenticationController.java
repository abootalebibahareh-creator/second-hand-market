package com.secondhand.backend.controller;


import com.secondhand.backend.BackendApplication;
import com.secondhand.backend.dto.LoginRequest;
import com.secondhand.backend.dto.LoginResponse;
import com.secondhand.backend.dto.RegisterRequest;
import com.secondhand.backend.dto.RegisterResponse;
import com.secondhand.backend.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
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
