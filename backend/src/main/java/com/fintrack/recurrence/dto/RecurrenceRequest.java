package com.fintrack.recurrence.dto;

/*
 * FT-501 | JSON de criar e editar recorrência.
 *
 * O que fazer:
 * 1. accountId, categoryId, type, amount (@Positive), frequency e startDate com @NotNull; description
 *    (@Size(max = 255)) e endDate opcionais.
 */
public record RecurrenceRequest() {
}
