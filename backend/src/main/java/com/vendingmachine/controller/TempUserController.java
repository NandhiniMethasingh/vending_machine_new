package com.vendingmachine.controller;

import java.util.Optional;
import com.vendingmachine.dto.TempUserRequest;
import com.vendingmachine.dto.TempUserResponse;
import com.vendingmachine.entity.TempUser;
import com.vendingmachine.entity.VendingMachine;
import com.vendingmachine.repository.TempUserRepository;
import com.vendingmachine.repository.VendingMachineRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/temp-user")
public class TempUserController {
    
    private final TempUserRepository tempUserRepository;
    private final VendingMachineRepository vendingMachineRepository;
    
    public TempUserController(TempUserRepository tempUserRepository, 
                              VendingMachineRepository vendingMachineRepository) {
        this.tempUserRepository = tempUserRepository;
        this.vendingMachineRepository = vendingMachineRepository;
    }
    
    @PostMapping("/register")
    public ResponseEntity<TempUserResponse> registerTempUser(@Valid @RequestBody TempUserRequest request) {
        // Check if user already exists by device ID or email
        Optional<TempUser> existingUser = tempUserRepository.findByDeviceIdOrEmail(request.getDeviceId(), request.getEmail());
        
        if (existingUser.isPresent()) {
            // Return existing session
            TempUser user = existingUser.get();
            return ResponseEntity.ok(new TempUserResponse(
                user.getSessionId(), 
                user.getName(), 
                "User already registered, returning existing session", 
                true
            ));
        }
        
        // Generate unique session ID
        String sessionId = UUID.randomUUID().toString().replace("-", "");
        
        // Create temporary user
        TempUser tempUser = new TempUser(
            sessionId, 
            request.getName(), 
            request.getEmail(), 
            request.getMobile(),
            request.getDeviceId()
        );
        
        tempUserRepository.save(tempUser);
        
        return ResponseEntity.ok(new TempUserResponse(
            sessionId, 
            request.getName(), 
            "Temporary user registered successfully", 
            true
        ));
    }
    
    @GetMapping("/validate/{sessionId}")
    public ResponseEntity<TempUserResponse> validateSession(@PathVariable String sessionId) {
        return tempUserRepository.findBySessionId(sessionId)
            .map(tempUser -> ResponseEntity.ok(new TempUserResponse(
                tempUser.getSessionId(),
                tempUser.getName(),
                "Session is valid",
                true
            )))
            .orElse(ResponseEntity.badRequest()
                .body(new TempUserResponse(null, null, "Invalid session", false)));
    }
    
    @GetMapping("/device/{deviceId}")
    public ResponseEntity<TempUserResponse> getUserByDevice(@PathVariable String deviceId) {
        return tempUserRepository.findByDeviceId(deviceId)
            .map(tempUser -> ResponseEntity.ok(new TempUserResponse(
                tempUser.getSessionId(),
                tempUser.getName(),
                "Device user found",
                true
            )))
            .orElse(ResponseEntity.notFound().build());
    }
}
