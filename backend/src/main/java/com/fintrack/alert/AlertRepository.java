package com.fintrack.alert;

/*
 * FT-402 | Consultas da tabela alerts.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Alert, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. List<Alert> findAllByUserIdOrderByCreatedAtDesc(Long userId); Optional<Alert> findByIdAndUserId(Long id,
 *    Long userId); boolean existsByBudgetId(Long budgetId).
 * 3. FT-503: boolean existsByBillId(Long billId).
 */
public interface AlertRepository {
}
