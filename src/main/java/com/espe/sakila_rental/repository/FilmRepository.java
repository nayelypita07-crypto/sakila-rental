package com.espe.sakila_rental.repository;

import com.espe.sakila_rental.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {

    List<Film> findByTitleContainingIgnoreCase(String title);

    List<Film> findByFilmCategoriesCategoryCategoryId(Long categoryId);

}