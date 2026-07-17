package com.secondhand.backend.controller;

import com.secondhand.backend.dto.AdminUserResponse;
import com.secondhand.backend.dto.BlockOrUnBlockResponse;
import com.secondhand.backend.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    //constructor
    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<AdminUserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsersForAdmin());
    }

    @PutMapping("/users/{id}/block")
    public ResponseEntity<BlockOrUnBlockResponse> blockUser(@PathVariable Long id){
        BlockOrUnBlockResponse response = userService.blockUser(id);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/users/{id}/unblock")
    public ResponseEntity<BlockOrUnBlockResponse> unblockUser(@PathVariable Long id) {
        BlockOrUnBlockResponse response = userService.unblockUser(id);

        return ResponseEntity.ok(response);
    }
}
