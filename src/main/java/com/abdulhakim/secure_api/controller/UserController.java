package com.abdulhakim.secure_api.controller;

import com.abdulhakim.secure_api.common.constants.ApiConstants;
import com.abdulhakim.secure_api.common.dto.ApiResponse;
import com.abdulhakim.secure_api.common.util.ResponseFactory;
import com.abdulhakim.secure_api.model.User;
import com.abdulhakim.secure_api.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.USER_BASE)
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<User>>> listUsers() {
        return ResponseFactory.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> getUser(@PathVariable Long id) {
        return ResponseFactory.ok(userService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<User>> createUser(@RequestBody User user) {
        return ResponseFactory.created(userService.create(user));
    }
}
