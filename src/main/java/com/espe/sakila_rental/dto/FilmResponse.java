package com.espe.sakila_rental.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class FilmResponse {

    private Long filmId;

    private String title;

    private String description;

    private Integer releaseYear;

    private BigDecimal rentalRate;

    private String category;

    // Stock total de copias
    private Integer totalStock;

    // Copias actualmente alquiladas
    private Integer rentedStock;

    // Copias disponibles
    private Integer availableStock;

}