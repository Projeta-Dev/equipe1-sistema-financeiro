package com.fintrack.budget.dto;

/*
 * FT-401 | JSON de criar e editar orçamento.
 *
 * O que fazer:
 * 1. Long categoryId com @NotNull; YearMonth month com @NotNull (no JSON: "2026-12"); BigDecimal limitAmount
 *    com @NotNull, @Positive e @Digits(integer = 12, fraction = 2).
 */
public record BudgetRequest() {
}
