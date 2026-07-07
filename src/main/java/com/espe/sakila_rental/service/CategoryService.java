package com.espe.sakila_rental.service;

import com.espe.sakila_rental.dto.CategoryRequest;
import com.espe.sakila_rental.dto.CategoryResponse;
import com.espe.sakila_rental.entity.Category;
import com.espe.sakila_rental.repository.CategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public CategoryResponse create(CategoryRequest request) {

        if (repository.existsByNameIgnoreCase(request.getName())) {
            throw new RuntimeException("Category already exists.");
        }

        Category category = new Category();
        category.setName(request.getName());

        repository.save(category);

        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .build();
    }

    public List<CategoryResponse> findAll() {

        return repository.findAll()
                .stream()
                .map(category -> CategoryResponse.builder()
                        .categoryId(category.getCategoryId())
                        .name(category.getName())
                        .build())
                .toList();
    }

    public CategoryResponse findById(Long id) {

        Category category = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Category not found."));

        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .build();
    }

    public CategoryResponse update(Long id, CategoryRequest request) {

        Category category = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Category not found."));

        if (repository.existsByNameIgnoreCase(request.getName())
                && !category.getName().equalsIgnoreCase(request.getName())) {

            throw new RuntimeException("Category already exists.");
        }

        category.setName(request.getName());

        repository.save(category);

        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .name(category.getName())
                .build();
    }

    public void delete(Long id) {

        Category category = repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Category not found."));

        repository.delete(category);
    }

}