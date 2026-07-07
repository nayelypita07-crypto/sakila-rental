package com.espe.sakila_rental.controller;

import com.espe.sakila_rental.dto.LoginRequest;
import com.espe.sakila_rental.dto.LoginResponse;
import com.espe.sakila_rental.dto.RegisterRequest;
import com.espe.sakila_rental.dto.UserResponse;
import com.espe.sakila_rental.service.AuthService;
import com.espe.sakila_rental.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    public AuthController(UserService userService,
                          AuthService authService) {

        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {

        return userService.register(request);

    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {

        return authService.login(request);

    }

}