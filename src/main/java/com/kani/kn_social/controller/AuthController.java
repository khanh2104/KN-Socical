package com.kani.kn_social.controller;

import com.kani.kn_social.dto.AuthRequest;
import com.kani.kn_social.dto.AuthResponse;
import com.kani.kn_social.dto.RegisterRequest;
import com.kani.kn_social.service.AuthService;
import com.kani.kn_social.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        System.out.println("Login attempt for email: {}" + request.getEmail());
        AuthResponse response = authService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/fix-password")
    public ResponseEntity<String> fixPassword(@RequestParam String email) {
        userService.reEncodePassword(email);
        return ResponseEntity.ok("Password re-encoded for user: " + email);
    }
}