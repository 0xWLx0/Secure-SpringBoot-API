package com.abdulhakim.secure_api.controller;

import com.abdulhakim.secure_api.common.constants.ApiConstants;
import com.abdulhakim.secure_api.common.dto.ApiResponse;
import com.abdulhakim.secure_api.common.util.ResponseFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(ApiConstants.HEALTH_BASE)
public class HealthController {

    @GetMapping
    public ResponseEntity<ApiResponse<Map<String, String>>> health() {
        Map<String, String> status = Map.of("status", "UP");
        return ResponseFactory.ok(status);
    }
}
