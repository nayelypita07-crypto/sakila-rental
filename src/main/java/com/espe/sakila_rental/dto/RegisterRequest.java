package com.espe.sakila_rental.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "El usuario es obligatorio")
    @Size(min = 3, max = 30)
    private String username;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 8)
    private String password;

}