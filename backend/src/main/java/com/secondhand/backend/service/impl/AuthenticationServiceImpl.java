package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.request.LoginRequest;
import com.secondhand.backend.dto.response.LoginResponse;
import com.secondhand.backend.dto.request.RegisterRequest;
import com.secondhand.backend.dto.response.RegisterResponse;
import com.secondhand.backend.entity.Role;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.exception.*;
import com.secondhand.backend.service.AuthenticationService;
import com.secondhand.backend.security.JwtService;
import com.secondhand.backend.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    //constructor
    public AuthenticationServiceImpl(UserService userService , PasswordEncoder passwordEncoder ,JwtService jwtService){
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public RegisterResponse register(RegisterRequest request) {

        if(userService.existsByUsername(request.getUsername())){
            throw new UsernameAlreadyExistsException("Username already exist!");
        }

        if(userService.existsByEmail(request.getEmail())){
            throw new EmailAlreadyExistsException("Email already exist!");
        }

        if(userService.existsByPhoneNumber(request.getPhoneNumber())){
            throw new PhoneNumberAlreadyExistsException("PhoneNumber already exists");
        }

        String encodedPass = passwordEncoder.encode(request.getPassword());//hash password
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEnabled(true);
        user.setPassword(encodedPass);
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setRole(Role.USER);

        userService.save(user);

        RegisterResponse registerResponse = new RegisterResponse();
        registerResponse.setEmail(user.getEmail());
        registerResponse.setId(user.getId());
        registerResponse.setUsername(user.getUsername());
        registerResponse.setName(user.getName());
        registerResponse.setPhoneNumber(user.getPhoneNumber());

        return registerResponse;
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        System.out.println("LOGIN METHOD");

        Optional<User> optionalUser = userService.findByUsername(request.getUsername());
        if(optionalUser.isEmpty()){
            throw new InvalidUsernameException("Invalid username");
        }

        User user =optionalUser.get();

        if(!passwordEncoder.matches(request.getPassword() ,user.getPassword())){
            throw new InvalidPasswordException("Invalid password");
        }

        if(!user.isEnabled()){
            throw new UserAlreadyUnBlockedException("This account has been blocked");
        }

        LoginResponse loginResponse = new LoginResponse();

        String token = jwtService.generateToken(user);

        loginResponse.setId(user.getId());
        loginResponse.setEmail(user.getEmail());
        loginResponse.setUsername(user.getUsername());
        loginResponse.setPhoneNumber(user.getPhoneNumber());
        loginResponse.setName(user.getName());
        loginResponse.setToken(token);

        return loginResponse;
    }
}
