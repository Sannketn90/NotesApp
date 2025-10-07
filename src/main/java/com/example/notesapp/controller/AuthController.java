package com.example.notesapp.controller;

import com.example.notesapp.dto.AuthRequest;
import com.example.notesapp.dto.AuthResponse;
import com.example.notesapp.dto.SignupRequest;
import com.example.notesapp.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;


    //----localhost:9090/api/auth/signup
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@RequestBody SignupRequest signupRequest) {
        AuthResponse signup = authService.signup(signupRequest);
        return new ResponseEntity<>(signup, HttpStatus.CREATED);
    }

    //----localhost:9090/api/auth/login
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest authRequest) {
        AuthResponse login = authService.login(authRequest);
        return ResponseEntity.ok(login);
    }

}
