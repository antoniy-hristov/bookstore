package com.example.bookstore.data.repositories;

import com.example.bookstore.data.entities.CartEntity;
import com.example.bookstore.data.entities.CartItemEntity;

public interface CartRepository {
    CartEntity createCartForUser(Long userId);
    CartEntity findCartByUserId(Long id);
    CartItemEntity addItemToCart(Long cartId, Long bookId, int quantity);
    boolean updateCartItemQuantity(Long cartId, Long bookId, int quantity);
}
