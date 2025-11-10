package com.example.service;

import org.springframework.stereotype.Service;
import com.example.model.LoginRequest;
import com.example.model.LoginResponse;

@Service
public class AuthService {

    public LoginResponse login(LoginRequest loginRequest) {
        // Implement authentication logic here
        String token = "dummy-token"; // Replace with actual token generation logic
        return new LoginResponse(token);
    }
}
