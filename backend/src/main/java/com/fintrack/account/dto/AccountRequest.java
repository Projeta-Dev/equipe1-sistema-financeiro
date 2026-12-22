package com.fintrack.account.dto;

import com.fintrack.account.AccountType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/*
 * FT-104 | JSON de criar e editar conta.
 */
public record AccountRequest(
        @NotBlank @Size(max = 100) String name,
        @NotNull AccountType type,
        @NotNull @Digits(integer = 12, fraction = 2) BigDecimal initialBalance
) {
}
