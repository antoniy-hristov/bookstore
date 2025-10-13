package com.example.bookstore.services;

import com.example.bookstore.data.entities.BookEntity;
import com.example.bookstore.data.entities.CategoryEntity;
import com.example.bookstore.data.repositories.BookRepository;
import com.example.bookstore.exceptions.ResourceNotFoundException;
import com.example.bookstore.web.dtos.BookDto;
import com.example.bookstore.web.dtos.BookResponseDto;
import com.example.bookstore.web.dtos.PagedBookResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService extends BaseService {
    private final BookRepository bookRepository;
    private final CategoryService categoryService;

    @Autowired
    public BookService(BookRepository bookRepository, CategoryService categoryService) {
        this.bookRepository = bookRepository;
        this.categoryService = categoryService;
    }

    public PagedBookResponseDto getAllBooks(String title, String author, String category, int page, int size) {
        PagedBookResponseDto pagedBookResponseDto = new PagedBookResponseDto();
        pagedBookResponseDto.setBooks(bookRepository.findAll(title, author, category, page, size).stream().map(
                b -> {
                    BookResponseDto responseDto = map(b, BookResponseDto.class);
                    responseDto.setCategory(b.getCategory().getName());
                    return responseDto;
                }
        ).toList());
        pagedBookResponseDto.setPage(page);
        pagedBookResponseDto.setSize(size);

        return pagedBookResponseDto;
    }

    public BookResponseDto getBookById(Long id) {
        BookEntity bookEntity = bookRepository.findById(id);
        BookResponseDto bookResponseDto = map(bookEntity, BookResponseDto.class);

        bookResponseDto.setCategory(bookEntity.getCategory().getName());

        return bookResponseDto;
    }

    public BookResponseDto createBook(BookDto bookDto) {
        CategoryEntity categoryEntity = categoryService.getCategoryByName(bookDto.getCategory());
        BookEntity bookEntity = bookRepository.createBook(map(bookDto, BookEntity.class), categoryEntity);

        return map(bookEntity, BookResponseDto.class);
    }

    @Transactional
    public BookResponseDto updateBook(Long bookId, BookDto bookDto) {
        BookEntity bookEntity = map(bookDto, BookEntity.class);
        if(bookRepository.findById(bookId) == null) throw new ResourceNotFoundException("Book not found");

        CategoryEntity category = categoryService.getCategoryByName(bookDto.getCategory());
        if (category == null) throw new ResourceNotFoundException("Category not found");

        bookEntity.setCategory(categoryService.getCategoryByName(bookDto.getCategory()));

        if (bookRepository.updateBook(bookId, bookEntity)) {
            BookResponseDto bookResponseDto = map(bookDto, BookResponseDto.class);
            bookResponseDto.setId(bookId);


            return bookResponseDto;
        } else
            return null;
    }

    @Transactional
    public void deleteBook(Long bookId) {
        bookRepository.deleteBook(bookId);
    }

}
