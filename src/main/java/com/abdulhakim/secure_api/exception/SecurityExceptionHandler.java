package com.abdulhakim.secure_api.exception;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class SecurityExceptionHandler implements AuthenticationEntryPoint, AccessDeniedHandler {

    private static final Logger log = LoggerFactory.getLogger(SecurityExceptionHandler.class);

    private final ObjectMapper objectMapper;

    public SecurityExceptionHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        log.warn("Authentication failure on {} {}: {}", request.getMethod(),
                request.getRequestURI(), authException.getMessage());

        HttpStatus status = HttpStatus.UNAUTHORIZED;
        ApiError body = new ApiError(status.value(), status.getReasonPhrase(),
                "Authentication is required to access this resource", request.getRequestURI());
        writeResponse(response, status, body);
    }

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                       AccessDeniedException accessDeniedException) throws IOException {
        log.warn("Access denied on {} {}: {}", request.getMethod(),
                request.getRequestURI(), accessDeniedException.getMessage());

        HttpStatus status = HttpStatus.FORBIDDEN;
        ApiError body = new ApiError(status.value(), status.getReasonPhrase(),
                "You do not have permission to access this resource", request.getRequestURI());
        writeResponse(response, status, body);
    }

    private void writeResponse(HttpServletResponse response, HttpStatus status, ApiError body)
            throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        objectMapper.writeValue(response.getOutputStream(), body);
    }
}
