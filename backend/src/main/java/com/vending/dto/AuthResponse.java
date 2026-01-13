package com.vending.dto;

public class AuthResponse {
    private String jwtToken;
    private UserResponse user;
    private String message;
    private Long expiresIn;
    
    public AuthResponse() {}
    
    public AuthResponse(String jwtToken, UserResponse user, String message) {
        this.jwtToken = jwtToken;
        this.user = user;
        this.message = message;
        this.expiresIn = 86400L; // 24 hours
    }
    
    // Getters and Setters
    public String getJwtToken() { return jwtToken; }
    public void setJwtToken(String jwtToken) { this.jwtToken = jwtToken; }
    
    public UserResponse getUser() { return user; }
    public void setUser(UserResponse user) { this.user = user; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    
    public Long getExpiresIn() { return expiresIn; }
    public void setExpiresIn(Long expiresIn) { this.expiresIn = expiresIn; }
}
