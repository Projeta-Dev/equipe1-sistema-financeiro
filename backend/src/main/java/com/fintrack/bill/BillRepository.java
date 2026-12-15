package com.fintrack.bill;

/*
 * FT-502 | Consultas da tabela bills.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Bill, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. List<Bill> findAllByUserIdOrderByDueDateAsc(Long userId); Optional<Bill> findByIdAndUserId(Long id, Long
 *    userId).
 * 3. FT-503: List<Bill> findAllByPaidFalseAndDueDateBetween(LocalDate from, LocalDate to).
 */
public interface BillRepository {
}
