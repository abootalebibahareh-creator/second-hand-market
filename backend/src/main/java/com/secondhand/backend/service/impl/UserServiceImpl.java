package com.secondhand.backend.service.impl;

import com.secondhand.backend.dto.request.ChangePasswordRequest;
import com.secondhand.backend.dto.request.UpdateProfileRequest;
import com.secondhand.backend.dto.response.AdminUserResponse;
import com.secondhand.backend.dto.response.BlockOrUnBlockResponse;
import com.secondhand.backend.dto.response.UserResponse;
import com.secondhand.backend.entity.Role;
import com.secondhand.backend.exception.*;
import com.secondhand.backend.service.UserService;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    //constructor
    public UserServiceImpl(UserRepository userRepository , PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    //method
    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public Optional<User> findByPhoneNumber(String phoneNumber) {
        return userRepository.findByPhoneNumber(phoneNumber);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByPhoneNumber(String phoneNumber) {
        return userRepository.existsByPhoneNumber(phoneNumber);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public UserResponse updateProfile(String username, UpdateProfileRequest updateProfileRequest) {
        Optional<User> optionalUser = findByUsername(username);

        if (optionalUser.isEmpty()) {
            return null;
        }

        User user = optionalUser.get();

        if (updateProfileRequest.getEmail() != null &&!updateProfileRequest.getEmail().isBlank()) {
            Optional<User> userFindByEmail = findByEmail(updateProfileRequest.getEmail());
            if(!userFindByEmail.isEmpty()){
                if(!userFindByEmail.get().getId().equals(user.getId())){
                    throw new EmailAlreadyExistsException("Email Already Exists");
                }
            }
            user.setEmail(updateProfileRequest.getEmail());
        }

        if (updateProfileRequest.getName() != null && !updateProfileRequest.getName().isBlank()) {
            user.setName(updateProfileRequest.getName());
        }

        if (updateProfileRequest.getPhoneNumber() != null && !updateProfileRequest.getPhoneNumber().isBlank()) {
            Optional<User> userFindByPhoneNumber = findByPhoneNumber(updateProfileRequest.getPhoneNumber());
            if(!userFindByPhoneNumber.isEmpty()){
                if(!userFindByPhoneNumber.get().getId().equals(user.getId())){
                    throw new PhoneNumberAlreadyExistsException("PhoneNumber Already Exists");
                }
            }
            user.setPhoneNumber(updateProfileRequest.getPhoneNumber());
        }

        save(user);

        UserResponse userResponse = new UserResponse();
        userResponse.setEmail(user.getEmail());
        userResponse.setUsername(user.getUsername());
        userResponse.setPhoneNumber(user.getPhoneNumber());
        userResponse.setName(user.getName());
        userResponse.setId(user.getId());

        return userResponse;
    }

    @Override
    public void editPassword(String username, ChangePasswordRequest changePasswordRequest) {
        Optional<User> optionalUser = findByUsername(username);

        if(optionalUser.isEmpty()){
            throw new InvalidUsernameException("Username not found");
        }
        User user = optionalUser.get();

        if(!passwordEncoder.matches(changePasswordRequest.getCurrentPassword() , user.getPassword())){
            throw new InvalidPasswordException("Invalid password");
        }

        if(!changePasswordRequest.getConfirmNewPassword().equals(changePasswordRequest.getNewPassword())){
            throw new WrongConfirmNewPasswordException("Repeat new password dose npt match new password");
        }

        String encodedPass = passwordEncoder.encode(changePasswordRequest.getNewPassword());
        user.setPassword(encodedPass);

        save(user);

    }

    @Override
    public boolean existsByRole(Role role) {
        return userRepository.existsByRole(role);
    }

    @Override
    public List<AdminUserResponse> getAllUsersForAdmin() {

        List<User> users = userRepository.findAll();
        List<AdminUserResponse> userResponses = new ArrayList<>();

        for(User user : users){

            if (user.getRole().equals(Role.ADMIN))
                continue;
            AdminUserResponse adminUserResponse = new AdminUserResponse();
            adminUserResponse.setEmail(user.getEmail());
            adminUserResponse.setUsername(user.getUsername());
            adminUserResponse.setName(user.getName());
            adminUserResponse.setId(user.getId());
            adminUserResponse.setPhoneNumber(user.getPhoneNumber());
            adminUserResponse.setEnabled(user.isEnabled());
            adminUserResponse.setRole(user.getRole());

            userResponses.add(adminUserResponse);

        }
        return userResponses;
    }

    @Override
    public BlockOrUnBlockResponse blockUser(Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        BlockOrUnBlockResponse response = new BlockOrUnBlockResponse();

        if(optionalUser.isEmpty()){
            throw new InvalidUsernameException("Username not found");
        }

        User user = optionalUser.get();

        if(user.getRole() == Role.ADMIN){
            throw new CannotBlockAdminException("Can not block admin");
        }

        if(user.isEnabled() == false){
            throw new UserAlreadyBlockedException("User id already blocked");
        }

        user.setEnabled(false);

        save(user);

        response.setMessage("Block is successful");
        response.setStatus(200);

        return response;

    }

    @Override
    public BlockOrUnBlockResponse unblockUser(Long id) {

        Optional<User> optionalUser = userRepository.findById(id);
        BlockOrUnBlockResponse response = new BlockOrUnBlockResponse();


        if(optionalUser.isEmpty()){
            throw new InvalidUsernameException("Username not found");
        }

        User user = optionalUser.get();

        if(user.getRole() == Role.ADMIN){
            throw new CannotUnBlockedAdminException("Can not unblock admin");
        }

        if(user.isEnabled() == true){
            throw new UserAlreadyUnBlockedException("User is already unblocked");
        }

        user.setEnabled(true);

        save(user);

        response.setMessage("Unblock is successful");
        response.setStatus(200);

        return response;
    }


}
