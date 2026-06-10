package com.abdulhakim.secure_api.controller;

import com.abdulhakim.secure_api.common.constants.ApiConstants;
import com.abdulhakim.secure_api.common.dto.ApiResponse;
import com.abdulhakim.secure_api.common.util.ResponseFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiConstants.GREETING_BASE)
public class GreetingController {

    @GetMapping("/hello")
    public ResponseEntity<ApiResponse<String>> hello() {
        return ResponseFactory.ok("Hello from Secure API! This is a public endpoint.");
    }
}
