package com.fintrack.account.dto;

import com.fintrack.account.Account;
import com.fintrack.account.AccountType;

import java.math.BigDecimal;

/*
 * FT-104 | Conta devolvida pela API.
 */
public record AccountResponse(
        Long id,
        String name,
        AccountType type,
        BigDecimal initialBalance
) {

    public static AccountResponse from(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getName(),
                account.getType(),
                account.getInitialBalance());
    }
}
