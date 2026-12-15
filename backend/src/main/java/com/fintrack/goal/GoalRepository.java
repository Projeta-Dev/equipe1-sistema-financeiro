package com.fintrack.goal;

/*
 * FT-403 | Consultas da tabela goals.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Goal, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. List<Goal> findAllByUserIdOrderByCreatedAtAsc(Long userId) e Optional<Goal> findByIdAndUserId(Long id,
 *    Long userId).
 */
public interface GoalRepository {
}
