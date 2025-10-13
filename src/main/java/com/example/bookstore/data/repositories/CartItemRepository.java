package com.example.bookstore.data.repositories;

import com.example.bookstore.data.entities.CartItemEntity;

import java.util.List;

public interface CartItemRepository {
    List<CartItemEntity> findCartItemsByCartId(Long cartId);

}
