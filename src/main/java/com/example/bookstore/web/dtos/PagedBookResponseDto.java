package com.example.bookstore.web.dtos;

import java.util.List;

public class PagedBookResponseDto {
    private int page;
    private int size;
    private List<BookResponseDto> books;

    public PagedBookResponseDto() {}

    public PagedBookResponseDto(int page, int size, List<BookResponseDto> books) {
        this.page = page;
        this.size = size;
        this.books = books;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<BookResponseDto> getBooks() {
        return books;
    }

    public void setBooks(List<BookResponseDto> books) {
        this.books = books;
    }
}
