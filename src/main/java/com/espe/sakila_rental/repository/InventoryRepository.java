package com.espe.sakila_rental.repository;

import com.espe.sakila_rental.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    @Query("""
            SELECT i
            FROM Inventory i
            WHERE i.film.filmId = :filmId
            AND i.inventoryId NOT IN (
                SELECT r.inventory.inventoryId
                FROM Rental r
                WHERE r.returnDate IS NULL
            )
            ORDER BY i.inventoryId
            """)
    List<Inventory> findAvailableInventory(Long filmId);

}