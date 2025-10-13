package com.example.bookstore.data.repositories.impl;

import com.example.bookstore.data.entities.BookEntity;
import com.example.bookstore.data.entities.CategoryEntity;
import com.example.bookstore.data.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

@Repository
public class JdbcBookRepository implements BookRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JdbcBookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<BookEntity> bookRowMapper = (rs, rowNum) -> {
        CategoryEntity category = new CategoryEntity();
        category.setName(rs.getString("category_name"));

        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(rs.getLong("id"));
        bookEntity.setAuthor(rs.getString("author"));
        bookEntity.setTitle(rs.getString("title"));
        bookEntity.setDescription(rs.getString("description"));
        bookEntity.setPrice(rs.getBigDecimal("price"));
        bookEntity.setStock(rs.getInt("stock"));
        bookEntity.setCategory(category);
        bookEntity.setCoverImageUrl(rs.getString("cover_image_url"));

        return bookEntity;
    };

    @Override
    public List<BookEntity> findAll(String title, String author, String category, int page, int size) {
        List<Object> params = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT b.id, b.title, b.author, b.description, b.price, b.stock," +
                " c.name as category_name, b.cover_image_url FROM book b JOIN category c on b.category_id = c.id" +
                " WHERE 1=1");

        if (title != null && !title.isEmpty()) {
            sql.append(" AND LOWER(title) LIKE ?");
            params.add("%" + title.toLowerCase() + "%");
        }

        if (author != null && !author.isEmpty()) {
            sql.append(" AND LOWER(author) LIKE ?");
            params.add("%" + author.toLowerCase() + "%");
        }

        if (category != null && !category.isEmpty()) {
            sql.append(" AND LOWER(category) LIKE ?");
            params.add("%" + category.toLowerCase() + "%");
        }

        sql.append(" LIMIT ? OFFSET ?");
        params.add(size);
        params.add(page * size);

        return jdbcTemplate.query(sql.toString(), bookRowMapper, params.toArray());
    }

    @Override
    public BookEntity findById(Long id) {
        String sql = "SELECT b.id, b.title, b.author, b.description, b.price, b.stock," +
        " c.name as category_name, b.cover_image_url FROM book b JOIN category c on b.category_id = c.id" +
                " WHERE b.id = ?";

        return jdbcTemplate.queryForObject(sql, bookRowMapper, id);
    }

    @Override
    public BookEntity createBook(BookEntity bookEntity, CategoryEntity category) {
        String insertStatement = "INSERT INTO book (title, author, description," +
                " price, stock, category_id, cover_image_url) VALUES (?, ?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(insertStatement, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, bookEntity.getTitle());
            ps.setString(2, bookEntity.getAuthor());
            ps.setString(3, bookEntity.getDescription());
            ps.setBigDecimal(4, bookEntity.getPrice());
            ps.setInt(5, bookEntity.getStock());
            ps.setLong(6, category.getId());
            ps.setString(7, bookEntity.getCoverImageUrl());

            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key != null) {
            bookEntity.setId(key.longValue());
        }

        return bookEntity;
    }

    @Override
    public boolean updateBook(Long id, BookEntity bookEntity) {
        String updateStatement = "UPDATE book SET title = ?, author = ?, description = ?, price = ?" +
                ", stock = ?, category_id = ?, cover_image_url = ? WHERE id = ?";

        int rows = jdbcTemplate.update(updateStatement, bookEntity.getTitle(), bookEntity.getAuthor(),
        bookEntity.getDescription(), bookEntity.getPrice(), bookEntity.getStock(), bookEntity.getCategory().getId(),
        bookEntity.getCoverImageUrl(), id);

        if (rows > 0) {
            return true;
        } else {
            throw new DataIntegrityViolationException("Could not update book.");
        }
    }

    @Override
    public void deleteBook(Long id) {
        jdbcTemplate.update("DELETE FROM book WHERE id = ?", id);
    }
}
