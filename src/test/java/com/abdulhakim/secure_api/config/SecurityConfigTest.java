package com.abdulhakim.secure_api.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import com.abdulhakim.secure_api.controller.GreetingController;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GreetingController.class)
@Import(SecurityConfig.class)
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void publicEndpoint_accessibleWithoutAuth() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk());
    }

    @Test
    void protectedEndpoint_returns401WithoutAuth() throws Exception {
        mockMvc.perform(get("/api/protected"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void protectedEndpoint_returns404WithValidAuth() throws Exception {
        mockMvc.perform(get("/api/protected")
                        .with(user("testuser").password("password").roles("USER")))
                .andExpect(status().isNotFound());
    }

    @Test
    void publicEndpoint_accessibleWithAuth() throws Exception {
        mockMvc.perform(get("/api/hello")
                        .with(user("testuser").password("password").roles("USER")))
                .andExpect(status().isOk());
    }

    @Test
    void unknownEndpoint_returns401WithoutAuth() throws Exception {
        mockMvc.perform(get("/unknown"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void unknownEndpoint_returns404WithAuth() throws Exception {
        mockMvc.perform(get("/unknown")
                        .with(user("testuser").password("password").roles("USER")))
                .andExpect(status().isNotFound());
    }

    @Test
    void httpBasicAuth_isEnabled() throws Exception {
        mockMvc.perform(get("/api/protected")
                        .with(httpBasic("user", "wrongpassword")))
                .andExpect(status().isUnauthorized());
    }
}
