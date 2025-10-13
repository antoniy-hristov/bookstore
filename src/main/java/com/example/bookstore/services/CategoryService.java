package com.example.bookstore.services;

import com.example.bookstore.data.entities.CategoryEntity;
import com.example.bookstore.data.repositories.CategoryRepository;
import com.example.bookstore.web.dtos.CategoryDto;
import com.example.bookstore.web.dtos.CategoryResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoryService extends BaseService {
    private final CategoryRepository categoryRepository;

    @Autowired
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryEntity getCategoryByName(String categoryName) {
        return categoryRepository.findByName(categoryName);
    }

    public CategoryResponseDto createCategory(CategoryDto categoryDto) {
        return map(categoryRepository.create(map(categoryDto, CategoryEntity.class)), CategoryResponseDto.class);
    }

    public CategoryResponseDto updateCategory(Long id, CategoryDto categoryDto) {
        return map(categoryRepository.update(id, map(categoryDto, CategoryEntity.class)), CategoryResponseDto.class);
    }

    public void deleteCategory(Long id) {
        categoryRepository.delete(id);
    }
}
