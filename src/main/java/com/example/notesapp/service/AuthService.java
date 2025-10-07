package com.example.notesapp.service;


import com.example.notesapp.dto.AuthRequest;
import com.example.notesapp.dto.AuthResponse;
import com.example.notesapp.dto.SignupRequest;

public interface AuthService {

    AuthResponse signup(SignupRequest signupRequest);

    AuthResponse login(AuthRequest authRequest);

}
