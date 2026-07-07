package com.espe.sakila_rental.service;

import com.espe.sakila_rental.dto.FilmRequest;
import com.espe.sakila_rental.dto.FilmResponse;
import com.espe.sakila_rental.entity.*;
import com.espe.sakila_rental.exception.ResourceNotFoundException;
import com.espe.sakila_rental.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class FilmService {

    private final FilmRepository filmRepository;
    private final CategoryRepository categoryRepository;
    private final FilmCategoryRepository filmCategoryRepository;
    private final InventoryRepository inventoryRepository;

    public FilmService(
            FilmRepository filmRepository,
            CategoryRepository categoryRepository,
            FilmCategoryRepository filmCategoryRepository,
            InventoryRepository inventoryRepository) {

        this.filmRepository = filmRepository;
        this.categoryRepository = categoryRepository;
        this.filmCategoryRepository = filmCategoryRepository;
        this.inventoryRepository = inventoryRepository;
    }

    public List<FilmResponse> findAll() {

        return filmRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public FilmResponse findById(Long id) {

        Film film = filmRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Película no encontrada."));

        return toResponse(film);
    }

    public List<FilmResponse> searchByTitle(String title) {

        return filmRepository.findByTitleContainingIgnoreCase(title)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public FilmResponse create(FilmRequest request) {

        Category category = categoryRepository
                .findByNameIgnoreCase(request.getCategory())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Categoría no encontrada."));

        Film film = Film.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .releaseYear(request.getReleaseYear())
                .rentalDuration(3)
                .rentalRate(request.getRentalRate())
                .lastUpdate(LocalDateTime.now())
                .build();

        film = filmRepository.save(film);

        FilmCategory filmCategory = FilmCategory.builder()
                .id(new FilmCategoryId(
                        film.getFilmId(),
                        category.getCategoryId()))
                .film(film)
                .category(category)
                .lastUpdate(LocalDateTime.now())
                .build();

        filmCategoryRepository.save(filmCategory);

        for (int i = 0; i < request.getStock(); i++) {

            Inventory inventory = Inventory.builder()
                    .film(film)
                    .lastUpdate(LocalDateTime.now())
                    .build();

            inventoryRepository.save(inventory);
        }

        return findById(film.getFilmId());
    }

    private FilmResponse toResponse(Film film) {

        String category = "Sin categoría";

        if (film.getFilmCategories() != null &&
                !film.getFilmCategories().isEmpty()) {

            category = film.getFilmCategories()
                    .get(0)
                    .getCategory()
                    .getName();
        }

        int totalStock = film.getInventories() == null
                ? 0
                : film.getInventories().size();

        return FilmResponse.builder()
                .filmId(film.getFilmId())
                .title(film.getTitle())
                .description(film.getDescription())
                .releaseYear(film.getReleaseYear())
                .rentalRate(film.getRentalRate())
                .category(category)
                .totalStock(totalStock)
                .rentedStock(0)
                .availableStock(totalStock)
                .build();
    }
}