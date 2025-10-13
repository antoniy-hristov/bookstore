package com.example.bookstore.data.repositories;

import com.example.bookstore.data.entities.UserEntity;

import java.util.List;

public interface UserRepository {
    List<UserEntity> getAllUsers();
    UserEntity getUserById(Long id);
    UserEntity getUserByEmail(String email);
    UserEntity saveUser(UserEntity userEntity);
    boolean updateUser(Long userId, UserEntity userEntity);
    boolean updateUserPassword(String newPassword, Long userId);
}
