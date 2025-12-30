package com.vendingmachine.controller;

import com.vendingmachine.dto.TempUserRegisterRequest;
import com.vendingmachine.dto.TempUserRegisterResponse;
import com.vendingmachine.dto.TempUserValidateResponse;
import com.vendingmachine.service.TempUserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/temp-user")
public class TempUserController {

    @Autowired
    private TempUserService tempUserService;

    @PostMapping("/register")
    public ResponseEntity<TempUserRegisterResponse> registerTempUser(@Valid @RequestBody TempUserRegisterRequest request) {
        try {
            TempUserRegisterResponse response = tempUserService.registerTempUser(request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @GetMapping("/validate/{sessionId}")
    public ResponseEntity<TempUserValidateResponse> validateSession(@PathVariable String sessionId) {
        TempUserValidateResponse response = tempUserService.validateSession(sessionId);
        return ResponseEntity.ok(response);
    }
}
