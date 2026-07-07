package com.espe.sakila_rental.service;

import com.espe.sakila_rental.dto.RegisterRequest;
import com.espe.sakila_rental.dto.UserResponse;
import com.espe.sakila_rental.entity.Role;
import com.espe.sakila_rental.entity.User;
import com.espe.sakila_rental.exception.UserNotFoundException;
import com.espe.sakila_rental.repository.RoleRepository;
import com.espe.sakila_rental.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponse register(RegisterRequest request) {

        if (userRepository.existsByUsernameIgnoreCase(request.getUsername())) {
            throw new RuntimeException("El nombre de usuario ya existe.");
        }

        Role role = roleRepository.findByNameIgnoreCase("USER")
                .orElseThrow(() ->
                        new UserNotFoundException("No existe el rol USER."));

        User user = new User();

        user.setUsername(request.getUsername());

        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );

        user.setRole(role);

        user.setEnabled(true);

        userRepository.save(user);

        return UserResponse.builder()
                .id(user.getUserId())
                .username(user.getUsername())
                .role(user.getRole().getName())
                .build();
    }
}