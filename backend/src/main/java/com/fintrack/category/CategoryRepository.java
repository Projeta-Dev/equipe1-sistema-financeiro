package com.fintrack.category;

/*
 * FT-103 | Consultas da tabela categories.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Category, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. List<Category> findAllByUserIdOrderByNameAsc(Long userId).
 * 3. Optional<Category> findByIdAndUserId(Long id, Long userId).
 * 4. boolean existsByUserIdAndNameIgnoreCaseAndType(Long userId, String name, TransactionType type).
 */
public interface CategoryRepository {
}
