package com.fintrack.child.dto;

/*
 * FT-602 | JSON de criar mesada.
 *
 * O que fazer:
 * 1. BigDecimal amount (@NotNull, @Positive), Frequency frequency (@NotNull), LocalDate nextPaymentDate
 *    (@NotNull).
 */
public record AllowanceRequest() {
}
