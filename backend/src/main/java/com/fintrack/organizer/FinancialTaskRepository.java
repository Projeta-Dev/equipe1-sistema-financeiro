package com.fintrack.organizer;

/*
 * FT-603 | Consultas da tabela financial_tasks.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<FinancialTask, Long>. O Spring escreve o SQL a partir do nome do
 *    método.
 * 2. List<FinancialTask> findAllByUserIdOrderByCreatedAtDesc(Long userId) e Optional<FinancialTask>
 *    findByIdAndUserId(Long id, Long userId).
 */
public interface FinancialTaskRepository {
}
