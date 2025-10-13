package com.example.bookstore.data.repositories.impl;

import com.example.bookstore.data.entities.CategoryEntity;
import com.example.bookstore.data.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class JdbcCategoryRepository implements CategoryRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JdbcCategoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<CategoryEntity> categoryRowMapper = (rs, rowNum) -> {
        CategoryEntity categoryEntity = new CategoryEntity();

        categoryEntity.setId(rs.getLong("id"));
        categoryEntity.setName(rs.getString("name"));

        return categoryEntity;
    };

    @Override
    public List<CategoryEntity> findAll() {
        String sql = "SELECT id, name FROM category";

        return jdbcTemplate.query(sql, categoryRowMapper);
    }

    @Override
    public CategoryEntity findByName(String name) {
        String sql = "SELECT id, name FROM category WHERE name = ?";

        return jdbcTemplate.queryForObject(sql, categoryRowMapper, name);
    }

    @Override
    public CategoryEntity create(CategoryEntity categoryEntity) {
        String insertStatement = "INSERT INTO category (name) VALUES (?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(insertStatement, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, categoryEntity.getName());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key != null) {
            categoryEntity.setId(key.longValue());
        }

        return categoryEntity;
    }

    @Override
    public boolean update(Long id, CategoryEntity categoryEntity) {
        String updateStatement = "UPDATE category SET name = ? WHERE id = ?";

        int rows = jdbcTemplate.update(updateStatement, categoryEntity.getName(), id);

        if (rows > 0) {
            return true;
        } else {
            throw new DataIntegrityViolationException("Could not update category.");
        }
    }

    @Override
    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM category WHERE id = ?", id);
    }
}
