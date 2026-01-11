package com.bankingsystem.banking.controller;

import com.bankingsystem.banking.dto.TransferRequestDto;
import com.bankingsystem.banking.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<String> transferMoney(@Valid @RequestBody TransferRequestDto request) {
        transactionService.transferFunds(request);
        return ResponseEntity.ok("Transfer successful");
    }

    // --- LOCAL ERROR HANDLING EXAMPLE ---
    // This only handles IllegalArgumentExceptions thrown inside THIS controller
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleLocalException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body("Local Error: " + ex.getMessage());
    }
}