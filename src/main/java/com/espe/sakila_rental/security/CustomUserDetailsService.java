package com.espe.sakila_rental.security;

import com.espe.sakila_rental.entity.User;
import com.espe.sakila_rental.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    private final UserRepository repository;

    public CustomUserDetailsService(UserRepository repository) {

        this.repository = repository;

    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        User user = repository.findByUsernameIgnoreCase(username)

                .orElseThrow(() ->

                        new UsernameNotFoundException(
                                "Usuario no encontrado"));

        return new org.springframework.security.core.userdetails.User(

                user.getUsername(),

                user.getPasswordHash(),

                user.getEnabled(),

                true,

                true,

                true,

                List.of(

                        new SimpleGrantedAuthority(

                                "ROLE_" +

                                        user.getRole().getName()

                        )

                )

        );

    }

}