package com.espe.sakila_rental.repository;

import com.espe.sakila_rental.entity.Film;
import com.espe.sakila_rental.entity.FilmCategory;
import com.espe.sakila_rental.entity.FilmCategoryId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FilmCategoryRepository
        extends JpaRepository<FilmCategory, FilmCategoryId> {

    Optional<FilmCategory> findByFilm(Film film);

}