package com.vending.controller;

import com.vending.dto.ApiResponse;
import com.vending.dto.LoginRequest;
import com.vending.service.LoginService;
import com.vending.service.UserDetailsServiceImpl;
import com.vending.security.JwtTokenProvider;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpHeaders;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "Authentication endpoints")
public class AuthController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/login")
public ResponseEntity<ApiResponse<String>> login(
        @Valid @RequestBody LoginRequest request,
        HttpServletResponse response) {

    try {
        String token = loginService.login(
                request.getEmail(),
                request.getPassword()
        );

        // 🔥 CREATE COOKIE
        ResponseCookie cookie = ResponseCookie.from("JWT_TOKEN", token)
                .httpOnly(true)
                .secure(false)   // true in HTTPS
                .path("/")
                .maxAge(24 * 60 * 60) // 1 day
                .sameSite("Lax")
                .build();

        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

        return ResponseEntity.ok(
                ApiResponse.success("Login successful")
        );

    } catch (IllegalArgumentException ex) {
        return ResponseEntity.badRequest()
                .body(ApiResponse.error(
                        ex.getMessage(),
                        "LOGIN_FAILED"
                ));
    }
}


    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        return ResponseEntity.ok(
                ApiResponse.success("Auth service is running", "OK")
        );
    }


    @PostMapping("/logout")
public ResponseEntity<ApiResponse<String>> logout(
        HttpServletResponse response,
        Authentication authentication) {

    // =========================
    // CURRENT USER
    // =========================
    String email = authentication != null
            ? authentication.getName()
            : null;

    if (email != null) {
        loginService.logout(email);
    }

    // =========================
    // CLEAR COOKIE
    // =========================
    ResponseCookie cookie = ResponseCookie.from("JWT_TOKEN", "")
            .httpOnly(true)
            .secure(false) // true in prod HTTPS
            .path("/")
            .maxAge(0)     // 🔥 delete cookie
            .sameSite("Lax")
            .build();

    response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());

    SecurityContextHolder.clearContext();

    return ResponseEntity.ok(
            ApiResponse.success("Logout successful")
    );
}

}
