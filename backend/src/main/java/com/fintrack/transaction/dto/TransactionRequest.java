package com.fintrack.transaction.dto;

/*
 * FT-201 | JSON de criar e editar transação.
 *
 * O que fazer:
 * 1. Long accountId e Long categoryId com @NotNull; TransactionType type com @NotNull.
 * 2. BigDecimal amount com @NotNull, @Positive e @Digits(integer = 12, fraction = 2).
 * 3. LocalDate transactionDate com @NotNull; String description com @Size(max = 255).
 *
 * Dica: o FT-204 revisa estas validações e as mensagens de erro.
 */
public record TransactionRequest() {
}
