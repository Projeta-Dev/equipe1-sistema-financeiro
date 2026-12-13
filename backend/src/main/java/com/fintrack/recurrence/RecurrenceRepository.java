package com.fintrack.recurrence;

/*
 * FT-501 | Consultas da tabela recurrences.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Recurrence, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. List<Recurrence> findAllByUserIdOrderByNextDateAsc(Long userId); Optional<Recurrence>
 *    findByIdAndUserId(Long id, Long userId).
 * 3. List<Recurrence> findAllByActiveTrueAndNextDateLessThanEqual(LocalDate date): as que vencem hoje ou antes.
 */
public interface RecurrenceRepository {
}
