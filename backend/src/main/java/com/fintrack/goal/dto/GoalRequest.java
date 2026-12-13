package com.fintrack.goal.dto;

/*
 * FT-403 | JSON de criar e editar meta.
 *
 * O que fazer:
 * 1. String name com @NotBlank e @Size(max = 100); BigDecimal targetAmount com @NotNull, @Positive e
 *    @Digits(integer = 12, fraction = 2); LocalDate deadline opcional.
 */
public record GoalRequest() {
}
