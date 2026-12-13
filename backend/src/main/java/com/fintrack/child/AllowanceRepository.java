package com.fintrack.child;

/*
 * FT-602 | Consultas da tabela allowances.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Allowance, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. List<Allowance> findAllByChildId(Long childId).
 * 3. Optional<Allowance> findByIdAndChildParentId(Long id, Long parentId): garante que a mesada é de um filho
 *    do responsável logado.
 */
public interface AllowanceRepository {
}
