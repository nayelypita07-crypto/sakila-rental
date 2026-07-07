package com.espe.sakila_rental.service;

import com.espe.sakila_rental.dto.RentalItemRequest;
import com.espe.sakila_rental.dto.RentalRequest;
import com.espe.sakila_rental.dto.RentalResponse;
import com.espe.sakila_rental.entity.Film;
import com.espe.sakila_rental.entity.Inventory;
import com.espe.sakila_rental.entity.Rental;
import com.espe.sakila_rental.entity.User;
import com.espe.sakila_rental.exception.ResourceNotFoundException;
import com.espe.sakila_rental.exception.UserNotFoundException;
import com.espe.sakila_rental.repository.FilmRepository;
import com.espe.sakila_rental.repository.InventoryRepository;
import com.espe.sakila_rental.repository.RentalRepository;
import com.espe.sakila_rental.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class RentalService {

    private final RentalRepository rentalRepository;
    private final UserRepository userRepository;
    private final FilmRepository filmRepository;
    private final InventoryRepository inventoryRepository;

    public RentalService(
            RentalRepository rentalRepository,
            UserRepository userRepository,
            FilmRepository filmRepository,
            InventoryRepository inventoryRepository) {

        this.rentalRepository = rentalRepository;
        this.userRepository = userRepository;
        this.filmRepository = filmRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional
    public List<RentalResponse> rentMovies(
            RentalRequest request,
            String username) {

        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() ->
                        new UserNotFoundException("Usuario no encontrado."));

        List<RentalResponse> response = new ArrayList<>();

        for (RentalItemRequest item : request.getItems()) {

            Film film = filmRepository.findById(item.getFilmId())
                    .orElseThrow(() ->
                            new ResourceNotFoundException("Película no encontrada."));

            for (int i = 0; i < item.getQuantity(); i++) {

                List<Inventory> disponibles =
                        inventoryRepository.findAvailableInventory(film.getFilmId());

                if (disponibles.isEmpty()) {
                    throw new RuntimeException("No hay copias disponibles.");
                }

                Inventory inventory = disponibles.get(0);

                Rental rental = Rental.builder()
                        .inventory(inventory)
                        .user(user)
                        .rentalDate(LocalDateTime.now())
                        .returnDate(null)
                        .lastUpdate(LocalDateTime.now())
                        .build();

                rentalRepository.save(rental);

                response.add(toResponse(rental));
            }
        }

        return response;
    }

    @Transactional
    public RentalResponse returnMovie(
            Long rentalId,
            String username) {

        Rental rental = rentalRepository
                .findByRentalIdAndUserUsernameIgnoreCase(
                        rentalId,
                        username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Renta no encontrada."));

        if (rental.getReturnDate() != null) {
            throw new RuntimeException("La película ya fue devuelta.");
        }

        rental.setReturnDate(LocalDateTime.now());
        rental.setLastUpdate(LocalDateTime.now());

        rentalRepository.save(rental);

        return toResponse(rental);
    }

    public List<RentalResponse> getMyRentals(String username) {

        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() ->
                        new UserNotFoundException("Usuario no encontrado."));

        return rentalRepository.findByUserUserId(user.getUserId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<RentalResponse> getMyActiveRentals(String username) {

        User user = userRepository.findByUsernameIgnoreCase(username)
                .orElseThrow(() ->
                        new UserNotFoundException("Usuario no encontrado."));

        return rentalRepository
                .findByUserUserIdAndReturnDateIsNull(user.getUserId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private RentalResponse toResponse(Rental rental) {

        return RentalResponse.builder()
                .rentalId(rental.getRentalId())
                .filmId(rental.getInventory().getFilm().getFilmId())
                .filmTitle(rental.getInventory().getFilm().getTitle())
                .inventoryId(rental.getInventory().getInventoryId())
                .rentalDate(rental.getRentalDate())
                .returnDate(rental.getReturnDate())
                .returned(rental.getReturnDate() != null)
                .build();
    }

}