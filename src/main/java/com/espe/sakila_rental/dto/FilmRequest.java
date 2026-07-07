package com.espe.sakila_rental.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FilmRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Integer releaseYear;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal rentalRate;

    @NotBlank
    private String category;

    @Min(1)
    private Integer stock;
}