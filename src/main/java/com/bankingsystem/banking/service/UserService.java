package com.bankingsystem.banking.service;

import com.bankingsystem.banking.dto.UserRegistrationDto;
import com.bankingsystem.banking.entity.User;
import com.bankingsystem.banking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User registerUser(UserRegistrationDto request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .passwordHash(request.getPassword()) // In real app, encode this!
                .build();

        return userRepository.save(user);
    }
}
