package com.example.bookstore.services;

import com.example.bookstore.data.entities.CartEntity;
import com.example.bookstore.data.repositories.CartRepository;
import com.example.bookstore.web.dtos.CartItemDto;
import com.example.bookstore.web.dtos.CartItemResponseDto;
import com.example.bookstore.web.dtos.CartResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService extends BaseService {
    private final CartRepository cartRepository;
    private final CartItemService cartItemService;

    @Autowired
    public CartService(CartRepository cartRepository, CartItemService cartItemService) {
        this.cartRepository = cartRepository;
        this.cartItemService = cartItemService;
    }

    public CartEntity createCartForUser(Long id) {
        return cartRepository.createCartForUser(id);
    }

    public CartResponseDto getCartByUserId(Long userId) {
        Long cartId = cartRepository.findCartByUserId(userId).getId();

        return cartItemService.getCartItems(cartId);
    }

    public CartResponseDto addItemToCart(Long userId, CartItemDto cartItemDto) {
        // Quick solution here for getting the cartId
        Long cartId = getCartByUserId(userId).getCartId();

        map(cartRepository.addItemToCart(cartId, cartItemDto.getBookId(), cartItemDto.getQuantity()),
                CartItemResponseDto.class);

        return cartItemService.getCartItems(cartId);
    }
}
