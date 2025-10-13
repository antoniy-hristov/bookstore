package com.example.bookstore.web.controllers;

import com.example.bookstore.services.AuthService;
import com.example.bookstore.services.JwtService;
import com.example.bookstore.web.dtos.JwtResponseDto;
import com.example.bookstore.web.dtos.UserRegisterDto;
import com.example.bookstore.web.dtos.UserLoginDto;
import com.example.bookstore.web.dtos.UserResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController extends BaseController {
    private final AuthService authService;
    private final JwtService jwtService;

    @Autowired
    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@RequestBody UserRegisterDto userDto) {
        return created(authService.register(userDto));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserLoginDto userLoginDto) {
        if (authService.authenticate(userLoginDto)) {
            String jwtToken = jwtService.generateToken(userLoginDto.getEmail());

            return ok(new JwtResponseDto(jwtToken, jwtService.extractTokenExpiration(jwtToken).toString()));
        }
        return unauthorized(""" 
                Incorrect email or password.
                Please verify your credentials and try again.
                """);

    }
}
