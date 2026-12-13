package com.fintrack.recurrence.dto;

/*
 * FT-501 | Recorrência devolvida pela API.
 *
 * O que fazer:
 * 1. Componentes: id, accountId, categoryId, type, amount, description, frequency, startDate, endDate,
 *    nextDate, active.
 * 2. Crie o método estático from(Recurrence x) que converte a entidade. Nunca devolva a entidade direto na API.
 */
public record RecurrenceResponse() {
}
