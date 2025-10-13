package com.example.bookstore.web.dtos;

import java.math.BigDecimal;
import java.util.List;

public class CartResponseDto {
    private Long cartId;
    private List<CartItemResponseDto> items;
    // sum of subtotals
    private BigDecimal totalPrice;

    public CartResponseDto() {
    }

    public CartResponseDto(Long cartId, List<CartItemResponseDto> items, BigDecimal totalPrice) {
        this.cartId = cartId;
        this.items = items;
        this.totalPrice = totalPrice;
    }

    public Long getCartId() {
        return cartId;
    }

    public void setCartId(Long cartId) {
        this.cartId = cartId;
    }

    public List<CartItemResponseDto> getItems() {
        return items;
    }

    public void setItems(List<CartItemResponseDto> items) {
        this.items = items;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }
}
