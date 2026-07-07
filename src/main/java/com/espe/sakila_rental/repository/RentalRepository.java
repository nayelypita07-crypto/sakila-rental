package com.espe.sakila_rental.repository;

import com.espe.sakila_rental.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface RentalRepository extends JpaRepository<Rental, Long> {

    List<Rental> findByUserUserId(Long userId);

    List<Rental> findByUserUserIdAndReturnDateIsNull(Long userId);

    List<Rental> findByInventoryInventoryIdAndReturnDateIsNull(Long inventoryId);

    Optional<Rental> findByRentalIdAndUserUsernameIgnoreCase(
            Long rentalId,
            String username);

    List<Rental> findByReturnDateIsNull();

    List<Rental> findByReturnDateIsNotNull();

    @Query("""
            SELECT COUNT(r)
            FROM Rental r
            WHERE r.inventory.film.filmId = :filmId
            AND r.returnDate IS NULL
            """)
    Integer countActiveRentalsByFilm(Long filmId);

}