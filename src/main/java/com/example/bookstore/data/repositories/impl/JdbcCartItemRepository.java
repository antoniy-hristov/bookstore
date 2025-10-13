package com.example.bookstore.data.repositories.impl;

import com.example.bookstore.data.entities.BookEntity;
import com.example.bookstore.data.entities.CartItemEntity;
import com.example.bookstore.data.repositories.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JdbcCartItemRepository implements CartItemRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JdbcCartItemRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public List<CartItemEntity> findCartItemsByCartId(Long cartId) {
        String sql = "select ci.cart_id, ci.book_id, ci.quantity, b.title, b.price from cart_item ci " +
                "join book b on ci.book_id = b.id where ci.cart_id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            BookEntity book = new BookEntity();
            book.setId(rs.getLong("book_id"));
            book.setTitle(rs.getString("title"));
            book.setPrice(rs.getBigDecimal("price"));

            CartItemEntity item = new CartItemEntity();
            item.setCartId(rs.getLong("cart_id"));
            item.setBook(book);
            item.setQuantity(rs.getInt("quantity"));

            return item;
        }, cartId);
    }
}
