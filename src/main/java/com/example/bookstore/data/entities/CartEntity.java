package com.example.bookstore.data.entities;

import java.util.ArrayList;
import java.util.List;

public class CartEntity {
    private Long id;
    private Long userId;
    private List<CartItemEntity> items = new ArrayList<>();

    public CartEntity() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<CartItemEntity> getItems() {
        return items;
    }

    public void setItems(List<CartItemEntity> items) {
        this.items = items;
    }
}
