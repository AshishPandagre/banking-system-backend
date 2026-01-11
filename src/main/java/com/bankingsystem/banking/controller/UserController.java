package com.bankingsystem.banking.controller;

import com.bankingsystem.banking.dto.UserRegistrationDto;
import com.bankingsystem.banking.entity.User;
import com.bankingsystem.banking.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@Valid @RequestBody UserRegistrationDto request) {
        return ResponseEntity.ok(userService.registerUser(request));
    }
}
