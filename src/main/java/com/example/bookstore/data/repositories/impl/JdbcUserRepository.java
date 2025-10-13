package com.example.bookstore.data.repositories.impl;

import com.example.bookstore.data.entities.UserEntity;
import com.example.bookstore.data.repositories.UserRepository;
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
public class JdbcUserRepository implements UserRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public JdbcUserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<UserEntity> userRowMapper = (rs, rowNum) -> {
        UserEntity userEntity = new UserEntity();

        userEntity.setId(rs.getLong("id"));
        userEntity.setEmail(rs.getString("email"));
        userEntity.setPassword(rs.getString("password"));
        userEntity.setFirstName(rs.getString("first_name"));
        userEntity.setLastName(rs.getString("last_name"));
        userEntity.setRole(rs.getString("role"));

        return userEntity;
    };

    @Override
    public List<UserEntity> getAllUsers() {
        String sql = "SELECT id, email, password, first_name, last_name, role FROM user";
        return jdbcTemplate.query(sql, userRowMapper);
    }

    @Override
    public UserEntity getUserById(Long id) {
        String sql = "SELECT * FROM user WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, userRowMapper, id);
    }

    @Override
    public UserEntity getUserByEmail(String email) {
        String sql = "SELECT id, email, password, first_name, last_name, role from user where email = ?";
        return jdbcTemplate.queryForObject(sql, userRowMapper, email);
    }

    @Override
    public UserEntity saveUser(UserEntity userEntity) {
        String insertStatement = "INSERT INTO user (email, password, first_name, last_name) VALUES (?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(insertStatement, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, userEntity.getEmail());
            ps.setString(2, userEntity.getPassword());
            ps.setString(3, userEntity.getFirstName());
            ps.setString(4, userEntity.getLastName());
            return ps;
        }, keyHolder);

        Number key = keyHolder.getKey();
        if (key != null) {
            userEntity.setId(key.longValue());
        }

        return userEntity;
    }

    @Override
    public boolean updateUser(Long userId, UserEntity userEntity) {
        String updateStatement = "UPDATE user SET first_name = ?, last_name = ?, email = ? WHERE id = ?";

        int rows = jdbcTemplate.update(updateStatement, userEntity.getFirstName(),
                userEntity.getLastName(), userEntity.getEmail(), userId);
        if (rows > 0) {
            return true;
        } else {
            throw new DataIntegrityViolationException("Could not complete user update operation.");
        }
    }

    @Override
    public boolean updateUserPassword(String newPassword, Long userId) {
        String updateStatement = "UPDATE user SET password = ? WHERE id = ?";
        return jdbcTemplate.update(updateStatement, newPassword, userId) > 0;
    }

}
