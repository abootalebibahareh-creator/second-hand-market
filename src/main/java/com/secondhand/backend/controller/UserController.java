package com.secondhand.backend.controller;

import com.secondhand.backend.dto.UserResponse;
import com.secondhand.backend.entity.User;
import com.secondhand.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.desktop.OpenFilesEvent;
import java.util.Optional;

@RestController
//این کنترلر مسئول این مسیر
@RequestMapping("/users") // برای اینکه که درخواست usercontroller  به این کلاس ارسال شود
public class UserController {
    private final UserService userService;

    //constructor
    public UserController(UserService userService){
        this.userService = userService;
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


}
