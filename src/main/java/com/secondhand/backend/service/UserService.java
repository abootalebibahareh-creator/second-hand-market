package com.secondhand.backend.service;

import com.secondhand.backend.dto.ChangePasswordRequest;
import com.secondhand.backend.dto.UpdateProfileRequest;
import com.secondhand.backend.dto.UserResponse;
import com.secondhand.backend.entity.User;

import java.util.Optional;

public interface UserService {
    //method
    User save(User user);
    Optional<User> findById(Long id);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String phoneNumber);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);
    void delete(Long id);
    UserResponse updateProfile(String username , UpdateProfileRequest updateProfileRequest);
    void editPassword(String username , ChangePasswordRequest changePasswordRequest);
}
