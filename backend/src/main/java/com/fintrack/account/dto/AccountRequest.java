package com.fintrack.account.dto;

/*
 * FT-104 | JSON de criar e editar conta.
 *
 * O que fazer:
 * 1. String name com @NotBlank e @Size(max = 100); AccountType type com @NotNull; BigDecimal initialBalance com
 *    @NotNull e @Digits(integer = 12, fraction = 2).
 */
public record AccountRequest() {
}
