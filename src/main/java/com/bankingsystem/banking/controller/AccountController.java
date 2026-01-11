package com.bankingsystem.banking.controller;

import com.bankingsystem.banking.dto.AccountRequestDto;
import com.bankingsystem.banking.entity.Account;
import com.bankingsystem.banking.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<Account> createAccount(@Valid @RequestBody AccountRequestDto request) {
        return ResponseEntity.ok(accountService.createAccount(request));
    }
}
