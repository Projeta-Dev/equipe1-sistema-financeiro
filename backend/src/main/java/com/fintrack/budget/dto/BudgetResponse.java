package com.fintrack.budget.dto;

/*
 * FT-401 | Orçamento com o quanto já foi gasto.
 *
 * O que fazer:
 * 1. Componentes: id, categoryId, categoryName, String month, limitAmount, BigDecimal spent, BigDecimal
 *    remaining.
 * 2. Crie from(Budget budget, BigDecimal spent); remaining = limite - gasto.
 */
public record BudgetResponse() {
}
