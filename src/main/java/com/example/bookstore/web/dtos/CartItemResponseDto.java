package com.example.bookstore.web.dtos;

import java.math.BigDecimal;

public class CartItemResponseDto {
    private Long bookId;
    private String title;
    private BigDecimal price;
    private int quantity;
    // price * quantity
    private BigDecimal subtotal;

    public CartItemResponseDto() {
    }

    public CartItemResponseDto(Long bookId, String title, BigDecimal price, int quantity, BigDecimal subtotal) {
        this.bookId = bookId;
        this.title = title;
        this.price = price;
        this.quantity = quantity;
        this.subtotal = subtotal;
    }

    public Long getBookId() {
        return bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}
