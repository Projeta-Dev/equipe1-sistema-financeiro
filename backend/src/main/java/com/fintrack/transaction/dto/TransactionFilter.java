package com.fintrack.transaction.dto;

/*
 * FT-301 | Filtros opcionais da listagem e da exportação.
 *
 * O que fazer:
 * 1. Componentes: LocalDate from, LocalDate to, Long categoryId, Long accountId, TransactionType type.
 * 2. Campo nulo = sem filtro.
 */
public record TransactionFilter() {
}
