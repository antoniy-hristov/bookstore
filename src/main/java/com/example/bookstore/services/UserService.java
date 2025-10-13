package com.example.bookstore.services;

import com.example.bookstore.data.entities.CartEntity;
import com.example.bookstore.data.entities.UserEntity;
import com.example.bookstore.data.repositories.UserRepository;
import com.example.bookstore.web.dtos.PasswordUpdateDto;
import com.example.bookstore.web.dtos.UserResponseDto;
import com.example.bookstore.web.dtos.UserUpdateDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;
    private final CartService cartService;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, ModelMapper modelMapper, CartService cartService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.modelMapper = modelMapper;
        this.cartService = cartService;
    }

    public List<UserResponseDto> getAllUsers() {
        return userRepository.getAllUsers().stream()
                .map(userEntity -> modelMapper.map(userEntity, UserResponseDto.class))
                .toList();
    }

    public UserEntity getUserByEmail(String email) {
        return userRepository.getUserByEmail(email);
    }

    public UserEntity getUserById(Long userId) {
        return userRepository.getUserById(userId);
    }

    @Transactional
    public UserEntity createUser(UserEntity userEntity) {
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));

        UserEntity user = userRepository.saveUser(userEntity);

        CartEntity cart = cartService.createCartForUser(user.getId());
        user.setCart(cart);

        return user;
    }

    @Transactional
    public UserResponseDto updateUser(Long userId, UserUpdateDto updateUserDto) {
        boolean isUpdateSuccessful = userRepository
                .updateUser(userId, modelMapper.map(updateUserDto, UserEntity.class));

        UserResponseDto userResponseDto = modelMapper.map(updateUserDto, UserResponseDto.class);
        userResponseDto.setId(userId);

        //TODO think of a better value to return instead of null
        return isUpdateSuccessful ? userResponseDto : null;
    }

    @Transactional
    public boolean updateUserPassword(PasswordUpdateDto passwordUpdateDto, Long userId) {
        UserEntity userEntity = userRepository.getUserById(userId);

        if (passwordEncoder.matches(passwordUpdateDto.getCurrentPassword(), userEntity.getPassword())) {
            // then we update
            return userRepository
                    .updateUserPassword(passwordEncoder.encode(passwordUpdateDto.getNewPassword()), userId);
        }
        return false;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.getUserByEmail(username);
    }
}
