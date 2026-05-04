package com.abdulhakim.secure_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    @GetMapping("/api/hello")
    public String hello() {
        return "Hello from Secure API! This is a public endpoint.";
    }
}