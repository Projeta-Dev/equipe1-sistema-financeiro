package com.fintrack.user;

/*
 * FT-101 | Consultas da tabela users.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<User, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. Optional<User> findByEmail(String email) e boolean existsByEmail(String email).
 * 3. FT-602: List<User> findAllByParentIdOrderByNameAsc(Long parentId) e Optional<User>
 *    findByIdAndParentId(Long id, Long parentId).
 */
public interface UserRepository {
}
