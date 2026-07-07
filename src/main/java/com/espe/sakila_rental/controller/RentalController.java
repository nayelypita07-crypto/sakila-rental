package com.espe.sakila_rental.controller;

import com.espe.sakila_rental.dto.RentalRequest;
import com.espe.sakila_rental.dto.RentalResponse;
import com.espe.sakila_rental.service.RentalService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @PostMapping
    public List<RentalResponse> rentMovies(
            @Valid @RequestBody RentalRequest request,
            Authentication authentication) {

        return rentalService.rentMovies(request, authentication.getName());
    }

    @PutMapping("/{rentalId}/return")
    public RentalResponse returnMovie(
            @PathVariable Long rentalId,
            Authentication authentication) {

        return rentalService.returnMovie(
                rentalId,
                authentication.getName());
    }

    @GetMapping("/my-history")
    public List<RentalResponse> myHistory(
            Authentication authentication) {

        return rentalService.getMyRentals(authentication.getName());
    }

    @GetMapping("/my-active-rentals")
    public List<RentalResponse> myActiveRentals(
            Authentication authentication) {

        return rentalService.getMyActiveRentals(authentication.getName());
    }

}