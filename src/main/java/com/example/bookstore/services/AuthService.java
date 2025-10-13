package com.example.bookstore.services;

import com.example.bookstore.data.entities.UserEntity;
import com.example.bookstore.web.dtos.UserRegisterDto;
import com.example.bookstore.web.dtos.UserLoginDto;
import com.example.bookstore.web.dtos.UserResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService extends BaseService {
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    private final AuthenticationManager authenticationManager;
    private final UserService userService;

    @Autowired
    public AuthService(AuthenticationManager authenticationManager, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.userService = userService;
    }

    public UserResponseDto register(UserRegisterDto userDto) {
       UserEntity createdUserEntity = userService.createUser(map(userDto, UserEntity.class));

       return map(createdUserEntity, UserResponseDto.class);
    }

    public boolean authenticate(UserLoginDto userLoginDto) {
        Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userLoginDto.getEmail(), userLoginDto.getPassword()
                    )
            );

          return authentication.isAuthenticated();
    }
}
