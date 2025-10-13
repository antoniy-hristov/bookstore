package com.example.bookstore.data.repositories;

import com.example.bookstore.data.entities.BookEntity;
import com.example.bookstore.data.entities.CategoryEntity;

import java.util.List;

public interface BookRepository {
    List<BookEntity> findAll(String title, String author, String category, int page, int size);
    BookEntity findById(Long id);
    BookEntity createBook(BookEntity bookEntity, CategoryEntity category);
    boolean updateBook(Long id, BookEntity bookEntity);
    void deleteBook(Long id);
}
