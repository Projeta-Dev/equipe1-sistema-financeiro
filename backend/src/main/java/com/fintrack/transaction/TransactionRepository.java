package com.fintrack.transaction;

/*
 * FT-201 | Consultas da tabela transactions.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Transaction, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. Optional<Transaction> findByIdAndUserId(Long id, Long userId).
 * 3. List<Transaction> findAllByUserIdOrderByTransactionDateDesc(Long userId).
 * 4. List<Transaction> findAllByUserIdAndTransactionDateBetweenOrderByTransactionDateDesc(Long userId,
 *    LocalDate from, LocalDate to). Usado pelos filtros, pelo dashboard e pelo orçamento.
 * 5. boolean existsByAccountId(Long accountId) e boolean existsByCategoryId(Long categoryId).
 * 6. FT-501: boolean existsByRecurrenceIdAndTransactionDate(Long recurrenceId, LocalDate date).
 */
public interface TransactionRepository {
}
