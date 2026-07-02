package com.secondhand.backend.service;

import com.secondhand.backend.dto.LoginRequest;
import com.secondhand.backend.dto.LoginResponse;
import com.secondhand.backend.dto.RegisterRequest;
import com.secondhand.backend.dto.RegisterResponse;

public interface AuthenticationService {

    RegisterResponse register (RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
