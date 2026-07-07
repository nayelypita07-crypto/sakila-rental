package com.espe.sakila_rental.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RentalItemRequest {

    @NotNull
    private Long filmId;

    @Min(1)
    private Integer quantity;
}