package com.example.bookstore.web.dtos;

import java.util.ArrayList;
import java.util.List;

public class CartDto {
    private Long userId;
    private List<CartItemDto> cartItemDtoList = new ArrayList<>();

    public CartDto() {

    }

    public CartDto(Long userId, List<CartItemDto> cartItemDtoList) {
        this.userId = userId;
        this.cartItemDtoList = cartItemDtoList;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<CartItemDto> getCartItemDtoList() {
        return cartItemDtoList;
    }

    public void setCartItemDtoList(List<CartItemDto> cartItemDtoList) {
        this.cartItemDtoList = cartItemDtoList;
    }
}
