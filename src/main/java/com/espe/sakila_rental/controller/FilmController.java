package com.espe.sakila_rental.controller;

import com.espe.sakila_rental.dto.FilmRequest;
import com.espe.sakila_rental.dto.FilmResponse;
import com.espe.sakila_rental.service.FilmService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/films")
public class FilmController {

    private final FilmService filmService;

    public FilmController(FilmService filmService) {
        this.filmService = filmService;
    }

    @GetMapping
    public List<FilmResponse> getAll() {
        return filmService.findAll();
    }

    @GetMapping("/{id}")
    public FilmResponse getById(@PathVariable Long id) {
        return filmService.findById(id);
    }

    @GetMapping("/search")
    public List<FilmResponse> search(@RequestParam String title) {
        return filmService.searchByTitle(title);
    }

    @PostMapping
    public FilmResponse create(
            @Valid @RequestBody FilmRequest request) {

        return filmService.create(request);
    }

}