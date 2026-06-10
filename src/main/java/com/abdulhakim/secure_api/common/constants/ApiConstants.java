package com.abdulhakim.secure_api.common.constants;

public final class ApiConstants {

    private ApiConstants() {}

    // Route prefixes
    public static final String API_BASE = "/api";
    public static final String GREETING_BASE = API_BASE + "/greeting";
    public static final String USER_BASE = API_BASE + "/users";
    public static final String HEALTH_BASE = API_BASE + "/health";

    // Common messages
    public static final String MSG_RESOURCE_NOT_FOUND = "Resource not found";
    public static final String MSG_INVALID_REQUEST = "Invalid request";
    public static final String MSG_INTERNAL_ERROR = "An unexpected error occurred";
    public static final String MSG_ACCESS_DENIED = "Access denied";

    // Public endpoint patterns (used by SecurityConfig)
    public static final String[] PUBLIC_ENDPOINTS = {
            GREETING_BASE + "/hello",
            HEALTH_BASE + "/**"
    };
}
