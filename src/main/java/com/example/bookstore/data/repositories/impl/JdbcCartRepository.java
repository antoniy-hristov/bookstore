package com.example.bookstore.data.repositories.impl;

import com.example.bookstore.data.entities.BookEntity;
import com.example.bookstore.data.entities.CartEntity;
import com.example.bookstore.data.entities.CartItemEntity;
import com.example.bookstore.data.repositories.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcCartRepository implements CartRepository {
    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<CartEntity> cartRowMapper = (rs, rowNum) -> {
        CartEntity cartEntity = new CartEntity();

        cartEntity.setId(rs.getLong("id"));
        cartEntity.setUserId(rs.getLong("user_id"));
        cartEntity.setItems(List.of());

        return cartEntity;
    };

    @Autowired
    public JdbcCartRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public CartEntity createCartForUser(Long userId) {
        String sql = "INSERT INTO cart (user_id) VALUES (?)";
        jdbcTemplate.update(sql, userId);

        // Retrieve the generated cart id
        Long cartId = jdbcTemplate.queryForObject("SELECT id FROM cart WHERE user_id = ?", Long.class, userId);

        CartEntity cart = new CartEntity();
        cart.setId(cartId);
        cart.setUserId(userId);
        return cart;
    }

    @Override
    public CartEntity findCartByUserId(Long userId) {
        String sql = "SELECT id, user_id FROM cart WHERE user_id = ?";

        return jdbcTemplate.queryForObject(sql, cartRowMapper, userId);
    }

    @Override
    public CartItemEntity addItemToCart(Long cartId, Long bookId, int quantity) {
        // Check if item exists
        String selectSql = "SELECT quantity FROM cart_item WHERE cart_id = ? AND book_id = ?";
        List<Integer> existing = jdbcTemplate.query(selectSql,
                (rs, rowNum) -> rs.getInt("quantity"), cartId, bookId);

        if (!existing.isEmpty()) {
            // update quantity
            int newQuantity = existing.get(0) + quantity;
            updateCartItemQuantity(cartId, bookId, newQuantity);
            CartItemEntity updated = new CartItemEntity();
            updated.setCartId(cartId);
//            updated.setBookId(bookId);
            updated.setQuantity(newQuantity);
            return updated;
        }

        // insert new item
        String insertSql = "INSERT INTO cart_item (cart_id, book_id, quantity) VALUES (?, ?, ?)";
        jdbcTemplate.update(insertSql, cartId, bookId, quantity);

        CartItemEntity cartItem = new CartItemEntity();
        cartItem.setCartId(cartId);
//        cartItem.setBookId(bookId);
        cartItem.setQuantity(quantity);
        return cartItem;
    }

    @Override
    public boolean updateCartItemQuantity(Long cartId, Long bookId, int quantity) {
        String sql = "UPDATE cart_item SET quantity = ? WHERE cart_id = ? AND book_id = ?";
        return jdbcTemplate.update(sql, quantity, cartId, bookId) > 0;
    }
}
