package com.fintrack.goal.dto;

/*
 * FT-403 | JSON de guardar dinheiro na meta.
 *
 * O que fazer:
 * 1. BigDecimal amount com @NotNull, @Positive e @Digits(integer = 12, fraction = 2).
 */
public record ContributionRequest() {
}
