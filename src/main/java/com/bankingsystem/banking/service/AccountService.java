package com.bankingsystem.banking.service;

import com.bankingsystem.banking.dto.AccountRequestDto;
import com.bankingsystem.banking.entity.Account;
import com.bankingsystem.banking.entity.User;
import com.bankingsystem.banking.exception.ResourceNotFoundException;
import com.bankingsystem.banking.repository.AccountRepository;
import com.bankingsystem.banking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public Account createAccount(AccountRequestDto request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Account account = Account.builder()
                .accountNumber(generateAccountNumber())
                .accountType(request.getAccountType())
                .balance(request.getBalance())
                .user(user)
                .build();

        return accountRepository.save(account);
    }

    private String generateAccountNumber() {
        // Simple logic: 10 digit random number
        return String.valueOf((long) (Math.random() * 9000000000L) + 1000000000L);
    }
}