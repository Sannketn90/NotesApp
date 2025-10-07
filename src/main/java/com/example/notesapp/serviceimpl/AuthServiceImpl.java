package com.example.notesapp.serviceimpl;

import com.example.notesapp.dto.AuthRequest;
import com.example.notesapp.dto.AuthResponse;
import com.example.notesapp.dto.SignupRequest;
import com.example.notesapp.entity.Role;
import com.example.notesapp.entity.User;
import com.example.notesapp.mapper.UserMapper;
import com.example.notesapp.repository.UserRepository;
import com.example.notesapp.security.JwtUtil;
import com.example.notesapp.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;


    @Override
    public AuthResponse signup(SignupRequest signupRequest) {

        log.info("Signup request received for user: {}", signupRequest.getUsername());

        Optional<User> byUsername = userRepository.findByUsername(signupRequest.getUsername());

        if (byUsername.isEmpty()) {

            User user = userMapper.mapToUser(signupRequest);
            user.setPassword(passwordEncoder.encode(signupRequest.getPassword()));
            user.setRole(Role.USER);
            User save = userRepository.save(user);

            log.info("User registered successfully: {}", save.getUsername());

            return userMapper.mapToAuthResponse(save);

        } else {

            log.error("User already exists: {}", signupRequest.getUsername());
            throw new UsernameNotFoundException("User already exists");
        }

    }


    @Override
    public AuthResponse login(AuthRequest authRequest) {

        log.info("Login request received for user: {}", authRequest.getUsername());

        User user = userRepository.findByUsername(authRequest.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));


        if (!passwordEncoder.matches(authRequest.getPassword(), user.getPassword())) {
            log.error("Invalid password for user:{}", authRequest.getPassword());
            throw new BadCredentialsException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(authRequest.getUsername());
        log.info("User logged in successfully: {}", authRequest.getUsername());

        AuthResponse authResponse = userMapper.mapToAuthResponse(user);
        authResponse.setToken(token);

        return authResponse;


    }


}
