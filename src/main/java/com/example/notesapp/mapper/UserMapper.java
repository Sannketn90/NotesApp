package com.example.notesapp.mapper;

import com.example.notesapp.dto.AuthResponse;
import com.example.notesapp.dto.SignupRequest;
import com.example.notesapp.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {


    User mapToUser(SignupRequest signupRequest);

    AuthResponse mapToAuthResponse(User user);

}
