package com.espe.sakila_rental.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class RentalResponse {

    private Long rentalId;

    private Long filmId;

    private String filmTitle;

    private Long inventoryId;

    private LocalDateTime rentalDate;

    private LocalDateTime returnDate;

    private Boolean returned;

}