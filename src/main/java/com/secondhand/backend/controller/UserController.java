package com.secondhand.backend.controller;

import com.secondhand.backend.entity.User;
import com.secondhand.backend.service.UserService;
import org.springframework.web.bind.annotation.*;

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
    public Optional<User> findById(@PathVariable Long id){
        return userService.findById(id);

    }

    @PostMapping//اگر درخواست مربوط به  پست بود این متد اجرا می شود
    public User save(@RequestBody User user){
        return userService.save(user);
    }

}
