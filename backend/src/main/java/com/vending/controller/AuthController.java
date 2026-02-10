// package com.vending.controller;

// import com.vending.dto.ApiResponse;
// import com.vending.service.UserDetailsServiceImpl;
// import com.vending.security.JwtTokenProvider;
// import io.swagger.v3.oas.annotations.Operation;
// import io.swagger.v3.oas.annotations.tags.Tag;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.authentication.AuthenticationManager;
// import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// import org.springframework.security.core.Authentication;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.web.bind.annotation.*;

// import jakarta.validation.constraints.NotBlank;

// @RestController
// @RequestMapping("/auth")
// @Tag(name = "Authentication", description = "Authentication endpoints")
// public class AuthController {

//     @Autowired
//     private AuthenticationManager authenticationManager;

//     @Autowired
//     private JwtTokenProvider tokenProvider;

//     @Autowired
//     private UserDetailsServiceImpl userDetailsService;

//     @PostMapping("/login")
//     @Operation(summary = "User login", description = "Authenticate user and return JWT token")
//     public ResponseEntity<ApiResponse<String>> authenticateUser(
//             @RequestParam @NotBlank String email,
//             @RequestParam @NotBlank String password) {

//         try {
//             Authentication authentication = authenticationManager.authenticate(
//                     new UsernamePasswordAuthenticationToken(email, password)
//             );

//             SecurityContextHolder.getContext().setAuthentication(authentication);
//             String jwt = tokenProvider.generateToken(authentication);

//             return ResponseEntity.ok(ApiResponse.success(jwt, "Login successful"));
//         } catch (Exception e) {
//             return ResponseEntity.badRequest()
//                     .body(ApiResponse.error("Invalid credentials", "AUTH_FAILED"));
//         }
//     }

//     @GetMapping("/health")
//     @Operation(summary = "Health check", description = "Check if auth service is running")
//     public ResponseEntity<ApiResponse<String>> health() {
//         return ResponseEntity.ok(ApiResponse.success("Auth service is running", "OK"));
//     }
// }


package com.vending.controller;

import com.vending.dto.ApiResponse;
import com.vending.dto.LoginRequest;
import com.vending.security.JwtTokenProvider;
// import com.vending.service.LoginService;

import jakarta.validation.Valid;

import javax.naming.AuthenticationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/api/v1/auth")
// public class AuthController {

//     @Autowired
//     private LoginService loginService;

//     @PostMapping("/login")
//     public ResponseEntity<ApiResponse<String>> login(
//             @Valid @RequestBody LoginRequest request) throws AuthenticationException {

//         String token = loginService.login(
//             request.getEmail(),
//             request.getPassword()
//         );

//         return ResponseEntity.ok(
//             ApiResponse.success(token, "Login successful")
//         );
//     }
// }




//     @GetMapping("/health")
//     public ResponseEntity<ApiResponse<String>> health() {
//         return ResponseEntity.ok(
//                 ApiResponse.success("Auth service is running", "OK")
//         );
//     }
// }



