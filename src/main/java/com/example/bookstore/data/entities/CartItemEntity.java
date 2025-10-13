package com.example.bookstore.data.entities;

public class CartItemEntity {
    private Long id;
    private Long cartId;
    private BookEntity bookEntity;
    private int quantity;

    public CartItemEntity() {}

    public CartItemEntity(Long id, Long cartId, BookEntity bookEntity, int quantity) {
        this.id = id;
        this.cartId = cartId;
        this.bookEntity = bookEntity;
        this.quantity = quantity;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCartId() {
        return cartId;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public BookEntity getBookEntity() {
        return bookEntity;
    }

    public void setBook(BookEntity bookEntity) {
        this.bookEntity = bookEntity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
