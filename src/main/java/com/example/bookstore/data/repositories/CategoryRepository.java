package com.example.bookstore.data.repositories;

import com.example.bookstore.data.entities.CategoryEntity;

import java.util.List;

public interface CategoryRepository {
    List<CategoryEntity> findAll();
    CategoryEntity findByName(String name);
    CategoryEntity create(CategoryEntity categoryEntity);
    boolean update(Long id, CategoryEntity categoryEntity);
    void delete(Long id);
}
