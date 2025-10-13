package com.example.bookstore.web.controllers;

import com.example.bookstore.services.CartService;
import com.example.bookstore.web.dtos.CartItemDto;
import com.example.bookstore.web.dtos.CartResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController extends BaseController{
    private final CartService cartService;

    @Autowired
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    //! There could be a better solution here using UserPrincipal, that way we won't include the userId
    //  but I didn't have time to implement it
    @PreAuthorize("#userId == principal.id")
    @GetMapping("/{userId}")
    public ResponseEntity<CartResponseDto> getCart(@PathVariable Long userId) {
        return ok(cartService.getCartByUserId(userId));
    }

    @PreAuthorize("#userId == principal.id")
    @PostMapping("/{userId}/items")
    public ResponseEntity<CartResponseDto> addItem(@PathVariable Long userId, @RequestBody CartItemDto request) {
        return ok(cartService.addItemToCart(userId, request));
    }

}
