package com.example.bookstore.web.controllers;

import com.example.bookstore.services.UserService;
import com.example.bookstore.web.dtos.PasswordUpdateDto;
import com.example.bookstore.web.dtos.UserResponseDto;
import com.example.bookstore.web.dtos.UserUpdateDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController extends BaseController {
    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ok(userService.getAllUsers());
    }

    @PreAuthorize("hasRole('ADMIN') or #id == principal.id")
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@PathVariable Long id, @RequestBody UserUpdateDto userDto) {
        UserResponseDto userResponseDto = userService.updateUser(id, userDto);

        return ok(userResponseDto);
    }

    @PreAuthorize("hasRole('ADMIN') or #id == principal.id")
    @PutMapping("/{id}/password")
    public ResponseEntity<?> updatePassword(@PathVariable Long id,
                                                          @RequestBody PasswordUpdateDto passwordUpdateDto) {
        return userService.updateUserPassword(passwordUpdateDto, id)
                ? ok(Map.of("message", "Password updated successfully"))
                : badRequest("Password update failed.");
    }

}
