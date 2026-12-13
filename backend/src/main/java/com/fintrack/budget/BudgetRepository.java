package com.fintrack.budget;

/*
 * FT-401 | Consultas da tabela budgets.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Budget, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. List<Budget> findAllByUserIdAndReferenceMonth(Long userId, LocalDate referenceMonth).
 * 3. Optional<Budget> findByIdAndUserId(Long id, Long userId).
 * 4. Optional<Budget> findByUserIdAndCategoryIdAndReferenceMonth(Long userId, Long categoryId, LocalDate
 *    referenceMonth).
 */
public interface BudgetRepository {
}
