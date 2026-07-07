package com.espe.sakila_rental.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class RentalRequest {

    @Valid
    @NotEmpty
    private List<RentalItemRequest> items;

}