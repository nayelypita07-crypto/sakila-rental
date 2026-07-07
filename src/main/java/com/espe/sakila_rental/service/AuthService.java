package com.espe.sakila_rental.service;

import com.espe.sakila_rental.dto.LoginRequest;
import com.espe.sakila_rental.dto.LoginResponse;
import com.espe.sakila_rental.entity.User;
import com.espe.sakila_rental.repository.UserRepository;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;

    public AuthService(AuthenticationManager authenticationManager,
                       UserRepository userRepository) {

        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
    }

    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByUsernameIgnoreCase(request.getUsername())
                .orElseThrow();

        return LoginResponse.builder()
                .message("Login correcto")
                .username(user.getUsername())
                .role(user.getRole().getName())
                .build();
    }

}