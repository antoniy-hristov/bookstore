package com.example.bookstore.services;

import com.example.bookstore.data.entities.CartItemEntity;
import com.example.bookstore.data.repositories.CartItemRepository;
import com.example.bookstore.web.dtos.CartItemResponseDto;
import com.example.bookstore.web.dtos.CartResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartItemService extends BaseService{
    private final CartItemRepository cartItemRepository;

    @Autowired
    public CartItemService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    public CartResponseDto getCartItems(Long cartId) {
        List<CartItemEntity> cartItemEntities = cartItemRepository.findCartItemsByCartId(cartId);

        CartResponseDto cartResponseDto = new CartResponseDto();
        cartResponseDto.setCartId(cartId);
        cartResponseDto.setItems(
                cartItemEntities.stream().map(
                        entity ->
                        {
                            // we map the entity to the response dto
                            CartItemResponseDto responseDto =
                                    map(entity.getBookEntity(), CartItemResponseDto.class);
                            responseDto.setQuantity(entity.getQuantity());

                            // calculate subtotal
                            responseDto.setSubtotal(entity.getBookEntity().getPrice()
                                    .multiply(BigDecimal.valueOf(entity.getQuantity())));

                            return responseDto;
                        }
                ).toList()
        );

        BigDecimal totalPrice = cartResponseDto.getItems().stream()
                .map(CartItemResponseDto::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        cartResponseDto.setTotalPrice(totalPrice);
        return cartResponseDto;
    }
}
