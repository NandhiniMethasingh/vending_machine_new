package com.vending.controller;

import com.vending.dto.ApiResponse;
import com.vending.dto.AuthResponse;
import com.vending.dto.GuestRegistrationRequest;
import com.vending.service.GuestRegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.vending.dto.LoginRequest;


import jakarta.validation.Valid;

/*@RestController
//@RequestMapping("/auth")
//@Tag(name = "Guest Registration", description = "Guest user registration APIs")
//public class GuestRegistrationController {
    
    //private static final Logger logger = LoggerFactory.getLogger(GuestRegistrationController.class);
    
    private final GuestRegistrationService guestRegistrationService;
    
    @Autowired
    public GuestRegistrationController(GuestRegistrationService guestRegistrationService) {
        this.guestRegistrationService = guestRegistrationService;
    }
    
    @PostMapping("/guest/register")
    @Operation(summary = "Register guest user", description = "Register a guest user and generate JWT token")
    public ResponseEntity<ApiResponse<AuthResponse>> registerGuest(
            @Valid @RequestBody GuestRegistrationRequest request) {
        logger.info("Guest registration request for email: {}", request.getEmail());
        
        try {
            AuthResponse authResponse = guestRegistrationService.registerGuest(request);
            
            // Check if registration was successful by looking for JWT token
            if (authResponse.getJwtToken() != null && !authResponse.getJwtToken().isEmpty()) {
                logger.info("Guest registration successful for email: {}", request.getEmail());
                return ResponseEntity.ok(ApiResponse.success(authResponse, "Registration successful"));
            } else {
                logger.warn("Guest registration failed for email: {}", request.getEmail());
                return ResponseEntity.badRequest()
                        .body(ApiResponse.error(authResponse.getMessage(), "REGISTRATION_FAILED"));
            }
        } catch (Exception e) {
            logger.error("Error during guest registration", e);
            return ResponseEntity.internalServerError()
                    .body(ApiResponse.error("Registration failed due to server error", "INTERNAL_SERVER_ERROR"));
        }
    }
}*/
@RestController
@RequestMapping("/api/v1/guest")
@Tag(name = "Guest Customer", description = "Guest customer APIs")
public class GuestRegistrationController {

    private static final Logger logger =
            LoggerFactory.getLogger(GuestRegistrationController.class);

    private final GuestRegistrationService guestRegistrationService;

    @Autowired
    public GuestRegistrationController(
            GuestRegistrationService guestRegistrationService) {
        this.guestRegistrationService = guestRegistrationService;
    }

    // =========================
    // SAVE CUSTOMER
    // =========================
    @PostMapping("/customer")
    public ResponseEntity<ApiResponse<String>> saveGuestCustomer(
            @Valid @RequestBody GuestRegistrationRequest request) {

        try {
            guestRegistrationService.saveGuestCustomer(request);
            return ResponseEntity.ok(
                ApiResponse.success("Customer details saved successfully")
            );

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest()
                .body(ApiResponse.error(ex.getMessage(), "VALIDATION_ERROR"));
        }
    }

//     // =========================
//     // LOGIN
//     // =========================
//    @PostMapping("/login")
//  public ResponseEntity<ApiResponse<String>> login(
//          @Valid @RequestBody LoginRequest request) {

//      try {
//          String token = guestRegistrationService.login(
//              request.getEmail(),
//              request.getPassword()
//          );

//          return ResponseEntity.ok(
//              ApiResponse.success(token, "Login successful")
//          );

//      } catch (IllegalArgumentException ex) {
//          return ResponseEntity.badRequest()
//              .body(ApiResponse.error(
//                  ex.getMessage(),
//                  "LOGIN_FAILED"
//              ));
//      }
//  }

    }

