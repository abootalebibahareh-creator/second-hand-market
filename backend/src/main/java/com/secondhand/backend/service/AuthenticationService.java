package com.secondhand.backend.service;

import com.secondhand.backend.dto.request.LoginRequest;
import com.secondhand.backend.dto.response.LoginResponse;
import com.secondhand.backend.dto.request.RegisterRequest;
import com.secondhand.backend.dto.response.RegisterResponse;

public interface AuthenticationService {

    RegisterResponse register (RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
