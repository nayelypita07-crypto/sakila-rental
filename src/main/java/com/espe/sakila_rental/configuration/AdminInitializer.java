package com.espe.sakila_rental.configuration;

import com.espe.sakila_rental.entity.Role;
import com.espe.sakila_rental.entity.User;
import com.espe.sakila_rental.repository.RoleRepository;
import com.espe.sakila_rental.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.username}")
    private String adminUsername;

    @Value("${app.admin.password}")
    private String adminPassword;

    public AdminInitializer(RoleRepository roleRepository,
                            UserRepository userRepository,
                            PasswordEncoder passwordEncoder) {

        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        Role adminRole = roleRepository
                .findByNameIgnoreCase("ADMIN")
                .orElseGet(() -> roleRepository.save(

                        Role.builder()
                                .name("ADMIN")
                                .description("Administrador del sistema")
                                .createdAt(LocalDateTime.now())
                                .lastUpdate(LocalDateTime.now())
                                .build()

                ));

        roleRepository.findByNameIgnoreCase("USER")

                .orElseGet(() -> roleRepository.save(

                        Role.builder()
                                .name("USER")
                                .description("Usuario del sistema")
                                .createdAt(LocalDateTime.now())
                                .lastUpdate(LocalDateTime.now())
                                .build()

                ));

        if (!userRepository.existsByUsernameIgnoreCase(adminUsername)) {

            User admin = User.builder()

                    .username(adminUsername)

                    .passwordHash(
                            passwordEncoder.encode(adminPassword)
                    )

                    .role(adminRole)

                    .enabled(true)

                    .createdAt(LocalDateTime.now())

                    .lastUpdate(LocalDateTime.now())

                    .build();

            userRepository.save(admin);

            System.out.println("Administrador creado correctamente.");

        }

    }

}