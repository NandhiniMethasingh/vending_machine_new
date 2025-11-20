package com.vending.intermediate.controllers;

import com.vending.intermediate.dto.AuthResponseDTO;
import com.vending.intermediate.dto.LoginRequestDTO;
import com.vending.intermediate.dto.RegisterRequestDTO;
import com.vending.intermediate.services.AuthProxyService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/auth")
public class AuthProxyController {

    private final AuthProxyService authProxyService;

    public AuthProxyController(AuthProxyService authProxyService) {
        this.authProxyService = authProxyService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(@Valid @RequestBody RegisterRequestDTO request) {
        AuthResponseDTO response = authProxyService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        AuthResponseDTO response = authProxyService.login(request);
        return ResponseEntity.ok(response);
    }
}
