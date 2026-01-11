package com.bankingsystem.banking.service;

import com.bankingsystem.banking.dto.TransferRequestDto;
import com.bankingsystem.banking.entity.Account;
import com.bankingsystem.banking.entity.Transaction;
import com.bankingsystem.banking.entity.TransactionType;
import com.bankingsystem.banking.exception.InsufficientBalanceException;
import com.bankingsystem.banking.exception.ResourceNotFoundException;
import com.bankingsystem.banking.repository.AccountRepository;
import com.bankingsystem.banking.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Transactional // CRITICAL: Either everything happens, or nothing happens
    public void transferFunds(TransferRequestDto request) {
        // 1. Fetch Accounts
        Account sourceAccount = accountRepository.findByAccountNumber(request.getSourceAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Source account not found"));

        Account targetAccount = accountRepository.findByAccountNumber(request.getTargetAccountNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Target account not found"));

        // 2. Validate Balance
        if (sourceAccount.getBalance().compareTo(request.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient funds for transfer");
        }

        // 3. Perform Debit and Credit
        sourceAccount.setBalance(sourceAccount.getBalance().subtract(request.getAmount()));
        targetAccount.setBalance(targetAccount.getBalance().add(request.getAmount()));

        // 4. Save Account States
        accountRepository.save(sourceAccount);
        accountRepository.save(targetAccount);

        // 5. Record Transaction History
        Transaction transaction = Transaction.builder()
                .sourceAccountId(sourceAccount.getId())
                .targetAccountId(targetAccount.getId())
                .amount(request.getAmount())
                .transactionType(TransactionType.TRANSFER)
                .build();

        transactionRepository.save(transaction);
    }
}