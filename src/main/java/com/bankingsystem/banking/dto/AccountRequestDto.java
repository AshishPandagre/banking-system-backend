package com.bankingsystem.banking.dto;

import com.bankingsystem.banking.entity.AccountType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class AccountRequestDto {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Account Type is required")
    private AccountType accountType; // SAVINGS or CHECKING

    @NotNull(message = "Initial deposit is required")
    private BigDecimal balance;
}