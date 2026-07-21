package com.secondhand.backend.controller;

import com.secondhand.backend.dto.AddOrRemoveFavoriteResponse;
import com.secondhand.backend.dto.ChangePasswordRequest;
import com.secondhand.backend.dto.UpdateProfileRequest;
import com.secondhand.backend.dto.UserResponse;
import com.secondhand.backend.dto.response.ProductResponse;
import com.secondhand.backend.entity.Favorite;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.exception.EmailAlreadyExistsException;
import com.secondhand.backend.exception.PhoneNumberAlreadyExistsException;
import com.secondhand.backend.security.CustomUserDetails;
import com.secondhand.backend.service.FavoriteService;
import com.secondhand.backend.service.UserService;
import jakarta.validation.Valid;
import org.jspecify.annotations.Nullable;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.awt.desktop.OpenFilesEvent;
import java.util.List;
import java.util.Optional;

@RestController
//این کنترلر مسئول این مسیر
@RequestMapping("/users") // برای اینکه که درخواست usercontroller  به این کلاس ارسال شود
public class UserController {
    private final UserService userService;
    private final FavoriteService favoriteService;

    //constructor
    public UserController(UserService userService , FavoriteService favoriteService){
        this.userService = userService;
        this.favoriteService = favoriteService;
    }

    //other method
    @GetMapping("/{id}")//اگر درخواست از نوع گت بود این متد را اجبرا کن
    public ResponseEntity<UserResponse> findById(@PathVariable Long id){
        Optional<User> users = userService.findById(id);
        if(users.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        User user = users.get();

        UserResponse userResponse = new UserResponse();
        userResponse.setEmail(user.getEmail());
        userResponse.setUsername(user.getUsername());
        userResponse.setId(user.getId());
        userResponse.setName(user.getName());
        userResponse.setPhoneNumber(user.getPhoneNumber());

        return ResponseEntity.ok(userResponse);

    }

    @GetMapping("/profile") //show profile
    public ResponseEntity<UserResponse> showProfile(@AuthenticationPrincipal CustomUserDetails customUserDetails){

        Optional<User> user = userService.findByUsername(customUserDetails.getUsername());

        if(user.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        User user1 = user.get();
        UserResponse userResponse = new UserResponse();
        userResponse.setPhoneNumber(user1.getPhoneNumber());
        userResponse.setUsername(user1.getUsername());
        userResponse.setName(user1.getName());
        userResponse.setId(user1.getId());
        userResponse.setEmail(user1.getEmail());

        return ResponseEntity.ok(userResponse);

    }

    @PutMapping("/profile") // edit profile
    public ResponseEntity<UserResponse> editProfile(@Valid@RequestBody UpdateProfileRequest updateProfileRequest ,@AuthenticationPrincipal CustomUserDetails customUserDetails) {

       UserResponse userResponse = userService.updateProfile(customUserDetails.getUsername() ,updateProfileRequest);
       if(userResponse == null){
           return ResponseEntity.notFound().build();
       }
        return ResponseEntity.ok(userResponse);
    }

    @PutMapping("/password")
    public ResponseEntity<Void> editPassword(@Valid@RequestBody ChangePasswordRequest changePasswordRequest ,@AuthenticationPrincipal CustomUserDetails customUserDetails){
        userService.editPassword(customUserDetails.getUsername() , changePasswordRequest);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/favorites/{productId}")
    public ResponseEntity<AddOrRemoveFavoriteResponse> addOrRemoveFavoriteResponse (@PathVariable @Valid@RequestBody Long productId , @AuthenticationPrincipal CustomUserDetails customUserDetails){
        AddOrRemoveFavoriteResponse response = favoriteService.addOrRemoveFavorite(productId ,customUserDetails.getUsername());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/favorites")
    public ResponseEntity<List<ProductResponse>> getMyFavorites(@AuthenticationPrincipal CustomUserDetails customUserDetails) {

        List<ProductResponse> favorites = favoriteService.getMyFavorites(customUserDetails.getUsername());

        return ResponseEntity.ok(favorites);
    }



}
