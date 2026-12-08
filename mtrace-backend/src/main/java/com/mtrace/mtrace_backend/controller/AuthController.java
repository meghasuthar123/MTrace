
package com.mtrace.mtrace_backend.controller;

import com.mtrace.mtrace_backend.dto.RegisterRequest;
import com.mtrace.mtrace_backend.service.AuthService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.mtrace.mtrace_backend.dto.LoginRequest;
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody RegisterRequest request) {

        String response = authService.register(request);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestBody LoginRequest request
    ){
        String response=authService.login(request);
        return ResponseEntity.ok(response);
    }
}
